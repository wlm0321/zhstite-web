<template>
  <div class="driverManage flex-box flex-direction-c" ref="driverManageRef">
    <div class="flex-box flex-between driverManage_condition">
      <div class="w80Per">
        <t-query-condition
          :formOpts="postState"
          :opts="opts"
          @submit="conditionEnter"
          :isExpansion="true"
          :isShowOpen="false"
          @reset="resetForm"
        >
        </t-query-condition>
      </div>
      <div>
        <el-button type="primary" round @click="adDriver()" v-if="stringOperator('328632')"
          ><el-icon class="mr5"><CirclePlus /></el-icon>添加司机</el-button
        >
      </div>
    </div>
    <!-- table -->
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          class="table"
          :table="postState.table"
          :columns="postState.table.columns"
          height="100%"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :stripe="true"
        >
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <personAddDialog :code="328631" @staffinfo="staffInfo" ref="personAddRef" @refresh="refresh"></personAddDialog>
    <allocationDialog ref="allocationRef" title="车辆分配" :currentRow="currentRow" @update-data="getDriver()">
    </allocationDialog>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { driverList, driverBatchAdd, driverCancel, assignmentCar } from "@/api/workbench/driverManage";
import { ElMessageBox } from "element-plus";
import { cloneDeep } from "lodash";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import allocationDialog from "./allocationDialog.vue";
import { limitsOperator, stringOperator } from "@/utils";
const driverManageRef = ref();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
// 筛选条件
const opts = computed(() => {
  return {
    // organizeId: {
    //   label: "组织架构",
    //   placeholder: "请选择组织",
    //   labelWidth: "90px",
    //   comp: "el-select",
    //   changeEvent: "change",
    //   type: "select-arr",
    //   list: "companyList",
    //   arrLabel: "shortName",
    //   arrKey: "id",
    //   listTypeInfo: state.listTypeInfo
    // },
    staffName: {
      label: "司机",
      placeholder: "请输入司机名字",
      labelWidth: "80px",
      comp: "el-input"
    }
  };
});
// let state = reactive({
//   listTypeInfo: {
//     companyList: []
//   }
// });
const allocationRef = ref();
let currentRow: any = ref();
const allocation = (row: any) => {
  currentRow.value = row;
  nextTick(() => {
    allocationRef.value?.openDialog();
  });
};
const revocation = (row: any) => {
  ElMessageBox.confirm("确定撤销分配的车辆吗?", "提示", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning"
  }).then(async () => {
    let postData = {
      card: null,
      driverId: row.driverId
    };
    let data = await assignmentCar(postData);
    if (data.code === 20000) {
      $ElMessage.success({
        message: "撤销成功"
      });
      getDriver();
    }
  });
};
const delDriver = (row: any) => {
  ElMessageBox.confirm("确定取消吗?", "提示", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning"
  }).then(async () => {
    let postData = {
      driverId: row.driverId
    };
    let data = await driverCancel(postData);
    if (data.code === 20000) {
      $ElMessage.success({
        message: "取消成功"
      });
      getDriver();
    }
  });
};
const postState: any = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      // organizeId: null,
      staffName: null
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "staffName", label: "姓名" },
      { prop: "companyName", label: "所属组织" },
      {
        prop: "carNumber",
        label: "分配车辆",
        render: (carNumber: any) => {
          return h(
            "span",
            { style: { color: carNumber === null ? "#F6903E" : "#333" } },
            { default: () => (carNumber === null ? "未分配" : carNumber) }
          );
        }
      }
    ],
    // 操作
    // 100:立即发布,101:已发布,102:待发布,103:待审核,104:审核中,105:草稿,106:已删除,107:待修改
    operator: [],
    operatorConfig: {
      label: "车辆分配",
      width: 180
    },
    listTypeInfo: {
      companyList: []
    }
  }
});
let operator = [
  {
    code: "328633",
    text: "撤销",
    noshow: [{ key: "carId", val: [null] }],
    fun: revocation
  },
  {
    code: "328633",
    text: "分配",
    show: { key: "carId", val: [null] },
    fun: allocation
  },
  {
    //--------菜单|取消|{meeting:driver:cancel}|328635
    code: "328635",
    text: "取消",
    show: { key: "carId", val: [null] },
    fun: delDriver
  }
  // 删除code328634
];

const personAddRef = ref();
const adDriver = () => {
  nextTick(() => {
    personAddRef.value?.openDialog();
  });
};

// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = { ...data };
  getDriver();
};
const resetForm = () => {
  postState.table.currentPage = 1;
};
//table
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getDriver();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getDriver();
};
const getDriver = async () => {
  let postData = { ...postState.table.formData, page: postState.table.currentPage, size: postState.table.pageSize };
  let res = await driverList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
//选择司机弹框
let staffId: any = ref([]);
const staffInfo = async (val: any) => {
  staffId.value = val.value.map((v: any) => v.staffId);
  let postData = {
    staffIds: staffId.value
  };
  let res = await driverBatchAdd(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "添加成功" });
    getDriver();
  }
};
const refresh = () => {
  //刷新
};
// const getMyCompanyList = async () => {
//   let res = await myCompanyList();
//   if (res.code === 20000) {
//     state.listTypeInfo.companyList = res.data.array;
//   }
// };
onMounted(async () => {
  // getMyCompanyList();
  getDriver();
});
</script>

<style scoped lang="scss">
.driverManage {
  width: 100%;
  height: 100%;
  :deep(.driverManage_condition .el-form) {
    .el-form-item__label {
      width: max-content !important;
      padding-left: 0;
    }
  }
  :deep(.flex-table) {
    .header_title,
    .toolbar_top {
      display: none;
    }
  }
}
</style>
