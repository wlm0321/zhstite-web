<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-08 09:57:57
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-26 15:26:38
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\framework.vue
 * 
-->
<template>
  <div class="framework flex-box">
    <!-- left tree -->
    <drogFlex>
      <template #left>
        <div class="frameworkTree flex-box flex-direction-c">
          <div class="tree_title mb14 ml14">{{ title }}</div>
          <frameComponentTree
            ref="frameComponentTreeRef"
            v-model:organizeId="organizeId"
            :defaultProps="defaultProps"
            :defaultExpandedKeys="[1]"
            :level="2"
            :accessCode="334898"
            @staff-list="resetStaffList"
          ></frameComponentTree>
        </div>
      </template>
      <template #right>
        <!-- right table -->
        <div class="frame_table">
          <t-adaptive-page
            class="table"
            :opts="opts"
            row-key="id"
            @size-change="handlesSizeChange"
            @page-change="handlesCurrentChange"
            :table="frameState.table"
            :columns="frameState.table.columns"
            height="100%"
          >
            <template #title>
              <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom">
                <template #radio>
                  <el-radio-group v-model="frameState.queryData.projectDept">
                    <el-radio :value="1" @click.prevent="radioChange()">只查看项目部</el-radio>
                  </el-radio-group>
                </template>
              </t-query-condition>
            </template>
            <template #toolbar>
              <el-button v-if="stringOperator('955876')" round type="primary" @click="addFrame(102)"
                ><el-icon class="mr5"><CirclePlus /></el-icon>新增部门</el-button
              >
              <el-button type="primary" round v-if="stringOperator('955876')" @click="addFrame(101)"
                ><el-icon class="mr5"><CirclePlus /></el-icon>新增单位</el-button
              >
            </template>
          </t-adaptive-page>
        </div>
      </template>
    </drogFlex>
    <!-- 配置 是否门户-->
    <unitTypeDialog ref="unitDialogRef" title="自定义配置" @change-portal="changePortal" :portal="unitTypeRow?.portal">
    </unitTypeDialog>
  </div>
</template>

<script setup lang="ts">
import drogFlex from "@/components/dragFlex/index.vue";
import unitTypeDialog from "./components/unitTypeDialog.vue";
import frameComponentTree from "@/views/workbench/cooperate/components/frameComponent.vue";
import { organizeList } from "@/api/System/organize/index";
import { cloneDeep } from "lodash";
import { ref } from "vue";
import { computed } from "vue";
import { useRouter } from "vue-router";
import { limitsOperator, stringOperator } from "@/utils";
import { organizeEdit } from "@/api/System/organize/index";
const router = useRouter();
const organizeId = ref();
const title = ref("组织架构");
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
const frameComponentTreeRef = ref();
const addFrame = (val: number) => {
  router.push({
    path: "/organizationFrame/addFrameWork",
    query: {
      type: val
    }
  });
};
//配置
const unitTypeRow: any = ref();
const unitDialogRef = ref();
const configurationType = (row: any) => {
  console.log(row);
  unitTypeRow.value = row;
  nextTick(() => {
    unitDialogRef.value?.openDialog();
  });
};
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const changePortal = async (row: any) => {
  console.log(row);
  let postData = {
    ...unitTypeRow.value,
    portal: row
  };
  let data = await organizeEdit(postData);
  if (data.code === 20000) {
    $ElMessage.success({ message: "修改成功" });
    unitDialogRef.value?.closeDialog();
    nextTick(() => {
      getStaffList(organizeId.value);
    });
  }
};
// edit
const edit = (row: { organizeId: any; type: any }) => {
  router.push({ path: "/organizationFrame/editFrameWork", query: { organizeId: row.organizeId, type: row.type } });
};
let operator = [
  {
    code: "682650",
    text: "编辑",
    fun: edit
  },
  {
    // 只展示 类型为单位的 且有选配置权限
    code: "839289",
    text: "配置",
    show: { key: "type", val: [101] },
    fun: configurationType
  }
];
const resetFrom = () => {
  frameState.table.currentPage = 1;
  frameState.table.pageSize = 20;
};
// frame_table
const frameState = reactive({
  queryData: {
    search: null, // 组织名称
    type: null, // 类别
    projectDept: 0 //
  },
  listTypeInfo: {
    categoryList: [
      {
        label: "单位",
        value: "101"
      },
      {
        label: "部门",
        value: "102"
      }
    ]
  },
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "hrCode", label: "编号" },
      { prop: "shortName", label: "组织名称" },
      { prop: "OrganizeTypeIntro", label: "类别" },
      { prop: "personChargeName", label: "负责人" },
      {
        prop: "portal",
        label: "是否门户",
        render: (row: any) => {
          return h("div", { class: "text_l" }, { default: () => (row === 0 ? "否" : "是") });
        }
      }
    ],
    operator: [],
    // 操作列样式
    operatorConfig: {
      label: "操作"
    }
  }
});
const resetStaffList = () => {
  frameState.table.currentPage = 1;
  getStaffList(organizeId.value);
};
const radioChange = () => {
  frameState.queryData.projectDept = frameState.queryData.projectDept === 0 ? 1 : 0;
  getStaffList(organizeId.value);
};
const getStaffList = async (id: number) => {
  let postData = cloneDeep({
    parentId: id,
    page: frameState.table.currentPage,
    size: frameState.table.pageSize,
    ...frameState.queryData
  });
  postData.projectDept = postData.projectDept ? 1 : (null as any);
  let res = await organizeList(postData);
  if (res.code === 20000) {
    frameState.table.data = res.data.array;
    frameState.table.total = res.data.totalSize;
    frameState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
const opts = computed(() => {
  return {
    search: {
      label: "组织名称",
      placeholder: "请输入组织名称或编号",
      comp: "el-input",
      labelWidth: "80px"
    },
    type: {
      label: "类别",
      placeholder: "请选择类别",
      comp: "el-select",
      changeEvent: "changeCategory",
      type: "select-arr",
      list: "categoryList",
      arrLabel: "label",
      arrKey: "value",
      event: "select",
      labelWidth: "50px",
      listTypeInfo: frameState.listTypeInfo
    },
    projectDept: {
      className: "radioClass",
      slotName: "radio"
    }
  };
});
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  frameState.table.pageSize = val;
  getStaffList(organizeId.value);
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  frameState.table.currentPage = val;
  getStaffList(organizeId.value);
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  frameState.table.currentPage = 1;
  frameState.queryData = data;
  getStaffList(organizeId.value);
};
onActivated(() => {
  frameComponentTreeRef.value.getTree(organizeId.value);
});
</script>

<style scoped lang="scss">
.framework {
  height: 100%;
  .frameworkTree {
    padding: 13px 0 0px 0px;
    width: auto;
    height: 100%;
    .tree_title {
      font-size: 16px;
      font-weight: 600;
      color: var(--el-menu-text-color);
    }
  }
  :deep(.frame_table) {
    width: 100%;
    height: 100%;
    .text_l {
      text-align: left;
    }
    .header_title {
      margin-left: 0;
      flex: none;
      width: 80%;

      .el-form {
        width: 100%;
      }
      .btn {
        margin-left: -40%;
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
