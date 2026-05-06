<template>
  <div class="insuranceRecord flex-box flex-direction-c" ref="insuranceRecordRef">
    <div class="flex-box flex-between insuranceRecord_condition">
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
        <el-button v-if="stringOperator('328734')" type="primary" round @click="addRecord">
          <el-icon class="mr5"><CirclePlus /></el-icon>新增记录</el-button
        >
      </div>
    </div>
    <!-- table -->
    <t-layout-page class="flex-table mt1">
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
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { stringOperator } from "@/utils";
import dialogCom from "@/components/dialog/index.vue";
import { carInsuranceList, carInsuranceDel } from "@/api/workbench/useCarManage";
import { parseTime } from "@/utils";
// import { limitsOperator } from "@/utils";
import { ref } from "vue";
import moment from "moment";
import { useRouter } from "vue-router";
const router = useRouter();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const insuranceRecordRef = ref();
// 筛选条件
const opts = computed(() => {
  return {
    insuranceDate: {
      label: "投保日期",
      value: "insuranceDate",
      type: "date",
      comp: "el-date-picker",
      bind: {
        type: "daterange",
        rangeSeparator: "-",
        startPlaceholder: "开始日期",
        endPlaceholder: "结束日期",
        valueFormat: "YYYY-MM-DD"
      }
    },
    expirationDate: {
      label: "到期时间",
      value: "expirationDate",
      type: "date",
      comp: "el-date-picker",
      bind: {
        type: "daterange",
        rangeSeparator: "-",
        startPlaceholder: "开始日期",
        endPlaceholder: "结束日期",
        valueFormat: "YYYY-MM-DD"
      }
    },
    carNumber: {
      label: "车牌号",
      placeholder: "请输入车牌号",
      labelWidth: "80px",
      comp: "el-input"
    }
  };
});
const addRecord = () => {
  router.push({
    path: "/workbench/useCarManage/insuranceInfo"
  });
};
const view = (row: any) => {
  let isView = 1;
  router.push({
    path: "/workbench/useCarManage/insuranceInfo",
    query: { carInsuranceId: row.carInsuranceId, isView: isView }
  });
};
const edit = (row: any) => {
  router.push({
    path: "/workbench/useCarManage/insuranceInfo",
    query: { carInsuranceId: row.carInsuranceId }
  });
};
const del = async (row: any) => {
  if (row.carInsuranceId) {
    carInsuranceId.value = row.carInsuranceId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const carInsuranceId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    carInsuranceId: carInsuranceId.value
  };
  let res = await carInsuranceDel(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    carInsuranceId.value = null;
    delDialog.value.dialogVisible = false;
    getList();
  }
};

const postState: any = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      insuranceDateFrom: null,
      insuranceDateTo: null,
      expirationTimeFrom: null,
      expirationTimeTo: null
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "carNumber", label: "车牌" },
      {
        prop: "insuranceDate",
        label: "投保日期",
        minWidth: 100,
        render: (insuranceDate: any) => {
          return h("span", {}, { default: () => (insuranceDate ? parseTime(insuranceDate, "{y}-{m}-{d}") : "") });
        }
      },
      { prop: "totalExpenses", label: "投保金额合计(元)", minWidth: 140 },
      { prop: "actualPaid", label: "实际支付(元)", minWidth: 120 },
      { prop: "insuranceCompany", label: "保险公司" },
      { prop: "commercial", label: "商业险(元)", minWidth: 100 },
      { prop: "compulsoryTraffic", label: "交强险(元)", minWidth: 100 },
      {
        prop: "expirationTime",
        label: "到期时间",
        minWidth: 100,
        render: (expirationTime: any) => {
          return h("span", {}, { default: () => (expirationTime ? parseTime(expirationTime, "{y}-{m}-{d}") : "") });
        }
      }
    ],
    // 操作
    operator: [
      { text: "查看", fun: view },
      { code: "328735", text: "编辑", fun: edit },
      { code: "328736", text: "删除", fun: del }
    ],
    operatorConfig: {
      //   label: "车辆分配",
      width: 140
    }
  }
});

// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = {
    ...data,
    insuranceDateFrom: data.insuranceDate ? moment(data.insuranceDate[0]).startOf("day").valueOf() : null,
    insuranceDateTo: data.insuranceDate ? moment(data.insuranceDate[1]).endOf("day").valueOf() : null,
    expirationTimeFrom: data.expirationDate ? moment(data.expirationDate[0]).startOf("day").valueOf() : null,
    expirationTimeTo: data.expirationDate ? moment(data.expirationDate[1]).endOf("day").valueOf() : null
  };
  getList();
};
const getList = async () => {
  let postData = {
    ...postState.table.formData,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await carInsuranceList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
  }
};
const resetForm = () => {
  postState.table.currentPage = 1;
  postState.table.formData.insuranceDateFrom = null;
  postState.table.formData.insuranceDateTo = null;
  postState.table.formData.expirationTimeFrom = null;
  postState.table.formData.expirationTimeTo = null;
  getList();
};
//table
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getList();
};
onMounted(() => {
  getList();
});
onActivated(() => {
  getList();
});
</script>

<style scoped lang="scss">
.insuranceRecord {
  width: 100%;
  height: 100%;
  :deep(.insuranceRecord_condition .el-form) {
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
