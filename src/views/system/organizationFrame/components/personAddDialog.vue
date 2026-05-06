<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 18:43:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-28 15:32:34
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\personAddDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="personDialog" :customClass="'personAddDialog'" @submit="submit">
    <div class="personAddBox flex-box">
      <drogFlex>
        <template #left>
          <div class="personAddorganiza flex-box flex-direction-c">
            <div class="tree_title">组织架构</div>
            <el-input :suffix-icon="Search" v-model="parentId" placeholder="请输入搜索关键词" @input="onQueryChanged" />
            <frameComponentTree
              v-model:organizeId="organizeId"
              ref="dialogComTree"
              class="mt10"
              :width="'212px'"
              :accessCode="props.accessCode"
              :defaultProps="defaultProps"
              @staff-list="resetStaffList"
            >
            </frameComponentTree>
          </div>
        </template>
        <template #right>
          <div class="personAddTable">
            <t-layout-page>
              <t-layout-page-item>
                <t-table
                  :title="tableTitle"
                  ref="selectionTable"
                  :table="table"
                  :columns="table.columns"
                  :isShowPagination="true"
                  @radio-change="radioChange"
                  :row-class-name="tableRowClassName"
                  @size-change="handlesSizeChange"
                  @page-change="handlesCurrentChange"
                  :pager-count="4"
                >
                  <template #toolbar>
                    <el-input
                      :suffix-icon="Search"
                      v-model="table.queryData.name"
                      placeholder="请输入搜索关键词"
                      @input="searchList"
                    />
                  </template>
                </t-table>
              </t-layout-page-item>
            </t-layout-page>
          </div>
        </template>
      </drogFlex>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import drogFlex from "@/components/dragFlex/index.vue";
import frameComponentTree from "@/components/AllTree/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { Search } from "@element-plus/icons-vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const parentId = ref();
const organizeId = ref();
const tableTitle = ref("人员选择");
const radioChangeRow = ref(); //选择的数据
const dialogComTree = ref();
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
const props = withDefaults(defineProps<{ accessCode: any }>(), {
  accessCode: null
});
const emits = defineEmits(["refresh"]);
// const choose = (val: any) => {
//   emits("staffInfo", val);
//   personDialog.value!.dialogVisible = false;
// };
// 选择单选框
const radioChange = (val: any) => {
  radioChangeRow.value = val;
};
const tableRowClassName = (row: any) => {
  // console.log(row, radioChangeRow.value);
  if (row.row.staffId === radioChangeRow.value?.staffId) {
    return "tableBk";
  } else {
    return "";
  }
};
//提交
const submit = () => {
  if (!radioChangeRow.value) {
    $ElMessage.warning({ message: "请选择人员" });
  } else {
    // console.log(radioChangeRow.value);
    emits("refresh", radioChangeRow.value);
    personDialog.value!.dialogVisible = false;
  }
};
let table = reactive({
  firstColumn: { type: "radio", fixed: true },
  total: 0,
  currentPage: 1,
  pageSize: 20,
  queryData: {
    name: "",
    userStatus: 1
  },
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "姓名" },
    { prop: "companyName", label: "单位" },
    { prop: "organizeName", label: "部门" }
  ]
});
const resetStaffList = () => {
  table.currentPage = 1;
  getStaffList(organizeId.value);
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  table.pageSize = val;
  getStaffList(organizeId.value);
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  table.currentPage = val;
  getStaffList(organizeId.value);
};
const searchList = () => {
  getStaffList(organizeId.value);
};
const getStaffList = async (id: number) => {
  let postData = {
    organizeId: id,
    ...table.queryData,
    page: table.currentPage,
    size: table.pageSize
  };
  console.log(postData, "postData");
  let res = await proxy.$api.staffList(postData);
  if (res.code === 20000) {
    table.data = res.data.array;
    table.total = res.data.totalSize;
  }
};
const personDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "组织负责人", footer: true, width: "800px" };
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
const openDialog = () => {
  personDialog.value?.openDialog();
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.personAddDialog) {
  margin-top: 8vh;

  .personAddBox {
    height: 659px;
    overflow: hidden;
    width: 780px;
    background: #fff;
    border-radius: 6px;

    .personAddorganiza {
      height: 100%;
      width: auto;
      padding: 10px;

      .tree_title {
        padding: 0 0 10px 0;
        font-size: 16px;
        font-weight: 700;
        line-height: 35px;
        margin-left: 10px;
        color: var(--el-text-color-primary);
      }
    }

    .personAddTable {
      width: 100%;
      height: 100%;
      display: flex;
      overflow: hidden;
      :deep(.el-pagination) {
        padding: 0 10px;
      }
      .t_layout_page_item {
        padding: 0 !important;
        height: 100%;
        .t-table {
          height: 100%;
          display: flex;
          flex-direction: column;
        }
      }
    }
  }
}

:deep(.personAddDialog .el-dialog__body) {
  padding: 10px;
}
</style>
