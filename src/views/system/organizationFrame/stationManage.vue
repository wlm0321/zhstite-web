<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-09 15:10:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-26 15:28:49
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\stationManage.vue
 * 
-->
<template>
  <div class="postManage flex-box">
    <drogFlex>
      <template #left>
        <div class="postManageTree flex-box flex-direction-c">
          <div class="tree_title mb14 ml14">{{ title }}</div>
          <!-- left tree -->
          <!-- <frameComponentTree
            :defaultProps="defaultProps"
            :defaultExpandedKeys="[1]"
            v-model:organizeId="organizeId"
            @staff-list="resetPostListList"
          ></frameComponentTree> -->
          <frameComponentTree
            ref="frameComponentTreeRef"
            v-model:organizeId="organizeId"
            :defaultProps="defaultProps"
            :defaultExpandedKeys="[1]"
            :level="2"
            :accessCode="336983"
            @staff-list="resetPostListList"
          ></frameComponentTree>
        </div>
      </template>
      <template #right>
        <!-- right table -->
        <div class="post_table">
          <t-adaptive-page
            :opts="opts"
            @size-change="handlesSizeChange"
            @page-change="handlesCurrentChange"
            class="table"
            row-key="id"
            :table="postState.table"
            :columns="postState.table.columns"
            height="100%"
          >
            <template #title>
              <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom"> </t-query-condition>
            </template>
            <template #toolbar>
              <el-button v-if="stringOperator('072912')" type="primary" round @click="addStation"
                ><el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
              >
            </template>
          </t-adaptive-page>
        </div>
      </template>
    </drogFlex>

    <RoleDialog @refresh="refresh" ref="roleDialog" :currentRow="currentRow" :name="'station'"></RoleDialog>
    <ScopeConfigDialog @refresh="refresh" ref="scopeConfigDialog" :currentRow="currentRow" :type="102"></ScopeConfigDialog>
  </div>
</template>

<script setup lang="ts">
import drogFlex from "@/components/dragFlex/index.vue";
import { ref } from "vue";
import { stringOperator, limitsOperator } from "@/utils";
import frameComponentTree from "@/views/workbench/cooperate/components/frameComponent.vue";
import { postList, postInfo } from "@/api/System/station/index";
import { useRouter } from "vue-router";
import RoleDialog from "./components/roleDialog.vue";
import ScopeConfigDialog from "./components/ScopeConfigDialog.vue";
import { cloneDeep } from "lodash";
// import type Node from "element-plus/es/components/tree/src/model/node";
const frameComponentTreeRef = ref();
const organizeId = ref();
const title = ref("组织架构");
const currentRow = ref(); //当前选中打开的row
const router = useRouter();
const roleDialog = ref();
const scopeConfigDialog = ref();
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
const refresh = () => {
  getPostListList(organizeId.value);
};
// 新增
const addStation = () => {
  router.push("/organizationFrame/addStation");
};
//编辑
const edit = (row: { postId: number }) => {
  router.push({
    path: "/organizationFrame/editStation",
    query: {
      postId: row.postId
    }
  });
};
// 角色配置
const roleConfig = (row: any) => {
  currentRow.value = row;
  nextTick(() => {
    roleDialog.value?.openDialog();
  });
};
// 范围配置
const scopeConfig = async (row: any) => {
  let postData = {
    postId: row.postId
  };
  let res = await postInfo(postData);
  if (res.code === 20000) {
    currentRow.value = res.data;
    nextTick(() => {
      scopeConfigDialog.value?.openDialog();
    });
  }
};
let operator = [
  {
    code: "053930",
    text: "编辑",
    fun: edit
  },
  {
    code: "270916",
    text: "角色配置",
    fun: roleConfig
  },
  {
    code: "270916",
    text: "范围配置",
    fun: scopeConfig
  }
];
const resetFrom = () => {
  postState.table.currentPage = 1;
  postState.table.pageSize = 10;
};
// frame_table
const postState = reactive({
  queryData: {
    name: null //  岗位名称
  },
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "name", label: "岗位名称", labelWidth: "80px" },
      {
        prop: "financial",
        label: "是否财务",
        render: (val: any) => {
          let label: any;
          switch (val) {
            case 0:
              label = "否";
              break;
            case 1:
              label = "是";
              break;
          }
          return h("div", { class: "text-l" }, { default: () => label });
        }
      },
      {
        prop: "roleNames",
        label: "配置角色",
        render: (val: any) => {
          return h("div", { class: "text-l" }, { default: () => val?.join(",") });
        }
      }
    ],
    operator: [],
    operatorConfig: {
      label: "操作"
    }
  }
});
const opts = computed(() => {
  return {
    name: {
      label: "岗位名称",
      comp: "el-input",
      span: 1,
      labelWidth: "80px"
    }
  };
});
const resetPostListList = () => {
  postState.table.currentPage = 1;
  getPostListList(organizeId.value);
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getPostListList(organizeId.value);
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getPostListList(organizeId.value);
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.queryData = data;
  getPostListList(organizeId.value);
};

//请求岗位列表
const getPostListList = async (id: number) => {
  let postData = {
    organizeId: id,
    ...postState.queryData,
    size: postState.table.pageSize,
    page: postState.table.currentPage
  };
  let res = await postList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
    // res.data
  }
};
onMounted(() => {});
onActivated(() => {
  frameComponentTreeRef.value.getTree(organizeId.value);
});
</script>

<style scoped lang="scss">
.postManage {
  height: 100%;

  .postManageTree {
    padding: 13px 0 0px 0px;
    width: auto;
    height: 100%;
    .tree_title {
      font-size: 16px;
      font-weight: 600;
      color: var(--el-menu-text-color);
    }
  }

  :deep(.post_table) {
    width: 100%;
    height: 100%;
    .text-l {
      text-align: left;
    }

    .header_title {
      margin-left: 0;
      flex: none;
      width: 80%;

      .el-form {
        width: 100%;
      }
    }

    .el-form-item__content {
      justify-content: flex-start;
    }

    .toolbar_top {
      flex: none;
      width: 20%;
    }
  }
}
</style>
