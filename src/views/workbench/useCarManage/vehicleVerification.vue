<template>
  <div class="vehicleVerification flex-box flex-direction-c">
    <div class="post_table flex-box flex-between">
      <div class="w75Per">
        <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom" :isExpansion="true" :isShowOpen="false">
          <template #status>
            <el-select v-model="postState.queryData.status" placeholder="请选择状态" clearable>
              <el-option label="待确认" :value="101" />
              <el-option label="已确认" :value="109" />
            </el-select>
          </template>
        </t-query-condition>
      </div>
      <div class="flex-box flex-ver">
        <!-- <el-switch v-model="onlyUndone" class="mr10" active-text="只看待确认" @change="undoneChange" /> -->
        <el-button v-if="stringOperator('328436')" round type="primary" @click="exportStatementFn" :loading="exportLoading"
          >导出记录</el-button
        >
        <div
          v-if="stringOperator('328435')"
          round
          :class="chosenIds.length > 0 ? 'true-button' : 'right-button'"
          @click="openDialog()"
        >
          <span class="font14 flex-box flex-ver">批量确认</span>
        </div>
      </div>
    </div>
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          ref="dynamicEdit"
          :stripe="true"
          :table="postState.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="postState.table.columns"
          @selection-change="selectionChange"
          :row-key="getRowKey"
        >
          <template #startTime="{ scope }">
            {{ parseTime(scope.row.startTime, "{y}-{m}-{d} {h}:{i}") }}
          </template>
          <template #status="{ scope }">
            <div v-if="scope.row.status === 101">待确认</div>
            <div v-else-if="scope.row.status === 109">已确认</div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <dialogCom
      v-bind="DialogProps"
      ref="batchConfirmForm"
      class="hide"
      @submit="batchConfirmSubmit"
      @cancel="cancel"
      @close="closeForm"
    >
      <div class="delText flx-center">共{{ chosenIds.length }}条记录，是否批量确认？</div>
      <div class="delText flx-center">(确认后将无法取消)</div>
    </dialogCom>
    <dialogCom
      v-bind="confirmDialogProps"
      ref="confirmDialog"
      :customClass="'confirmDialog'"
      @submit="confirmSubmit"
      title="任务确认"
    >
      <div class="delText flx-center">是否确认？(确认后将无法取消)</div>
    </dialogCom>
  </div>
</template>
<script setup lang="ts">
import { useRouter, useRoute } from "vue-router";
import dialogCom from "@/components/dialog/index.vue";
import moment from "moment";
import { limitsOperator, stringOperator } from "@/utils";
import {
  driverReportList,
  driverReportConfirm,
  driverReportBatchConfirm,
  driverReportExportList
} from "@/api/workbench/useCarManage";
import { cloneDeep } from "lodash";
import { parseTime, exportStatement } from "@/utils";
import { ElMessage } from "element-plus";

const route = useRoute();
const routePath = ref();
const batchConfirmForm = ref();
const chosenIds: any = ref("");
const dynamicEdit: any = ref<HTMLElement | null>(null);
routePath.value = route.path.split("/");
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const router = useRouter();
// const personList: any = ref([]);
// 预览
const preview = (item: any) => {
  router.push({
    path: `/${routePath.value[1]}/useCarManage/reportInfo`,
    query: { driverReportId: item.driverReportId }
  });
};

// // 只看审批开关状态
// const onlyUndone = ref(false);
// // 只看审批开关change触发
// const undoneChange = (item: any) => {
//   if (item) {
//     postState.queryData.status = 109;
//   } else {
//     postState.queryData.status = null;
//   }
//   getList();
// };

//导出记录
let exportLoading = ref(false);
let addClickEvent = ref(); // 取消导出 fn
let exportTimer = ref(); //定时开关
const exportNotify = ref(); // Notification 通知
const exportStatementFn = async () => {
  exportLoading.value = true;
  exportNotify.value = exportStatement("提示", "warning", true, 2000, closeExport);
  if (addClickEvent.value) {
    document.getElementById("exportBtn")?.removeEventListener("click", addClickEvent.value);
  }
  exportTimer.value = setTimeout(async () => {
    await exportFn();
  }, 1000);
  addClickEvent.value = closeExport;
  nextTick(() => {
    document.getElementById("exportBtn")?.addEventListener("click", addClickEvent.value);
  });
};
const closeExport = () => {
  exportLoading.value = false;
  exportNotify.value.close();
  clearInterval(exportTimer.value);
};
const exportFn = async () => {
  let postData: any = {};
  let data = await driverReportExportList(postData);
  if (data.code === 901060) {
    exportLoading.value = false;
    exportNotify.value.close();
    ElMessage.error("数据导出失败，请稍后重试或联系系统管理员");
    clearInterval(exportTimer.value);
  } else {
    if (data.code !== 20000) {
      exportLoading.value = false;
      ElMessage.error("数据导出失败，请稍后重试或联系系统管理员");
      clearInterval(exportTimer.value);
    }
    if (data?.data.value) {
      window.location.href = data.data.value;
      exportLoading.value = false;
      clearInterval(exportTimer.value);
    }
  }
};

const confirm = (item: any) => {
  if (item.driverReportId) {
    driverReportId.value = item.driverReportId;
    confirmDialog.value?.openDialog();
  }
};
const confirmDialog = ref();
const driverReportId = ref();
const confirmDialogProps = { footer: true };
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getList();
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getList();
};

const openDialog = () => {
  if (chosenIds.value.length > 0) {
    // 检查是否有已确认的数据
    const hasConfirmed = chosenIds.value.some((id: any) => {
      const item: any = postState.table.data.find((dataItem: any) => dataItem.driverReportId === id);
      return item && item.status === 109;
    });

    if (hasConfirmed) {
      $ElMessage.error({ message: "选中的数据中包含已确认的数据，不能进行操作" });
      return;
    }
    batchConfirmForm.value?.openDialog();
  } else {
    $ElMessage.warning({ message: "请选择确认数据" });
  }
};
// const openDialog = () => {
//   if (chosenIds.value.length > 0) {
//     batchConfirmForm.value?.openDialog();
//   } else {
//     $ElMessage.warning({ message: "请选择确认数据" });
//   }
// };

const DialogProps = computed(() => {
  return {
    title: "批量确认",
    footer: true,
    width: "500px",
    footerBtnText: "确认"
  };
});
// 任务确认
const confirmSubmit = async () => {
  let postData = {
    driverReportId: driverReportId.value
  };
  let res = await driverReportConfirm(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "确认成功" });
    driverReportId.value = null;
    confirmDialog.value.dialogVisible = false;
    getList();
  }
};

// 批量确认
const batchConfirmSubmit = async () => {
  let postData = {
    driverReportIds: chosenIds.value
  };
  batchConfirmForm.value.dialogVisible = false;
  let res = await driverReportBatchConfirm(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "确认成功" });
    selectionChange([]);
    dynamicEdit.value.clearSelection();
    chosenIds.value = "";
    getList();
  }
};
const cancel = async () => {};
const closeForm = async () => {};

// 操作
let operator = [
  {
    text: "查看",
    code: true,
    fun: preview,
    noshow: [{ key: "DriverReportStatusIntro", val: ["待确认"] }]
  },
  {
    text: "任务确认",
    fun: confirm,
    code: "328435",
    noshow: [{ key: "DriverReportStatusIntro", val: ["已完成"] }]
  }
];
// 列表数据
const postState = reactive({
  queryData: {
    startTime: null, // 时间
    carNumber: null, // 车牌
    driverStaffName: null, //司机
    status: null as any // 状态
  },
  table: {
    firstColumn: { type: "selection", isPaging: true, fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "startTime", label: "出车开始时间", slotName: "startTime", width: 160 },
      { prop: "carNumber", label: "车牌", width: 120 },
      { prop: "driverStaffName", label: "司机", width: 100 },
      { prop: "startPlace", label: "始发地点", minWidth: 180 },
      { prop: "remark", label: "出车事由" },
      { prop: "totalEstimateMileage", label: "上报里程(公里)", width: 140 },
      { prop: "estimateMileageSum", label: "预估里程(公里)", width: 140 },
      { prop: "status", label: "状态", slotName: "status", width: 80 }
    ],
    // 操作
    operator: [],
    // 操作列样式
    operatorConfig: {
      label: "操作"
    }
  }
});

const opts = computed(() => {
  return {
    startTime: {
      label: "",
      placeholder: "请选择日期",
      comp: "el-date-picker",
      labelWidth: "80px"
    },
    carNumber: {
      label: "",
      comp: "el-input",
      placeholder: "请输入车牌",
      labelWidth: "0px"
    },
    driverStaffName: {
      label: "",
      comp: "el-input",
      placeholder: "请输入司机",
      labelWidth: "0px"
    },
    status: {
      label: "",
      labelWidth: "0px",
      slotName: "status"
    }
  };
});
// 批量选择
const selectionChange = (val: any) => {
  chosenIds.value = val.map((item: any) => item.driverReportId);
};
const getRowKey = (row: any) => {
  return row.driverReportId;
};

const resetFrom = () => {
  postState.queryData.status = null;
  postState.table.currentPage = 1;
  postState.table.pageSize = 10;
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  data.status = postState.queryData.status;
  postState.queryData = {
    ...data,
    status: data.status ? data.status : null,
    startTime: data.startTime ? Date.parse(data.startTime) : null
  };
  getList();
};
// 获取列表
const getList = async () => {
  let params = {
    ...postState.queryData,
    status: postState.queryData.status ? postState.queryData.status : null,
    startTime: null,
    startTimeFrom: postState.queryData.startTime ? moment(postState.queryData.startTime).startOf("day").valueOf() : null,
    startTimeTo: postState.queryData.startTime ? moment(postState.queryData.startTime).endOf("day").valueOf() : null,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await driverReportList(params);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
:deep(.el-form) {
  display: flex !important;
  grid-template-columns: repeat(5, minmax(0px, 20%)) !important;
  .el-select {
    width: 180px;
  }
}
.breadcrumb {
  padding: 20px 0px 0px 0px;
}
.vehicleVerification {
  height: 100%;
  position: relative;
  background: #fff;
  padding: 0px 20px 20px 20px;
  border-radius: 6px;

  .top {
    border-radius: 3px;
    width: 30px;
    height: 20px;
    background: #ff3b30;
    color: #fff;
    font-size: 12px;
    margin-right: 5px;
    min-width: 28px;
  }
  .add {
    height: 30px;
    background: $primary-default-color;
    border-radius: 15px;
    border: none;
    span {
      font-weight: 400;
      color: #ffffff;
    }
  }
  .toConfig {
    position: absolute;
    right: 20px;
    top: 15px;
  }

  // 导航栏添加
  .add-pic {
    position: relative;
    width: 16px;
    height: 16px;
  }

  .t-query-condition.el-form {
    flex: none;
  }

  .header_title {
    margin: 0;
    padding: 0;
  }

  .add-box {
    position: absolute;
    right: 20px;
    top: 18px;
  }

  :deep(.post_table) {
    width: 100%;
    margin-top: 16px;
    .btn {
      margin-left: 2px;
    }

    .t-table .header_wrap {
      margin-bottom: 35px;
    }
  }
}
:deep(.t_layout_page) {
  .header_wrap {
    display: none;
  }
  .el-table {
    margin-top: 14px;
  }
}
.radioBox {
  .radioButton {
    padding-left: 0;
  }
}
.true-button {
  width: 95px;
  border-radius: 15px;
  border: 1px solid $primary-color;
  text-align: center;
  line-height: 30px;
  cursor: pointer;
  background: $primary-color;
  color: #fff;
  margin-left: 20px;
}
.true-button:hover {
  background: #0063ce;
}
.right-button {
  width: 95px;
  height: 30px;
  border-radius: 15px;
  border: 1px solid $primary-color;
  text-align: center;
  line-height: 30px;
  cursor: pointer;
  margin-left: 10px;
}
.copyBtn {
  width: 110px;
}
.hide {
  .hide-c {
    background: #fff;
    padding: 10px 20px 20px 20px;
  }
}
.delText {
  color: #333;
}
:deep(.el-form-item__error) {
  margin-left: 15px;
}
:deep(.el-date-editor) .el-icon {
  color: $primary-default-color;
}
:deep(.el-input) .el-icon {
  color: $primary-default-color;
}
</style>
