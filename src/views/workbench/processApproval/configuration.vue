<template>
  <div class="configuration">
    <!-- <breadcrumb :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb> -->
    <div class="configuration_content pt16">
      <div class="left">
        <div class="title">全部审批</div>
        <div
          v-for="(item, index) in list"
          :key="index"
          @click="activeChange(item, index)"
          class="list over-nowrap"
          :class="active === index ? 'bge5e' : ''"
        >
          {{ item.workflowTypeName }}
        </div>
      </div>
      <div class="line"></div>
      <div class="right">
        <div class="search flex-box">
          <el-input v-model="workflowName" clearable placeholder="请输入流程名称" />
          <el-button type="primary" class="ml10" @click="search">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </div>
        <t-layout-page class="flex-table">
          <t-layout-page-item>
            <t-table
              :table="post.table"
              @size-change="handlesSizeChange"
              @page-change="handlesCurrentChange"
              :columns="post.table.columns"
            >
              <template #iconName="{ scope }">
                <img :src="scope.row.icon" class="icon-img" />
              </template>
            </t-table>
          </t-layout-page-item>
        </t-layout-page>
      </div>
    </div>
  </div>
  <dialogCom v-bind="DialogProps" ref="Dialog" :width="'600px'" :top="'30px'" :customClass="'configuration'" @submit="save">
    <div class="dialog-con flex-box flex-wrap">
      <div
        v-for="(item, index) in iconList"
        :key="index"
        :class="imgActive === index ? 'bgf2' : ''"
        class="img-con flex-box flex-ver"
        @click="selectImg(item, index)"
      >
        <img :src="item.url" class="img" />
        <img v-show="imgActive === index" src="@/assets/processApproval/gou.png" class="gou" />
      </div>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import axios from "axios";
import dialogCom from "@/components/dialog/index.vue";
const { proxy } = getCurrentInstance() as any;
import { ref } from "vue";
const $ElMessage = proxy.$ElMessage;
import { myManagerWorkflowTypeList, myManagerWorkflowList, saveIcon } from "@/api/workbench/processApproval";
import { useRoute } from "vue-router";
// const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
//
// const breadcrumbTitle = ref("返回");
// const breadcrumbList = reactive([
//   { name: "流程管理", path: `/${routePath.value[1]}/processApproval` },
//   { name: "图标配置", path: "" }
// ]);
// const tabBack = (val: any) => {
//   router.push(val.path);
// };
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "图标库" };
//左边
const active = ref(0);
const workflowName = ref("");
const workflowId = ref("");
const workflowTypeId = ref();
const activeChange = (item: any, index: any) => {
  active.value = index;
  workflowTypeId.value = item.workflowTypeId;
  getmyManagerWorkflowList();
};

const list = ref();
const getmyManagerWorkflowTypeList = () => {
  myManagerWorkflowTypeList().then((res: any) => {
    if (res.code === 20000) {
      list.value = res.data.array;
      list.value.unshift({
        workflowTypeId: "",
        workflowTypeName: "全部"
      });
      workflowTypeId.value = res.data.array[0].workflowTypeId;
      getmyManagerWorkflowList();
    }
  });
};
getmyManagerWorkflowTypeList();
//右边表格
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getmyManagerWorkflowList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getmyManagerWorkflowList();
};
const changeIcon = (row: any) => {
  workflowId.value = row.workflowId;
  imgActive.value = "";
  Dialog.value?.openDialog();
};
const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    firstColumn: { type: "index", fixed: true },
    // 表头数据
    columns: [
      { prop: "workflowName", label: "流程名称", align: "center", width: "200px" },
      { prop: "icon", label: "图标", slotName: "iconName", align: "left" }
    ],
    // 操作
    operator: [
      {
        text: "替换图标",
        fun: changeIcon
      }
    ]
  }
});
const search = () => {
  post.table.currentPage = 1;
  getmyManagerWorkflowList();
};
const reset = () => {
  workflowName.value = "";
  post.table.currentPage = 1;
  getmyManagerWorkflowList();
};
const getmyManagerWorkflowList = () => {
  let params = {
    page: post.table.currentPage,
    size: post.table.pageSize,
    workflowTypeId: workflowTypeId.value,
    workflowName: workflowName.value
  };
  myManagerWorkflowList(params).then((res: any) => {
    if (res.code === 20000) {
      post.table.data = res.data.array;
      post.table.total = res.data.totalSize;
    }
  });
};
//图标
const iconList = ref();
const getIcon = () => {
  axios.get(`https://zh-test-bucket.oss-cn-hangzhou.aliyuncs.com/portal/config/flow_icon.json`).then((res: any) => {
    iconList.value = res.data;
  });
};
getIcon();
const imgActive = ref();
const iconUrl = ref();
const selectImg = (item: any, index: number) => {
  imgActive.value = index;
  iconUrl.value = item.url;
};
const save = () => {
  let params = {
    workflowId: workflowId.value,
    icon: iconUrl.value
  };
  saveIcon(params).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "图片更换成功" });
      Dialog.value!.dialogVisible = false;
      getmyManagerWorkflowList();
    }
  });
};
</script>
<style scoped lang="scss">
.configuration {
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  .left {
    width: 187px;
    .title {
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      margin: 14px 0px 14px 14px;
    }

    .list {
      width: 100%;
      height: 47px;
      line-height: 47px;
      padding-left: 20px;
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #000;
      margin-bottom: 5px;
      cursor: pointer;
    }

    .bge5e {
      background: #e5edff;
    }
  }
  .line {
    width: 10px;
    background: #f2f4f7;
  }
  .right {
    flex: 1;
    display: flex;
    flex-direction: column;
    .search {
      width: 400px;
      padding: 20px 0px 0px 20px;
    }
    .icon-img {
      width: 44px;
      height: 44px;
    }
  }
  .configuration_content {
    display: flex;
    overflow: hidden;
    flex: 1;
  }
  :deep(.configuration .el-dialog__body) {
    padding: 10px;
  }
  .dialog-con {
    background: #fff;
    border-radius: 6px;
    padding: 20px;
    .img-con {
      width: 66px;
      height: 75px;
      border-radius: 6px;
      cursor: pointer;
      margin-right: 20px;
      margin-bottom: 20px;
      position: relative;
      &:hover {
        background: #f2f4f7;
      }
      .img {
        width: 44px;
        height: 44px;
      }
      .gou {
        position: absolute;
        top: 0;
        right: 0;
        width: 24px;
        height: 24px;
      }
    }
    .bgf2 {
      background: #f2f4f7;
    }
  }
}
</style>
