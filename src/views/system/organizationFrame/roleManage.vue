<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-13 15:09:27
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-05 09:26:37
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\roleManage.vue
 * 
-->
<template>
  <div class="roleManage post_table">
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
      <template #title>
        <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom"> </t-query-condition>
      </template>
      <template #toolbar>
        <el-button type="primary" v-if="stringOperator('880504')" @click="addRole" round
          ><el-icon class="mr5"> <CirclePlus /> </el-icon>新增</el-button
        >
      </template>
    </t-adaptive-page>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { limitsOperator, stringOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { roleList, updateStatus, roleDelete } from "@/api/System/roleManage/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

import { useRouter } from "vue-router";
const router = useRouter();
const addRole = () => {
  router.push("/organizationFrame/addRoleManage");
};
const edit = (row: { roleId: any }) => {
  router.push({
    path: "/organizationFrame/editRoleManage",
    query: {
      roleId: row.roleId
    }
  });
};
const roleConfig = (row: { roleId: any }) => {
  router.push({
    path: "/organizationFrame/configRoleManage",
    query: {
      roleId: row.roleId
    }
  });
};
const close = async (row: { roleId: any; status: any }) => {
  let postData = {
    roleId: row.roleId,
    status: row.status ? 0 : 1
  };
  let res = await updateStatus(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "编辑成功" });
    getRoleList();
  }
};
const deleteRole = async (row: { roleId: any }) => {
  if (row.roleId) {
    roleId.value = row.roleId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const roleId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    roleId: roleId.value
  };
  let res = await roleDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    roleId.value = null;
    delDialog.value.dialogVisible = false;
    getRoleList();
  }
};

let operator = [
  {
    code: "470072",
    text: "编辑",
    fun: edit,
    noshow: [{ key: "admin", val: [1] }]
  },
  {
    code: "100209",
    text: "权限配置",
    fun: roleConfig,
    noshow: [{ key: "admin", val: [1] }]
  },
  {
    code: "366050",
    text: "关闭",
    fun: close,
    show: { key: "status", val: [1] },
    noshow: [{ key: "admin", val: [1] }]
  },
  {
    code: "366050",
    text: "开启",
    fun: close,
    show: { key: "status", val: [0] },
    noshow: [{ key: "admin", val: [1] }]
  },
  {
    code: "248327",
    type: "danger",
    text: "删除",
    noshow: [{ key: "admin", val: [1] }],
    fun: deleteRole
  }
];
const resetFrom = () => {
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
};
// frame_table
const postState = reactive({
  queryData: {
    name: "" // 角色名称
  },
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      {
        prop: "name",
        label: "角色名称"
      },
      {
        prop: "description",
        label: "描述",
        render: (val: any) => {
          val = val ? val : "-";
          return val;
        }
      },
      { prop: "status", label: "状态", filters: { list: "statusList", key: "status", label: "label" } },
      {
        prop: "open",
        label: "开放配置",
        render: (val: any) => {
          let text = val === 1 ? "开放" : "不开放";
          return text;
        }
      }
    ],
    operator: [],
    operatorConfig: {
      label: "操作"
    },
    listTypeInfo: {
      statusList: [
        { label: "启用", status: 1 },
        { label: "禁用", status: 0 }
      ]
    }
  }
});
const opts = computed(() => {
  return {
    name: {
      labelWidth: "80px",
      label: "角色名称",
      placeholder: "请输入角色名称",
      comp: "el-input"
    }
  };
});
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getRoleList();
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.queryData = data;
  getRoleList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getRoleList();
};
const getRoleList = async () => {
  let postData = {
    name: postState.queryData.name
  };
  let res = await roleList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getRoleList();
});
</script>

<style scoped lang="scss">
.roleManage {
  height: 100%;
  :deep(.t-query-condition.el-form .btn .el-form-item__content) {
    justify-content: flex-start;
  }
}
.post_table {
  width: 100%;
  height: 100%;
  :deep(.header_title) {
    margin-left: 0;
    flex: none !important;
    width: 80%;
    .el-form {
      width: 100%;
    }
  }

  :deep(.toolbar_top) {
    flex: none !important;
    width: 20%;
  }
  .delText {
    padding: 20px;
  }
}
</style>
