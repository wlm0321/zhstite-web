<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-09 15:10:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-12 15:56:27
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\personnelManage.vue
 * 
-->
<template>
  <div class="personnelManage flex-box">
    <!-- left tree -->
    <drogFlex>
      <template #left>
        <div class="postManageTree flex-box flex-direction-c">
          <div class="tree_title mb14 ml14">{{ title }}</div>
          <!-- <frameComponentTree
            :defaultProps="defaultProps"
            :title="title"
            :defaultExpandedKeys="[1]"
            v-model:organizeId="organizeId"
            @staff-list="resetStaffList"
          ></frameComponentTree> -->
          <frameComponentTree
            ref="frameComponentTreeRef"
            v-model:organizeId="organizeId"
            :defaultProps="defaultProps"
            :defaultExpandedKeys="[1]"
            :level="2"
            :access-code="521214"
            @staff-list="resetStaffList"
          ></frameComponentTree>
        </div>
      </template>
      <template #right>
        <div class="post_table">
          <t-adaptive-page
            class="table"
            row-key="id"
            ref="TTablePage"
            :opts="opts"
            :table="postState.table"
            :columns="postState.table.columns"
            @selection-change="selectionChange"
            height="100%"
            @size-change="handlesSizeChange"
            @page-change="handlesCurrentChange"
          >
            <template #title>
              <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom"> </t-query-condition>
            </template>
            <template #toolbar>
              <el-button type="primary" v-if="stringOperator('525508')" round @click="applicationOpen">第三方同步</el-button>
              <el-button type="primary" v-if="stringOperator('021027')" round @click="addPersonel"
                ><el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
              >
            </template>
            <template #operator="{ scope }">
              <el-button v-if="stringOperator('521892')" type="primary" link @click="edit(scope.row)">编辑</el-button>
              <el-popover :visible="scope.row.visible" ref="popoverRef" placement="bottom" title="" :width="120" trigger="click">
                <template #reference>
                  <el-button
                    class="popover_text"
                    type="primary"
                    v-if="stringOperator('533098') || stringOperator('633085') || stringOperator('525508')"
                    link
                    @click="more(scope.row)"
                    @blur.stop="scope.row.visible = !scope.row.visible"
                    >更多</el-button
                  >
                </template>
                <div class="flex-box flex-direction-c flex-ver-left">
                  <el-button
                    v-if="stringOperator('533098') && scope.row.userStatus === 0"
                    text
                    type="primary"
                    bg
                    class="primaryText"
                    @click="forbidden(scope.row)"
                    >启用</el-button
                  >

                  <el-button
                    v-if="stringOperator('533098') && scope.row.userStatus === 1"
                    text
                    type="danger"
                    bg
                    @click="forbidden(scope.row)"
                    >禁用</el-button
                  >
                  <el-button
                    text
                    type="primary"
                    v-if="stringOperator('633085')"
                    class="mt5 ml0 primaryText"
                    @click="configurationType(scope.row)"
                    bg
                    >配置</el-button
                  >
                  <el-button
                    text
                    type="primary"
                    v-if="stringOperator('525508')"
                    class="mt5 ml0 primaryText"
                    @click="thirdpartyStatus(scope.row)"
                    bg
                    >第三方同步状态</el-button
                  >
                </div>
              </el-popover>
            </template>
          </t-adaptive-page>
        </div>
      </template>
    </drogFlex>
    <threeApplicationDialog
      ref="threeApplicationRef"
      :title="threeApplicationTitle"
      @refresh="refresh"
      v-model:staffId="staffId"
      v-model:staffIds="chosenIds"
      @clear-selection="clearSelection"
    ></threeApplicationDialog>
    <!-- 配置 人员类型-->
    <personelTypeDialog
      ref="personelTypeDialogRef"
      title="自定义配置"
      @dialog-submit="dialogSubmit"
      :personelParams="personelTypeRow"
    >
    </personelTypeDialog>
  </div>
</template>

<script setup lang="ts">
import threeApplicationDialog from "./components/threeApplicationDialog.vue";
import drogFlex from "@/components/dragFlex/index.vue";
import { ref } from "vue";
import { stringOperator } from "@/utils";
import { staffList, staffEditStatus, editOther } from "@/api/System/staff";
import frameComponentTree from "@/views/workbench/cooperate/components/frameComponent.vue";
import personelTypeDialog from "./components/personelTypeDialog.vue";
import { cloneDeep } from "lodash";
import { useRouter } from "vue-router";
const frameComponentTreeRef = ref();
const router = useRouter();
const organizeId = ref();
const title = ref("组织架构");
const chosenIds = ref([]); //翻页选中的数据
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
const threeApplicationRef = ref();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const threeApplicationTitle = ref("");
let staffId = ref();
// const more = (row: any) => {
//   console.log(row);
//   postState.table.data.map((item: any) => {
//     item.visible = false;
//   });
//   nextTick(() => {
//     row.visible = !row.visible;
//   });
// };
const more = (row: any) => {
  postState.table.data.forEach((item: any) => {
    row.id === item.id ? (item.visible = !row.visible) : (item.visible = false);
  });
};
// 获取ref
const TTablePage: any = ref<HTMLElement | null>(null);
const applicationOpen = () => {
  if (!chosenIds.value.length) {
    $ElMessage.warning({ message: "请选择人员" });
    return;
  }
  threeApplicationTitle.value = "第三方应用";
  nextTick(() => {
    threeApplicationRef.value?.openDialog();
  });
};
const thirdpartyStatus = (data: any) => {
  data.visible = !data.visible;
  staffId.value = data.staffId;
  threeApplicationTitle.value = "第三方同步状态";
  nextTick(() => {
    threeApplicationRef.value?.openDialog();
  });
};
const addPersonel = () => {
  router.push("/organizationFrame/addStaff");
};
//编辑
const edit = (row: { staffId: any }) => {
  router.push({
    path: "/organizationFrame/editStaff",
    query: {
      staffId: row.staffId
    }
  });
};
//人员配置类型
const personelTypeDialogRef = ref();
const personelTypeRow: any = ref();
const configurationType = async (row: any) => {
  row.visible = !row.visible;
  personelTypeRow.value = row;
  nextTick(() => {
    personelTypeDialogRef.value?.openDialog();
  });
};
const dialogSubmit = async (val: any) => {
  let postData = {
    staffId: personelTypeRow.value.staffId,
    type: val.type,
    areaCode: val.areaCode,
    landLine: val.landLine
  };
  let data = await editOther(postData);
  if (data.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    personelTypeDialogRef.value?.closeDialog();
    getStaffList(organizeId.value);
  }
};
const clearSelection = () => {
  console.log(TTablePage.value, TTablePage.value.$options);
  TTablePage.value.clearSelection();
};
const refresh = () => {};
// 禁用
const forbidden = async (row: any) => {
  let postData = {
    staffId: row.staffId
  };
  let res = await staffEditStatus(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    getStaffList(organizeId.value);
  }
};
//选中的数据
const selectionChange = (val: any) => {
  let chosenIdsList = val.map((item: { id: any }) => item.id);
  chosenIds.value = chosenIdsList;
  // console.log("翻页选中的所有值", chosenIds);
};
const resetFrom = () => {
  TTablePage.value.clearSelection();
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
};
// frame_table
const postState = reactive({
  queryData: {
    name: "" // 组织名称
  },
  table: {
    ref: "TTablePage",
    firstColumn: { type: "selection", isPaging: true, fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "name", label: "姓名" },
      { prop: "phone", label: "手机号" },
      { prop: "companyName", label: "单位" },
      { prop: "organizeName", label: "部门" },
      { prop: "postName", label: "岗位" },
      { prop: "userStatus", label: "状态", filters: { list: "statusList", key: "userStatus", label: "label" } },
      {
        prop: "operator",
        label: "操作",
        slotName: "operator"
      }
    ],
    listTypeInfo: {
      statusList: [
        { label: "启用", userStatus: 1 },
        { label: "禁用", userStatus: 0 }
      ]
    }
  }
});
const opts = computed(() => {
  return {
    search: {
      label: "姓名、手机号码",
      comp: "el-input",
      span: 1
    },
    postName: {
      label: "岗位名称",
      comp: "el-input",
      span: 1
    }
  };
});
const resetStaffList = () => {
  postState.table.currentPage = 1;
  TTablePage.value.clearSelection();
  getStaffList(organizeId.value);
};
const getStaffList = async (id: number) => {
  let postData = cloneDeep({
    organizeId: id,
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    ...postState.queryData
  });
  let res = await staffList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data?.array.map((item: any) => {
      return {
        ...item,
        visible: false
      };
    });
    postState.table.total = res.data.totalSize;
    // postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.queryData = data;
  getStaffList(organizeId.value);
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getStaffList(organizeId.value);
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getStaffList(organizeId.value);
};
onActivated(() => {
  frameComponentTreeRef.value.getTree(organizeId.value);
});
</script>

<style scoped lang="scss">
:deep(.primaryText) {
  &:hover {
    color: var(--el-color-primary);
    background-color: var(--el-fill-color);
  }
}
.personnelManage {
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
