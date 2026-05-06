<template>
  <div class="statisticsDay">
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
        <el-button round type="primary" @click="exportStatementFn" :loading="exportLoading">导出报表</el-button>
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
          <template #time="{ scope }">
            {{ parseTime(scope.row.time, "{y}-{m}-{d}") }} 星期{{ parseTime(scope.row.time, "{a}") }}
          </template>
          <template #checkInTimes="{ scope }">
            <div v-for="(cheI, cheJ) in scope.row.checkInTimeList" :key="cheJ + 'checkInTimeList'">
              {{ cheI.signInTime }} - {{ cheI.signOutTime }}
            </div>
          </template>
          <template #attendanceRecordsOne="{ scope }">
            <div
              v-if="(scope.row.attendanceRecords?.length && scope.row?.attendanceRecords[0]) ?? false"
              :class="{ ifLackCard: scope.row?.attendanceRecords[0]?.signStatus === 105 }"
              @click="lackCardDetail(scope.row)"
            >
              {{
                scope.row?.attendanceRecords[0]?.signStatus === 105
                  ? "缺卡"
                  : parseTime(scope.row?.attendanceRecords[0].realSignTime, "{h}:{i}")
              }}
            </div>
          </template>
          <template #attendanceRecordsTwo="{ scope }">
            <div
              v-if="(scope.row.attendanceRecords?.length && scope.row?.attendanceRecords[1]) ?? false"
              :class="{ ifLackCard: scope.row?.attendanceRecords[1]?.signStatus === 105 }"
              @click="lackCardDetail(scope.row)"
            >
              {{
                scope.row.attendanceRecords[1]?.signStatus === 105
                  ? "缺卡"
                  : parseTime(scope.row.attendanceRecords[1].realSignTime, "{h}:{i}")
              }}
            </div>
          </template>
          <template #attendanceRecordsThree="{ scope }">
            <div
              v-if="(scope.row.attendanceRecords?.length && scope.row?.attendanceRecords[2]) ?? false"
              :class="{ ifLackCard: scope.row?.attendanceRecords[2]?.signStatus === 105 }"
              @click="lackCardDetail(scope.row)"
            >
              {{
                scope.row?.attendanceRecords[1]?.signStatus === 105
                  ? "缺卡"
                  : parseTime(scope.row.attendanceRecords[2].realSignTime, "{h}:{i}")
              }}
            </div>
          </template>
          <template #attendanceRecordsFour="{ scope }">
            <div
              v-if="(scope.row.attendanceRecords?.length && scope.row?.attendanceRecords[3]) ?? false"
              :class="{ ifLackCard: scope.row?.attendanceRecords[3]?.signStatus === 105 }"
              @click="lackCardDetail(scope.row)"
            >
              {{
                scope.row.attendanceRecords[1]?.signStatus === 105
                  ? "缺卡"
                  : parseTime(scope.row.attendanceRecords[3].realSignTime, "{h}:{i}")
              }}
            </div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <!-- 考勤缺卡详情弹框 -->
    <lackCardDetailDialog ref="lackCardDetailDialogRef" :title="dialigTitle" v-model:lackCardRowInfo="lackCardRowInfo">
    </lackCardDetailDialog>
    <!-- 组织弹框 -->
    <organizationDialog
      @organize="organize"
      :defaultChecked="post.info.organizeIds"
      ref="organizationRef"
      :code="826244"
    ></organizationDialog>
    <!-- 员工弹窗 -->
    <personAddDialog
      :scope="'scope'"
      @staffinfo="staffInfo"
      :code="826244"
      :personList="personList"
      ref="personAddRef"
    ></personAddDialog>
  </div>
</template>
<script setup lang="ts">
import { dailyAttendanceDayList, attendanceGroupList, dayListExport } from "@/api/workbench/peopleAttendance";
import { reactive } from "vue";
import { parseTime, exportStatement } from "@/utils";
import lackCardDetailDialog from "@/views/workbench/peopleAttendance/components/lackCardDetail.vue";
import organizationDialog from "@/views/workbench/chairmanDynamic/components/organizationDialog.vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import { ElMessage } from "element-plus";
const lackCardDetailDialogRef = ref();
const lackCardRowInfo = ref(); //缺卡 当前数据
let exportLoading = ref(false);
let addClickEvent = ref(); // 取消导出 fn
let exportTimer = ref(); //定时开关

const exportNotify = ref(); // Notification 通知
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getstatistic();
};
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
      { prop: "time", label: "日期", slotName: "time", width: "150px" },
      { prop: "checkInTimes", label: "班次", slotName: "checkInTimes" },
      { prop: "attendanceRecords", label: "上班打卡1", slotName: "attendanceRecordsOne", noShowTip: false, width: "100px" },
      { prop: "attendanceRecords", label: "下班打卡1", slotName: "attendanceRecordsTwo", noShowTip: false, width: "100px" },
      { prop: "attendanceRecords", label: "上班打卡2", slotName: "attendanceRecordsThree", noShowTip: false, width: "100px" },
      { prop: "attendanceRecords", label: "下班打卡2", slotName: "attendanceRecordsFour", noShowTip: false, width: "100px" }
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
const conditionEnter = () => {
  getstatistic();
};
//导出报表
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
  let postData: any = {
    fromTime: new Date(post.info.fromTime[0]).setHours(0, 0, 0, 0),
    toTime: new Date(post.info.fromTime[1]).setHours(0, 0, 0, 0)
  };
  if (post.info.fromType === 101) {
    postData.attendanceGroupId = post.info.attendanceGroupId;
  } else if (post.info.fromType === 102) {
    postData.organizeIds = post.info.organizeIds;
  } else {
    postData.staffIds = post.info.staffIds;
  }
  let data = await dayListExport(postData);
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
// 缺卡记录查看
const lackCardDetail = (row: any) => {
  if (row.signStatus === 105) {
    //缺卡 查看
    dialigTitle.value = parseTime(row.time, "{y}-{m}-{d}") + "星期" + parseTime(row.time, "{a}");
    lackCardRowInfo.value = row;
    lackCardDetailDialogRef.value?.openDialog();
  }
  dialigTitle.value = parseTime(row.time, "{y}-{m}-{d}") + "星期" + parseTime(row.time, "{a}");
  lackCardRowInfo.value = row;
  lackCardDetailDialogRef.value?.openDialog();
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
  dailyAttendanceDayList(params).then((res: any) => {
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
  });
};
const formTypeChange = () => {
  post.info.attendanceGroupId = null;
  post.info.organizeIdsName = "";
  post.info.staffIdName = "";
  post.info.staffIds = [];
  post.info.organizeIds = [];
};

const dialigTitle = ref();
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
.statisticsDay {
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
  .ifLackCard {
    color: #f79a86;
    cursor: pointer;
  }
}
</style>
