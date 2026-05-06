<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-16 09:20:25
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-24 17:28:23
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\typeManage.vue
 * 
-->
<template>
  <div class="typeManage">
    <t-adaptive-page
      class="table"
      row-key="id"
      :opts="opts"
      :table="postState.table"
      :columns="postState.table.columns"
      height="100%"
      @size-change="handlesSizeChange"
      @page-change="handlesCurrentChange"
    >
    </t-adaptive-page>
    <RoleDialog @refresh="refresh" ref="roleDialog" :currentRow="currentRow" :name="'typeManage'"></RoleDialog>
  </div>
</template>

<script setup lang="ts">
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import RoleDialog from "./components/roleDialog.vue";
import { roleList } from "@/api/System/typeManage/index";
const opts = computed(() => {
  return {};
});
const roleDialog = ref();
const currentRow = ref(); //当前选中打开的row
const refresh = () => {
  getTypeManage();
};
const roleConfig = (row: any) => {
  currentRow.value = row;
  roleDialog.value?.openDialog();
};
let operator = [
  {
    code: "694095",
    text: "角色配置",
    fun: roleConfig
  }
];
// frame_table
const postState = reactive({
  queryData: {},
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "StaffTypeIntro", label: "类型名称" },
      {
        prop: "description",
        label: "描述",
        render: (val: any) => {
          val = val ? val : "-";
          return val;
        }
      },
      {
        prop: "roleNames",
        label: "配置角色",
        render: (val: any) => {
          val = val ? val.join(",") : "";
          return val;
        }
      }
    ],
    operator: [],
    operatorConfig: {
      label: "操作"
    },
    listTypeInfo: {}
  }
});
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getTypeManage();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getTypeManage();
};
const getTypeManage = async () => {
  let postData = {
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await roleList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getTypeManage();
});
</script>

<style scoped lang="scss">
.typeManage {
  height: 100%;
}
</style>
