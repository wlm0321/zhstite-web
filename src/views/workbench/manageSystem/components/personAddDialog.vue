<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 18:43:01
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-03-11 09:11:52
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\manageSystem\components\personAddDialog.vue
 * 
-->
<template>
  <dialogCom
    v-bind="DialogProps"
    ref="personDialog"
    :width="'1000px'"
    :top="'30px'"
    :customClass="'personAddDialog'"
    @submit="save"
  >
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
              :defaultProps="defaultProps"
              @staff-list="resetStaffList"
              :accesscode="982853"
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
                  @selection-change="handleSelectionChange"
                  @radio-change="handleRadioChange"
                  row-key="staffId"
                  :isShowPagination="true"
                  @size-change="handlesSizeChange"
                  @page-change="handlesCurrentChange"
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
          <div class="personSelect" v-if="firstColumnType === 'selection'">
            <div class="title">已选择</div>
            <div class="select-con mt13">
              <el-tag class="mb6" v-for="(tag, index) in showSelect" :key="tag.staffId" closable @close="tagClose(index)">
                {{ tag.name }}
              </el-tag>
            </div>
            <div class="text-center">
              <el-button @click="clearSelect">清空</el-button>
            </div>
            <!-- {{ showSelect.map((v: any) => v.name).toString() }} -->
          </div>
        </template>
      </drogFlex>
    </div>
    <!-- <div class="flex-box flex-ver mt10">
      <el-button type="primary" @click="save">保存</el-button>
    </div> -->
  </dialogCom>
</template>

<script setup lang="ts">
import drogFlex from "@/components/dragFlex/index.vue";
import { nextTick, ref } from "vue";
import frameComponentTree from "@/components/AllTree/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { Search } from "@element-plus/icons-vue";
const parentId = ref();
const organizeId = ref();
const tableTitle = ref("人员选择");
const dialogComTree = ref();
const defaultProps = {
  children: "childrens",
  label: "name"
};
interface personFrom {
  personList?: [];
  treeTitle: string;
  firstColumnType?: string;
}
const props = withDefaults(defineProps<personFrom>(), {
  personList: () => [],
  treeTitle: "组织负责人",
  firstColumnType: "selection"
});
watch(
  () => props.personList,
  newValue => {
    showSelect.value = newValue;
  }
);
watch(
  () => props.firstColumnType,
  newValue => {
    table.firstColumn.type = newValue;
  }
);
console.log(props.firstColumnType, "props.firstColumnType");
const emits = defineEmits(["staffinfo"]);
// const choose = (val: any) => {
//   console.log(val);
//   emits("staffinfo", val);
// };
let table = reactive({
  total: 0,
  currentPage: 1,
  pageSize: 10,
  queryData: {
    name: ""
  },
  firstColumn: { type: props.firstColumnType, fixed: true },
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "姓名", minWidth: "80" },
    { prop: "companyName", label: "单位" },
    { prop: "organizeName", label: "部门" }
  ]
});
// 多选
// const selectList = ref([]);
export interface shows {
  name: string;
  staffId: number;
}
const showSelect = ref<shows[]>([]);
const selectionTable = ref();
const tagClose = (index: number) => {
  let ids = table.data.map((v: any) => v.staffId);
  if (ids.includes(showSelect.value[index].staffId)) {
    let rows = table.data.find((vs: any) => vs.staffId === showSelect.value[index].staffId);
    selectionTable.value.toggleRowSelection(rows, false);
  }
  showSelect.value.splice(index, 1);
};
const handleSelectionChange = (val: any) => {
  if (val.length > 0) {
    let showId = showSelect.value.map((v: any) => v.staffId);
    val.map((v: any, index: number) => {
      if (!showId.includes(v.staffId)) {
        showSelect.value.push(val[index]);
      }
    });
  }
  // selectList.value = val;
};
const handleRadioChange = (val: any) => {
  showSelect.value.push(val);
};
const clearSelect = () => {
  showSelect.value = [];
  selectionTable.value.clearSelection();
};
const save = () => {
  emits("staffinfo", showSelect);
  personDialog.value!.dialogVisible = false;
};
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
const { proxy } = getCurrentInstance() as any;
const searchList = () => {
  console.log(table.queryData);
  getStaffList(organizeId.value);
};
const getStaffList = async (id: number) => {
  let postData = {
    organizeId: id,
    ...table.queryData,
    page: table.currentPage,
    size: table.pageSize
  };
  // console.log(postData, "postData");
  let res = await proxy.$api.staffList(postData);
  if (res.code === 20000) {
    table.data = res.data.array;
    // selectList.value = [];
    table.total = res.data.totalSize;
    // 回显
    nextTick(() => {
      table.data.map((v: any) => {
        showSelect.value.map((vv: any) => {
          if (v.staffId === vv.staffId && table.firstColumn.type === "selection") {
            selectionTable.value.toggleRowSelection(v, true);
          } else if (v.staffId === vv.staffId && table.firstColumn.type === "radio") {
            selectionTable.value.setCurrentRow(v, true);
          }
        });
      });
    });
  }
};
const personDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: props.treeTitle, footer: true, width: "856x" };
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
const openDialog = () => {
  personDialog.value?.openDialog();
};
defineExpose({ openDialog, getStaffList });
</script>

<style scoped lang="scss">
:deep(.personAddDialog) {
  #silderRight {
    display: flex;
    background: #f9f9f9;
  }
  .personAddBox {
    height: 659px;
    overflow: hidden;
    width: 100%;
    background: #fff;
    border-radius: 6px;
    #silderLeft {
      box-shadow: none;
      padding: 10px;
    }
    .tree_title {
      padding: 0 0 10px 0;
      font-size: 16px;
      font-weight: 700;
      line-height: 35px;
      margin-left: 10px;
      color: var(--el-text-color-primary);
    }
    .personAddorganiza {
      height: 100%;
    }
  }
}
:deep(.personAddTable) {
  flex: 1;
  height: 100%;
  overflow: hidden;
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
.personSelect {
  width: 120px;
  background: #fff;
  box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
  border-radius: 8px;
  border: 1px solid #e5e5e5;
  margin-left: 10px;
  padding: 16px 5px 10px 5px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  align-items: center;
  .title {
    font-size: 14px;
    font-family: PingFangSC-Semibold, PingFang SC;
    font-weight: 600;
    color: #333333;
  }
  .select-con {
    width: 100%;
    height: 100%;
    overflow-y: auto;
    margin-bottom: 8px;
  }
}
:deep(.personAddDialog .el-dialog__body) {
  background: #f9f9f9;
  padding: 10px;
}
</style>
