<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-29 17:29:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-12-04 09:36:54
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\sealManagement\components\categoryMange.vue
 * 
-->
<template>
  <div class="categoryMange flex-box flex-direction-c">
    <breadcrumb class="" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"> </breadcrumb>
    <div class="btn_group mt20">
      <el-button type="primary" round @click="add"
        ><el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
      >
    </div>
    <t-layout-page class="flex-table mt10">
      <t-layout-page-item>
        <t-table title="" :table="table" :columns="table.columns" :isShowPagination="true" />
      </t-layout-page-item>
    </t-layout-page>
    <categoryAddDialog ref="categoryAddRef" :addTitle="addTitle" @refresh="refresh" :sealInfo="sealInfo"> </categoryAddDialog>
  </div>
</template>

<script setup lang="ts">
import categoryAddDialog from "./categoryAddDialog.vue";
import { officeSealTypeList } from "@/api/workbench/sealManagment";
import { useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const router = useRouter();
const breadcrumbList = reactive([
  { name: "用印管理", path: "/companyPortal/sealManagement/list" },
  { name: "类别维护", path: "" }
]);
const addTitle = ref("");
const sealInfo = ref({});
const tabBack = (val: any) => {
  router.push(val.path);
};
const breadcrumbTitle = ref("返回");

const categoryAddRef = ref();
const edit = (val: any) => {
  sealInfo.value = val;
  addTitle.value = "编辑类别";
  categoryAddRef.value?.openDialog();
};
const deleteFun = (val: any) => {
  sealInfo.value = val;
  addTitle.value = "删除类别";
  categoryAddRef.value?.openDialog();
};
let table = reactive({
  total: 0,
  currentPage: 1,
  pageSize: 20,
  data: [],
  // 表头数据
  columns: [{ prop: "name", label: "类别名称", minWidth: "100", bind: { maxlength: 30 } }],
  operator: [
    {
      text: "编辑",
      fun: edit
    },
    {
      text: "删除",
      type: "danger",
      fun: deleteFun
    }
  ],
  operatorConfig: {
    fixed: "right", // 固定列表右边（left则固定在左边）
    width: 100,
    label: "操作"
  }
});
const refresh = () => {
  getOfficeSealTypeList();
};
const add = () => {
  addTitle.value = "新增类别";
  categoryAddRef.value?.openDialog();
};
const getOfficeSealTypeList = async () => {
  let postData = {
    organizeId: userInfo.value.organizeId
  };
  let res = await officeSealTypeList(postData);
  if (res.code === 20000) {
    table.data = res.data.array;
    table.total = res.data.totalSize;
  }
};
const openDialog = () => {
  categoryAddDialog.value?.openDialog();
};
defineExpose({ openDialog });
onMounted(() => {
  getOfficeSealTypeList();
});
</script>

<style scoped lang="scss">
.categoryMange {
  background: var(--el-bg-color);
  width: 100%;
  height: 100%;
  border-radius: 6px;
  padding: 0 20px 20px 20px;
}
</style>
