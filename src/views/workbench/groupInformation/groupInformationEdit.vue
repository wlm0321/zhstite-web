<template>
  <div class="framework flex-box">
    <div class="header">
      <breadcrumb :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack" class="pd"></breadcrumb>
      <el-button class="btn" round @click="toConfig" v-if="stringOperator('051100')"><div class="btn-t">审核配置</div></el-button>
      <!-- <el-button class="btn" round><div class="btn-t">报表统计</div></el-button> -->
    </div>
    <!-- left tree -->
    <drogFlex class="content">
      <template #left>
        <div class="frameworkTree flex-box flex-direction-c">
          <div class="tree_title">{{ title }}</div>
          <div class="over">
            <div class="organizeTree">
              <div
                v-for="(item, index) in organizeTree"
                :key="index"
                @click="changeOrganize(item.organizeId, item.name)"
                :class="active === item.organizeId ? 'organize active' : 'organize'"
              >
                <div :class="active === item.organizeId ? 'organize-t active-t' : 'organize-t'">{{ item.name }}</div>
              </div>
            </div>
          </div>
        </div>
      </template>
      <!-- right table -->
      <template #right>
        <div class="frame_table flex-box flex-direction-c">
          <div class="rightTitle mb14 ml14">信息列表</div>
          <div class="post_table flex-box flex-between ml14">
            <t-query-condition :opts="opts" :isExpansion="true" :isShowOpen="false" @submit="conditionEnter" @reset="resetFrom">
            </t-query-condition>
            <div v-if="stringOperator('281373')">
              <el-button round type="primary" @click="toAdd"
                ><el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
              >
            </div>
          </div>
          <div>
            <radio-button v-model:btnDefault="btnDefault" :radioGroupList="radioGroupList" @change-btn="changeBtn"></radio-button>
          </div>
          <t-layout-page class="flex-table">
            <t-layout-page-item class="ml14">
              <t-table
                :table="postState.table"
                :columns="postState.table.columns"
                height="430px"
                @size-change="handlesSizeChange"
                @page-change="handlesCurrentChange"
              >
              </t-table>
            </t-layout-page-item>
          </t-layout-page>
        </div>
      </template>
    </drogFlex>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { parseTime, stringOperator, limitsOperator } from "@/utils";
import radioButton from "@/components/radioButton/index.vue";
import {
  organizeList,
  groupInformationList,
  groupInformationDelete,
  groupInformationRecover
} from "@/api/workbench/groupInformation";
import drogFlex from "@/components/dragFlex/index.vue";
import { useRouter, useRoute } from "vue-router";
import { cloneDeep } from "lodash";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const routePath = ref();
const router = useRouter();
const route = useRoute();
const title = ref("集团部门");
const breadcrumbTitle = ref("返回");
const organize = ref("行政综合部");
const organizeTree = ref();
const groupInformationStatus = ref(101);
const btnDefault = ref("已发布");
let active = ref(27224);

routePath.value = route.path.split("/");
const breadcrumbList = reactive([
  { name: "集团信息", path: `/${routePath.value[1]}/groupInformation` },
  { name: "信息管理", path: "" }
]);
const radioGroupList = reactive([{ label: "已发布" }, { label: "待审批" }, { label: "回收站" }]);
const tabBack = (val: any) => {
  router.push(val.path);
};
const toAdd = () => {
  router.push(`/${routePath.value[1]}/groupInformation/groupInformationAdd`);
};
const toConfig = () => {
  router.push(`/${routePath.value[1]}/groupInformation/auditConfig`);
};
//编辑
const edit = (item: any) => {
  router.push({
    path: `/${routePath.value[1]}/groupInformation/groupInformationAdd`,
    query: { groupInformationId: item.groupInformationId }
  });
};
// 预览
const toInfo = (item: any) => {
  const url = router.resolve({
    path: `/${routePath.value[1]}/groupInformation/groupInformationInfo`,
    query: { groupInformationId: item.groupInformationId, organizeId: item.organizeId }
  });
  window.open(url.href, "_blank");
};
//审核
const check = (item: any) => {
  router.push({
    path: `/${routePath.value[1]}/groupInformation/groupInformationAdd`,
    query: { groupInformationId: item.groupInformationId }
  });
};
//删除
const del = (item: any) => {
  if (item.groupInformationId) {
    groupInformationId.value = item.groupInformationId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const groupInformationId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    groupInformationId: groupInformationId.value
  };
  let res = await groupInformationDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    groupInformationId.value = null;
    delDialog.value.dialogVisible = false;
    getGroupInformationList();
  }
};

//恢复
const recover = (item: any) => {
  groupInformationRecover({ groupInformationId: item.groupInformationId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "恢复成功" });
      getGroupInformationList();
    }
  });
};
const changeBtn = (accept: any) => {
  switch (accept) {
    case "已发布":
      groupInformationStatus.value = 101;
      break;
    case "待审批":
      groupInformationStatus.value = 102;
      break;
    case "回收站":
      groupInformationStatus.value = 103;
      break;
  }
  postState.table.currentPage = 1;
  getGroupInformationList();
};
const opts = computed(() => {
  return {
    createTime: {
      label: "添加时间",
      comp: "el-date-picker"
    },
    title: {
      label: "标题",
      comp: "el-input"
    }
  };
});
// 重置
const resetFrom = () => {
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
};
let operator = [
  {
    text: "预览",
    code: toInfo,
    noshow: [{ key: "GroupInformationStatusIntro", val: ["审核中", "已发布"] }]
  },
  {
    text: "编辑",
    fun: edit,
    code: "710209",
    noshow: [{ key: "GroupInformationStatusIntro", val: ["审核中", "已删除"] }]
  },
  {
    text: "删除",
    code: "300434",
    fun: del,
    type: "danger",
    noshow: [{ key: "GroupInformationStatusIntro", val: ["审核中", "已删除"] }]
  },
  {
    text: "审核",
    fun: check,
    code: true,
    noshow: [{ key: "GroupInformationStatusIntro", val: ["已发布", "已删除"] }]
  },
  {
    text: "恢复",
    code: "601801",
    fun: recover,
    noshow: [{ key: "GroupInformationStatusIntro", val: ["已发布", "审核中"] }]
  }
];
const postState = reactive({
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    formData: {
      createTime: null,
      title: ""
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "title", label: "标题" },
      { prop: "publishStaffName", label: "创建人" },
      { prop: "type", label: "类型" },
      { prop: "createTime", label: "添加时间" },
      { prop: "GroupInformationStatusIntro", label: "状态" }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作",
      width: 180
    }
  }
});
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.formData = { ...data, searchCreateTime: data.searchCreateTime };
  postState.table.currentPage = 1;
  getGroupInformationList();
};
//获取组织列表
const getOrganizeList = async () => {
  let res = await organizeList();
  if (res.code === 20000) {
    organizeTree.value = res.data.array;
  }
};
const changeOrganize = (organizeId: any, name: any) => {
  console.log("changeOrganize");
  postState.table.currentPage = 1;
  active.value = organizeId;
  organize.value = name;
  getGroupInformationList();
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getGroupInformationList();
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getGroupInformationList();
};
//获取信息列表
const getGroupInformationList = () => {
  let params = {
    searchCreateTime: postState.table.formData.createTime ? Date.parse(postState.table.formData.createTime) : "",
    title: postState.table.formData.title,
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    groupInformationStatus: groupInformationStatus.value,
    organizeId: active.value
  };
  groupInformationList(params).then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      return {
        ...item,
        createTime: parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}")
      };
    });
    postState.table.data = aList;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  });
};
onMounted(() => {
  getOrganizeList();
  getGroupInformationList();
});
onActivated(() => {
  getGroupInformationList();
});
</script>

<style scoped lang="scss">
.framework {
  height: 100%;
  width: 100%;
  background: #fff;
  padding: 20px 20px 0 0;
  flex-direction: column;
  overflow: hidden;
  border-radius: 6px;
  .header {
    display: flex;
  }
  :deep(#silderRight) {
    overflow: hidden;
  }
  .pd {
    padding: 0 0 0 16px;
  }
  .btn {
    width: 80px;
    height: 30px;
    background: #ffffff;
    border-radius: 15px;
    border: 1px solid $primary-color;
  }
  .btn-t {
    width: 50px;
    height: 12px;
    font-size: 12px;
    font-family: PingFangSC-Regular, PingFang SC;
    font-weight: 400;
    color: $primary-color;
    line-height: 12px;
  }
  .btn:hover .btn-t {
    color: #ffffff;
  }
  .btn:hover {
    background: $primary-color;
  }
  .mt37 {
    margin-top: 37px;
  }
  //   background-color: var(--el-color-white);
  .content {
    overflow: hidden;
    margin-top: 36px;
    .frameworkTree {
      width: auto;
      height: 100%;
      overflow: auto;
    }
    .tree_title {
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
      margin-left: 17px;
      margin-bottom: 18px;
    }
    .over {
      overflow: auto;
      .organizeTree {
        background-color: var(--el-color-white);
        flex: 1;
        min-width: 194px;
        width: 100%;
        display: flex;
        flex-direction: column;
        box-sizing: border-box;
        overflow: hidden;
        cursor: pointer;
        .organize {
          height: 47px;
          line-height: 47px;
          box-shadow: inset 0px -1px 0px 0px #f0f0f0;
          .organize-t {
            font-size: 14px;
            font-family: PingFangSC-Medium, PingFang SC;
            font-weight: 500;
            color: rgba(0, 0, 0, 0.88);
            margin-left: 20px;
          }
          .organize-t:hover {
            color: $primary-color;
          }
        }
      }
      .active {
        background: #edf3f9;
        .active-t {
          color: $primary-color !important;
        }
      }
    }
  }

  .rightTitle {
    width: 64px;
    height: 16px;
    font-size: 16px;
    font-family: PingFangSC-Semibold, PingFang SC;
    font-weight: 600;
    color: #333333;
    line-height: 16px;
  }
}
:deep(.frame_table) {
  overflow: auto;
  height: 100%;
  .el-form-item__label {
    display: none;
  }
  .el-form-item__content {
    justify-content: flex-start;
  }
  .toolbar_top {
    flex: none;
    width: 20%;
  }
}
</style>
