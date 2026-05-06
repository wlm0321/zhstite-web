<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-29 16:10:39
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-26 15:03:19
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\sealManagement\index.vue
 * 
-->
<template>
  <div class="sealManagement flex-box flex-direction-c">
    <!-- <div class="title">用印管理</div> -->
    <breadcrumb class="mb10" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack">
    </breadcrumb>
    <div class="frame_table">
      <t-adaptive-page
        class="table"
        :opts="opts"
        row-key="id"
        @size-change="handlesSizeChange"
        @page-change="handlesCurrentChange"
        :table="postState.table"
        :columns="postState.table.columns"
        height="100%"
      >
        <template #title>
          <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom"> </t-query-condition>
        </template>
        <template #toolbar>
          <el-button class="buttons" round @click="categoryMange">类别管理</el-button>
          <el-button class="buttons" round @click="locationMange">位置管理</el-button>
          <el-button round type="primary" @click="addSeal"
            ><el-icon class="mr5"> <CirclePlus /> </el-icon>新增</el-button
          >
        </template>
      </t-adaptive-page>
    </div>
    <sealAddDialog ref="sealAddRef" :sealInfo="sealInfo" :title="sealTitle" @refresh="refresh"></sealAddDialog>
  </div>
</template>

<script setup lang="ts">
import sealAddDialog from "./components/sealAddDialog.vue";
import { sealManagementList, officeSealTypeList } from "@/api/workbench/sealManagment";
import { cloneDeep } from "lodash";
import { limitsOperator } from "@/utils";
import { useUserStore } from "@/store/modules/user";
import { useRouter } from "vue-router";
const breadcrumbList = reactive([
  { name: "我的用印", path: "/companyPortal/sealManagement" },
  { name: "印章管理", path: "" }
]);
const tabBack = (val: any) => {
  router.push(val.path);
};
const breadcrumbTitle = ref("返回");
const userStore = useUserStore();
const router = useRouter();
const { userInfo } = storeToRefs(userStore);
const opts = computed(() => {
  return {
    name: {
      label: "印章名称",
      placeholder: "请输入印章名称",
      comp: "el-input",
      labelWidth: "0px"
    },
    sealTypeId: {
      label: "印章类别",
      placeholder: "请选择印章类别",
      comp: "el-select",
      changeEvent: "changeCategory",
      type: "select-arr",
      list: "sealList",
      arrLabel: "name",
      arrKey: "id",
      event: "select",
      labelWidth: "50px",
      listTypeInfo: postState.listTypeInfo
    }
  };
});
const addSeal = () => {
  sealTitle.value = "印章新增";
  sealAddRef.value?.openDialog();
};
const edit = (val: any) => {
  sealTitle.value = "印章修改";
  sealInfo.value = { ...val, time: new Date() };
  sealAddRef.value?.openDialog();
};
const deleteFun = (val: any) => {
  sealTitle.value = "印章删除";
  sealInfo.value = val;
  sealAddRef.value?.openDialog();
};
let operator = [
  {
    code: true,
    text: "修改",
    fun: edit
  },
  {
    code: true,
    text: "删除",
    type: "danger",
    fun: deleteFun
  }
];
const postState = reactive({
  queryData: {
    name: null, // 用印名称
    sealTypeId: null // 类别
  },
  listTypeInfo: {
    sealList: []
  },
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "sealTypeName", label: "印章类别" },
      { prop: "name", label: "印章名称", minWidth: "120" },
      { prop: "sealPositionName", label: "存放位置" },
      { prop: "administrator", label: "管理人员" },
      { prop: "amount", label: "印章数量" }
    ],
    // 操作
    // 100:立即发布,101:已发布,102:待发布,103:待审核,104:审核中,105:草稿,106:已删除,107:待修改
    operator: [],
    operatorConfig: {
      label: "操作"
    }
  }
});
const sealInfo = ref({});
const sealAddRef = ref();
const sealTitle = ref("");

const refresh = () => {
  getSealList();
};
const categoryMange = () => {
  router.push({
    path: "/companyPortal/sealManagement/categoryMange"
  });
};
const locationMange = () => {
  router.push({
    path: "/companyPortal/sealManagement/locationMange"
  });
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getSealTypeList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getSealTypeList();
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.queryData = data;
  getSealList();
};
const resetFrom = () => {
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
};
const getSealList = async () => {
  let postData = {
    ...postState.queryData,
    organizeId: userInfo.value.organizeId,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await sealManagementList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
const getSealTypeList = async () => {
  let postData = {
    organizeId: userInfo.value.organizeId
  };
  let res = await officeSealTypeList(postData);
  if (res.code === 20000) {
    postState.listTypeInfo.sealList = res.data.array;
  }
};
onMounted(() => {
  getSealList();
  getSealTypeList();
});
</script>

<style scoped lang="scss">
.sealManagement {
  background: var(--el-bg-color);
  width: 100%;
  height: 100%;
  padding: 0 20px 20px 20px;
  border-radius: 6px;
  .buttons:hover {
    color: #fff;
    background: $primary-hover-color;
    border: 1px solid $primary-hover-color;
  }
  .title {
    font-size: 16px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 600;
  }

  .frame_table {
    flex: 1;
    :deep(.t_layout_page_item) {
      padding: 0 !important;
      .header_title {
        margin-left: 0;
      }
    }
  }
  :deep(.table) {
    .header_title {
      flex: 0 70%;
    }
    .toolbar_top {
      flex: 0 30%;
    }
  }
  :deep(.t_layout_page_item) {
    padding-left: 0 !important;
  }
  :deep(.frame_table .el-form) {
    .el-form-item > label {
      display: none;
    }
  }
  :deep(.table) {
    .header_title {
      flex: 0 70%;
    }
    .toolbar_top {
      flex: 0 30%;
    }
  }
}
</style>
