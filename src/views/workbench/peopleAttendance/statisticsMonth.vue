<template>
  <div class="statisticsMonth">
    <div class="flex-box flex-between">
      <div>
        <t-query-condition :opts="opts" @submit="conditionEnter" :reset="false" :isExpansion="true" :isShowOpen="false">
          <template #fromTime>
            <el-date-picker
              v-model="post.info.fromTime"
              type="daterange"
              unlink-panels
              range-separator="-"
              start-placeholder="请选择开始时间"
              end-placeholder="请选择结束时间"
            />
          </template>
          <template #fromType>
            <el-select v-model="post.info.fromType" @change="formTypeChange" placeholder="请选择考勤组" style="width: 100px">
              <el-option label="按考勤组" :value="101" />
              <el-option label="按组织" :value="102" />
              <el-option label="按员工" :value="103" />
            </el-select>
          </template>
          <template #attendanceGroupId v-if="post.info.fromType === 101">
            <el-select v-model="post.info.attendanceGroupId" placeholder="请选择考勤组" style="width: 100px">
              <el-option
                v-for="item in options"
                :key="item.attendanceGroupId"
                :label="item.name"
                :value="item.attendanceGroupId"
              />
            </el-select>
          </template>
          <template #organizationId v-if="post.info.fromType === 102">
            <el-input
              v-model="post.info.organizeIdsName"
              readonly
              @click="changeOrganizationDialog"
              placeholder="请选择组织"
            ></el-input>
          </template>
          <template #staffId v-if="post.info.fromType === 103">
            <el-input v-model="post.info.staffIdName" readonly @click="changePersonDialog" placeholder="请选择员工"></el-input>
          </template>
        </t-query-condition>
      </div>
      <div>
        <el-dropdown>
          <el-button round type="primary" :loading="exportLoading"
            >导出报表<el-icon class="el-icon--right"><arrow-down /></el-icon
          ></el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="exportStatementFn('default')">月度汇总统计</el-dropdown-item>
              <el-dropdown-item @click="exportStatementFn('Month')">月度每日统计</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
        <!-- <el-button round type="primary" @click="exportStatementFn" :loading="exportLoading">导出报表</el-button> -->
      </div>
    </div>
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          :table="post.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="post.table.columns"
        >
          <template #lateNumber="{ scope }">
            <el-button type="primary" link @click="changeType(1, scope.row)">{{ scope.row.lateNumber }}</el-button>
          </template>
          <template #unSignInNumber="{ scope }">
            <el-button type="primary" link @click="changeType(2, scope.row)">{{ scope.row.unSignInNumber }}</el-button>
          </template>
          <template #unSignOutNumber="{ scope }">
            <el-button type="primary" link @click="changeType(3, scope.row)">{{ scope.row.unSignOutNumber }}</el-button>
          </template>
          <template #absenteeismNumber="{ scope }">
            <el-button type="primary" link @click="changeType(4, scope.row)">{{ scope.row.absenteeismNumber }}</el-button>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <!-- 考勤缺卡详情弹框 -->
    <attendanceFailDialog
      ref="attendanceFailDialogRef"
      :paramsinfo="paramsinfo"
      :failType="failType"
      :title="dialigTitle"
    ></attendanceFailDialog>
    <!-- 组织弹框 -->
    <organizationDialog @organize="organize" :defaultChecked="post.info.organizeIds" ref="organizationRef" :code="826244">
    </organizationDialog>
    <!-- 员工弹窗 -->
    <personAddDialog @staffinfo="staffInfo" :code="826244" :personList="personList" ref="personAddRef"></personAddDialog>
  </div>
</template>
<script setup lang="ts">
import { statistic, attendanceGroupList, statisticExport, statisticExportForMonth } from "@/api/workbench/peopleAttendance";
import { reactive } from "vue";
import { parseTime, exportStatement, downloadRes } from "@/utils";
import attendanceFailDialog from "@/views/workbench/peopleAttendance/components/attendanceFailDialog.vue";
import organizationDialog from "@/views/workbench/chairmanDynamic/components/organizationDialog.vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import { ElMessage } from "element-plus";
import moment from "moment";
let exportLoading = ref(false);
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getstatistic();
};
let addClickEvent = ref(); // 取消导出 fn
const exportNotify = ref(); // Notification 通知
let exportTimer = ref(); //定时开关
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getstatistic();
};
const post: any = reactive({
  info: {
    attendanceGroupId: "",
    fromTime: "",
    toTime: "",
    fromType: 101,
    organizeIdsName: "",
    staffIds: [],
    staffIdName: "",
    organizeIds: []
  },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "staffName", label: "姓名", width: "110px" },
      { prop: "attendanceGroupName", label: "考勤组" },
      { prop: "organizeName", label: "部门" },
      { prop: "signNumber", label: "出勤天数", width: "110px" },
      { prop: "lateNumber", label: "迟到天数", width: "110px", slotName: "lateNumber" },
      { prop: "unSignInNumber", label: "上班缺卡天数", width: "110px", slotName: "unSignInNumber" },
      { prop: "unSignOutNumber", label: "下班缺卡天数", width: "110px", slotName: "unSignOutNumber" },
      { prop: "absenteeismNumber", label: "旷工天数", width: "110px", slotName: "absenteeismNumber" }
    ]
  }
});
const options = ref();
// 筛选条件
const opts = computed(() => {
  return {
    fromTime: {
      label: "",
      value: "fromTime",
      labelWidth: "90px",
      slotName: "fromTime"
    },
    fromType: {
      label: "",
      value: "fromType",
      labelWidth: "90px",
      slotName: "fromType"
    },
    attendanceGroupId: {
      label: "",
      value: "attendanceGroupId",
      slotName: "attendanceGroupId",
      labelWidth: "90px"
    },
    organizationId: {
      label: "",
      value: "organizationId",
      slotName: "organizationId",
      labelWidth: "90px"
    },
    staffId: {
      label: "",
      value: "staffId",
      slotName: "staffId",
      labelWidth: "90px"
    }
  };
});
// 查询
const conditionEnter = (data: any) => {
  console.log(data);
  getstatistic();
};
//导出报表
const exportStatementFn = async (val: string) => {
  exportLoading.value = true;
  exportNotify.value = exportStatement("提示", "warning", true, 2000, closeExport);
  if (addClickEvent.value) {
    document.getElementById("exportBtn")?.removeEventListener("click", addClickEvent.value);
  }
  exportTimer.value = setTimeout(async () => {
    if (val === "default") {
      await exportFn(val);
    } else if (val === "Month") {
      await exportFn(val);
    }
  }, 500);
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

const exportFn = async (val: string) => {
  let postData: any = {
    fromTime: moment(post.info.fromTime[0]).startOf("day").valueOf(),
    toTime: moment(post.info.fromTime[1]).endOf("day").valueOf()
  };
  if (post.info.fromType === 101) {
    postData.attendanceGroupId = post.info.attendanceGroupId;
  } else if (post.info.fromType === 102) {
    postData.organizeIds = post.info.organizeIds;
  } else {
    postData.staffIds = post.info.staffIds;
  }
  let data;
  console.log(postData);

  if (val === "default") {
    data = await statisticExport(postData);
  }
  if (val === "Month") {
    data = await statisticExportForMonth(postData);
  }
  if (data.code === 901060) {
    exportLoading.value = false;
    exportNotify.value.close();
    clearInterval(exportTimer.value);
    ElMessage.error("数据导出失败，请稍后重试或联系系统管理员");
  } else {
    if (data.code !== 20000) {
      exportLoading.value = false;
      clearInterval(exportTimer.value);
      ElMessage.error("数据导出失败，请稍后重试或联系系统管理员");
    }
    console.log(data.data.value);
    if (data.data.value) {
      let valueList = data.data.value.split("/");
      downloadRes(data.data.value, valueList[valueList.length - 1]);
      exportLoading.value = false;
      clearInterval(exportTimer.value);
    }
  }
};

const getattendanceGroupList = (size: number) => {
  let params = {
    page: 1,
    size: size
  };
  attendanceGroupList(params, { noLoading: size === 1 ? false : true }).then((res: any) => {
    if (res.code === 20000) {
      options.value = res.data.array;
      if (res.data.array.length > 0) {
        let nowtamp = new Date().setHours(0, 0, 0, 0);
        let pastTime = new Date().setDate(1);
        let arr: any = [pastTime, nowtamp];
        post.info.fromTime = arr;
        post.info.attendanceGroupId = res.data.array[0].attendanceGroupId;
        if (size === 1) {
          getstatistic();
          setTimeout(() => {
            getattendanceGroupList(10000);
          });
        }
      }
    }
  });
};
const getstatistic = () => {
  let params = {
    page: post.table.currentPage,
    size: post.table.pageSize,
    staffIds: "",
    organizeIds: "",
    attendanceGroupId: "",
    fromTime: new Date(post.info.fromTime[0]).setHours(0, 0, 0, 0),
    toTime: new Date(post.info.fromTime[1]).setHours(0, 0, 0, 0)
  };
  if (post.info.fromType === 101) {
    params.attendanceGroupId = post.info.attendanceGroupId;
  } else if (post.info.fromType === 102) {
    params.organizeIds = post.info.organizeIds;
  } else {
    params.staffIds = post.info.staffIds;
  }
  statistic(params).then((res: any) => {
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
    console.log(res);
  });
};
const formTypeChange = () => {
  post.info.attendanceGroupId = null;
  post.info.organizeIdsName = "";
  post.info.staffIdName = "";
  post.info.staffIds = [];
  post.info.organizeIds = [];
};

const attendanceFailDialogRef = ref();
const paramsinfo = ref();
const dialigTitle = ref();
const failType = ref();
const changeType = (val: any, item: any) => {
  failType.value = val;
  if (val === 1) {
    dialigTitle.value = `${item.staffName} ${parseTime(post.info.fromTime[0], "{y}-{m}-{d}")} 至 ${parseTime(
      post.info.fromTime[1],
      "{y}-{m}-{d}"
    )} 迟到记录`;
    let params = {
      fromTime: new Date(post.info.fromTime[0]).setHours(0, 0, 0, 0),
      toTime: new Date(post.info.fromTime[1]).setHours(0, 0, 0, 0),
      staffId: item.staffId,
      signStatus: 103,
      late: 1,
      attendanceGroupId: item.attendanceGroupId
    };
    paramsinfo.value = JSON.stringify(params);
  } else if (val === 2) {
    dialigTitle.value = `${item.staffName} ${parseTime(post.info.fromTime[0], "{y}-{m}-{d}")} 至 ${parseTime(
      post.info.fromTime[1],
      "{y}-{m}-{d}"
    )} 上班缺卡记录`;
    let params = {
      fromTime: new Date(post.info.fromTime[0]).setHours(0, 0, 0, 0),
      toTime: new Date(post.info.fromTime[1]).setHours(0, 0, 0, 0),
      staffId: item.staffId,
      unSignIn: 1,
      attendanceGroupId: item.attendanceGroupId
    };
    paramsinfo.value = JSON.stringify(params);
  } else if (val === 3) {
    dialigTitle.value = `${item.staffName} ${parseTime(post.info.fromTime[0], "{y}-{m}-{d}")} 至 ${parseTime(
      post.info.fromTime[1],
      "{y}-{m}-{d}"
    )} 下班缺卡记录`;
    let params = {
      fromTime: new Date(post.info.fromTime[0]).setHours(0, 0, 0, 0),
      toTime: new Date(post.info.fromTime[1]).setHours(0, 0, 0, 0),
      staffId: item.staffId,
      unSignOut: 1,
      attendanceGroupId: item.attendanceGroupId
    };
    paramsinfo.value = JSON.stringify(params);
  } else if (val === 4) {
    dialigTitle.value = `${item.staffName} ${parseTime(post.info.fromTime[0], "{y}-{m}-{d}")} 至 ${parseTime(
      post.info.fromTime[1],
      "{y}-{m}-{d}"
    )} 旷工记录`;
    let params = {
      fromTime: new Date(post.info.fromTime[0]).setHours(0, 0, 0, 0),
      toTime: new Date(post.info.fromTime[1]).setHours(0, 0, 0, 0),
      staffId: item.staffId,
      absenteeism: 1,
      attendanceGroupId: item.attendanceGroupId
    };
    paramsinfo.value = JSON.stringify(params);
  }

  nextTick(() => {
    attendanceFailDialogRef.value?.openDialog();
  });
};
const organizationRef = ref();
const changeOrganizationDialog = () => {
  organizationRef.value?.openDialog();
};
const organize = (obj: any) => {
  post.info.organizeIdsName = obj.map((v: any) => v.name);
  post.info.organizeIds = obj.map((v: any) => v.id);
};
const personAddRef = ref();
const personList: any = ref([]);
const changePersonDialog = () => {
  personAddRef.value?.openDialog();
};
const staffInfo = (obj: any) => {
  post.info.staffIdName = obj.value.map((v: any) => v.name);
  post.info.staffIds = obj.value.map((v: any) => v.staffId);
};
onMounted(() => {
  getattendanceGroupList(1);
});
</script>

<style scoped lang="scss">
.statisticsMonth {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;

  :deep(.t_layout_page) {
    flex: 1;
  }

  .t-query-condition.el-form {
    display: flex;
    flex: none;
  }
}
</style>
