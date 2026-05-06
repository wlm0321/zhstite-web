<template>
  <div class="maintenance flex-box flex-direction-c" ref="maintenanceRef">
    <div class="flex-box flex-between maintenance_condition">
      <div class="w75Per">
        <t-query-condition
          :opts="opts"
          @submit="conditionEnter"
          :isExpansion="true"
          :isShowOpen="false"
          @reset="resetForm"
        ></t-query-condition>
      </div>
      <div>
        <!-- <el-button type="" round> 导入 </el-button> -->
        <el-button v-if="stringOperator('328831')" type="primary" round @click="maintenanceAdd()">
          <el-icon class="mr5"><CirclePlus /></el-icon>新增
        </el-button>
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
          <template #maintenanceDate="{ scope }"> {{ parseTime(scope.row.maintenanceDate, "{y}-{m}-{d} {h}:{i}") }} </template>
          <template #mileage="{ scope }"> {{ scope.row.mileage }} </template>
          <template #actualPaid="{ scope }"> {{ scope.row.actualPaid }} </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="tsx">
import { ref } from "vue";
import moment from "moment";
// import { cloneDeep } from "lodash";
import { parseTime, stringOperator } from "@/utils";
import { carMaintenanceList } from "@/api/workbench/useCarManage";
import { useRouter } from "vue-router";
const router = useRouter();

// 数字千位分隔符
// const thousands = (num: any) => {
//   var str = num.toString();
//   var reg = str.indexOf(".") > -1 ? /(\d)(?=(\d{3})+\.)/g : /(\d)(?=(?:\d{3})+$)/g;
//   return str.replace(reg, "$1,");
// };
const maintenanceRef = ref();
// 筛选条件
const opts = computed(() => {
  return {
    carNumber: {
      label: "车牌号",
      value: "carNumber",
      placeholder: "请输入车牌号",
      comp: "el-input"
    },
    // cooperateCompanyName: {
    //   label: "维保单位",
    //   value: "cooperateCompanyName",
    //   placeholder: "请输入维保单位",
    //   comp: "el-input"
    // },
    type: {
      label: "维保类别",
      placeholder: "请选择类别",
      comp: "el-select",
      changeEvent: "change",
      type: "select-arr",
      list: "typeList",
      arrLabel: "label",
      arrKey: "value",
      listTypeInfo: state.listTypeInfo
    },
    maintenanceDate: {
      label: "维保时间",
      value: "maintenanceDate",
      type: "date",
      comp: "el-date-picker",
      bind: {
        valueFormat: "x"
      }
    }
  };
});
// 筛选状态list
let state = reactive({
  listTypeInfo: {
    typeList: [
      {
        value: 101,
        label: "维修"
      },
      {
        value: 102,
        label: "保养"
      }
    ]
  }
});
// 新增
const maintenanceAdd = () => {
  router.push({
    path: "/workbench/useCarManage/maintenanceAdd"
  });
};
// 操作-审核
const check = (row: any) => {
  router.push({
    path: "/workbench/useCarManage/maintenanceCheck",
    query: { carMaintenanceId: row.carMaintenanceId }
  });
};
// 操作-查看
const view = (row: any) => {
  router.push({
    path: "/workbench/useCarManage/maintenanceCheck",
    query: { carMaintenanceId: row.carMaintenanceId, isView: 1 }
  });
};
const postState = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      carNumber: ""
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "carNumber", label: "车牌", bind: { fontWeight: 600 } },
      { prop: "MaintenanceTypeIntro", label: "维修类别" },
      { prop: "submitStaffName", label: "发起人" },
      { prop: "maintenanceDate", label: "维保时间", slotName: "maintenanceDate" },
      { prop: "mileage", label: "维保里程", slotName: "mileage" },
      { prop: "cooperateCompanyName", label: "维保单位" },
      { prop: "project", label: "维保项目" },
      { prop: "actualPaid", label: "实际支付(元)", slotName: "actualPaid" }
    ],
    operator: [
      {
        code: "328732",
        text: "审核",
        fun: check,
        show: { key: "confirmStatus", val: [101] }
      },
      {
        text: "查看",
        fun: view,
        show: { key: "confirmStatus", val: [102] }
      }
    ],
    operatorConfig: {
      label: "操作"
    }
  }
});
// let operator = [];
// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = {
    ...data,
    maintenanceDateFrom: data.maintenanceDate ? moment(data.maintenanceDate).startOf("day").valueOf() : null,
    maintenanceDateTo: data.maintenanceDate ? moment(data.maintenanceDate).endOf("day").valueOf() : null
  };
  getList();
};
const resetForm = () => {
  postState.table.currentPage = 1;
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
const getList = async () => {
  let postData = {
    ...postState.table.formData,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await carMaintenanceList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
    // postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getList();
});
onActivated(() => {
  getList();
});
</script>

<style scoped lang="scss">
:deep(.maintenance_condition) {
  .w80Per {
    width: 100% !important;
  }
  .el-form-item.btn_flex_end {
    min-width: 20% !important;
  }
}
:deep(.t-query-condition.el-form) {
  display: flex !important;
}
:deep(.el-select__wrapper.is-filterable) {
  width: 150px !important;
}
.maintenance {
  width: 100%;
  height: 100%;
  :deep(.maintenance_condition .el-form) {
    padding-bottom: 1px;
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
