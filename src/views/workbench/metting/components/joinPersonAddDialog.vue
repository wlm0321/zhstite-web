<template>
  <dialogCom
    v-bind="DialogProps"
    ref="personDialog"
    :width="'1000px'"
    :top="'30px'"
    :customClass="'joinPersonAddDialog'"
    @submit="save"
    @cancel="cancel"
  >
    <div class="personAddBox flex-box">
      <drogFlex>
        <template #left>
          <div class="personAddorganiza flex-box flex-direction-c">
            <div class="tree_title">组织架构</div>
            <el-input :suffix-icon="Search" v-model="parentId" placeholder="请输入搜索关键词" @input="onQueryChanged" />
            <joinTree
              v-model:organizeId="organizeId"
              ref="dialogComTree"
              :show-checkbox="props.showCheckd"
              class="mt10"
              :width="'212px'"
              :defaultProps="defaultProps"
              @staff-list="resetStaffList"
              @handle-check="handleCheck"
              :accessCode="props.code"
            >
            </joinTree>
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
                  :rowClickRadio="false"
                  @size-change="handlesSizeChange"
                  @page-change="handlesCurrentChange"
                  :defaultRadioCol="defaultRadioCol"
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
          </div>
        </template>
      </drogFlex>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import drogFlex from "@/components/dragFlex/index.vue";
import { nextTick, ref } from "vue";
import joinTree from "@/views/workbench/metting/components/joinTree/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { Search } from "@element-plus/icons-vue";
// import { cloneDeep } from "lodash";
const parentId = ref();
const organizeId = ref();
const tableTitle = ref("人员选择");
const dialogComTree = ref();
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
interface personFrom {
  personList?: [];
  treeTitle?: string;
  firstColumnType: string;
  showCheckd: boolean;
  code?: any;
  disabledDefault?: string | null;
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  personList: () => [],
  treeTitle: "人员选择",
  firstColumnType: "selection",
  showCheckd: false,
  code: null,
  disabledDefault: null
});
let defaultRadioCol: any = ref(-1);
const showSelect = ref<shows[]>([]);
watch(
  () => props.personList,
  (newValue: any) => {
    console.log(newValue, "personList");
    showSelect.value = newValue;
  }
  // { immediate: true }
);
watch(
  () => props.firstColumnType,
  (newValue: any) => {
    table.firstColumn.type = newValue;
  }
);
const emits = defineEmits(["staffinfo"]);

const handleCheck = () => {};
let table = reactive({
  total: 0,
  currentPage: 1,
  pageSize: 10,
  queryData: {
    name: ""
  },
  rowClickRadio: false,
  firstColumn: { type: props.firstColumnType, fixed: true },
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "姓名", minWidth: "80" },
    { prop: "companyName", label: "单位" },
    { prop: "organizeName", label: "部门" }
  ]
});
export interface shows {
  name: string;
  staffId: number;
}

const selectionTable = ref();
const tagClose = (index: number) => {
  // Index 右侧对应索引
  let ids = currentChangeData.value.map((v: any) => v.staffId); //当前页选中的id
  console.log(ids.includes(showSelect.value[index].staffId));
  // 当前页是否有这个id
  if (ids.includes(showSelect.value[index].staffId)) {
    let rows = table.data.find((vs: any) => vs.staffId === showSelect.value[index].staffId);
    selectionTable.value.toggleRowSelection(rows, false);
    currentChangeData.value.splice(
      currentChangeData.value.findIndex((curr: any) => curr.staffId === showSelect.value[index].staffId),
      1
    );
  }
  // showSelect.value.splice(index, 1);
  showSelect.value.splice(
    showSelect.value.findIndex((show: any) => show.staffId === showSelect.value[index].staffId),
    1
  );
};
const handleSelectionChange = (val: any) => {
  if (handleSelectionStatus.value) {
    //排除第一次回显
    if (val.length > 0 && val.length > currentChangeData.value.length) {
      //新增数据
      let addChangeIndex = val.filter((c: any) => {
        return currentChangeData.value.every((item: any) => {
          return c.staffId != item.staffId;
        });
      });
      if (addChangeIndex.length) {
        showSelect.value.push(...addChangeIndex); //总数据
        currentChangeData.value.push(...addChangeIndex); //当前页数据
      }
    } else {
      //减少的数据
      let downChangeIndex = currentChangeData.value.filter((c: any) => {
        return val.every((item: any) => {
          return c.staffId != item.staffId;
        });
      });
      downChangeIndex.map((down: any) => {
        showSelect.value.splice(
          showSelect.value.findIndex((show: any) => show.staffId === down.staffId),
          1
        );
        // let downShowIndex: any = currentChangeData.value.findIndex((curr: any) => curr.staffId === down.staffId);
        currentChangeData.value.splice(
          currentChangeData.value.findIndex((curr: any) => curr.staffId === down.staffId),
          1
        );
      });
    }
  }
};
const handleRadioChange = (val: any) => {
  console.log(val, handleSelectionStatus.value);
  if (val && props.firstColumnType === "radio" && handleSelectionStatus.value) {
    let arr: any = [];
    arr.push(val);
    showSelect.value = arr;
  }
};
const clearSelect = () => {
  showSelect.value = [];
  selectionTable.value.clearSelection();
};
const save = () => {
  emits("staffinfo", showSelect);
  table.queryData.name = "";
  // searchList();
  nextTick(() => {
    personDialog.value!.cancel();
  });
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
  getStaffList(organizeId.value);
};
const handleSelectionStatus = ref(true);
const currentChangeData: any = ref([]);
const getStaffList = async (id: number) => {
  let postData = {
    organizeId: id,
    ...table.queryData,
    page: table.currentPage,
    size: table.pageSize
  };
  let res = await proxy.$api.staffList(postData);
  if (res.code === 20000) {
    table.data = res.data.array;
    table.total = res.data.totalSize;
    // 回显
    handleSelectionStatus.value = false; // 赋值就触发触发 selectChange
    nextTick(() => {
      if (table.firstColumn.type === "selection") {
        currentChangeData.value = [];
        //不触发 handleSelectionChange
        res.data.array.map((v: any) => {
          let havaId = showSelect.value.filter((per: any) => per.staffId === v.staffId);
          if (havaId.length) {
            selectionTable.value.toggleRowSelection(v, true);
            currentChangeData.value.push(v); //当前页的数据
          }
        });
      } else if (table.firstColumn.type === "radio") {
        res.data.array.map((j: any, index: number) => {
          let havaId = showSelect.value.filter((per: any) => per.staffId === j.staffId);
          if (havaId.length) {
            defaultRadioCol.value = index + 1;
            currentChangeData.value.push(j); //当前页的数据
            console.log(defaultRadioCol.value);
          }
        });
      }

      nextTick(() => {
        handleSelectionStatus.value = true;
      });
    });
  }
};
const personDialog: any = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: props.treeTitle, footer: true, width: "856x" };
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
const openDialog = () => {
  // console.log(props.personList, "personList");
  personDialog.value?.openDialog();
};
// 选择置空
// const selectEmpty = () => {
//   if (table.data.length > 0) {
//     if (table.firstColumn.type === "selection") {
//       table.data.map((v: any) => {
//         let haveId = showSelect.value.some((vv: any) => vv.staffId === v.staffId);
//         haveId && selectionTable.value.toggleRowSelection(v, true);
//         !haveId && selectionTable.value.toggleRowSelection(v, false);
//       });
//     } else if (table.firstColumn.type === "radio") {
//       selectionTable.value.radioVal = null;
//     }
//   }
// };
const cancel = () => {};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.joinPersonAddDialog) {
  #silderRight {
    display: flex;
    background: #f9f9f9;
  }
  .personAddBox {
    height: 659px;
    overflow: hidden;
    width: 100%;
    // background: #fff;
    border-radius: 6px;
    #silderLeft {
      box-shadow: none;
      padding: 10px;
      border: 1px solid #e5e5e5;
      border-radius: 8px;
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
  border-radius: 8px;
  border: 1px solid #e5e5e5;
  .t_layout_page_item {
    padding: 0 !important;
    height: 100%;
    .t-table {
      height: 100%;
      display: flex;
      flex-direction: column;
    }
  }
  .el-pagination {
    padding: 5px 10px;
    margin-top: 10px;
  }
}
.personSelect {
  width: 120px;
  background: #fff;
  // box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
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
:deep(.joinPersonAddDialog .el-dialog__body) {
  background: #f9f9f9;
  padding: 10px;
}
:deep(.t-table .header_wrap) {
  padding-top: 10px;
}
</style>
