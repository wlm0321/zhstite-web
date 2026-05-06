<template>
  <div>
    <dialogCom
      v-bind="DialogProps"
      ref="attendanceFailDialog"
      :width="'600px'"
      :top="'30px'"
      :customClass="'attendanceFailDialog'"
    >
      <div class="noCheckBox flex-box">
        <div class="personAddTable">
          <t-layout-page>
            <t-layout-page-item>
              <t-table
                ref="selectionTable"
                :table="table"
                @size-change="handlesSizeChange"
                @page-change="handlesCurrentChange"
                :columns="table.columns"
                row-key="week"
              >
                <template #time="{ scope }">
                  {{ parseTime(scope.row.time, "{y}-{m}-{d}") }}
                </template>
                <template #shSignTime="{ scope }">
                  {{ parseTime(scope.row.shSignTime, "{y}-{m}-{d} {h}:{i}") }}
                </template>
                <template #realSignTime="{ scope }">
                  {{ parseTime(scope.row.realSignTime, "{y}-{m}-{d} {h}:{i}") }}
                </template>
                <template #checkInTimeList="{ scope }">
                  <div v-for="(cheI, cheJ) in scope.row?.checkInTimeList" :key="cheJ + 'checkInTimeList'">
                    {{ cheI.signInTime }} - {{ cheI.signOutTime }}
                  </div>
                </template>
              </t-table>
            </t-layout-page-item>
          </t-layout-page>
        </div>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
// const { proxy } = getCurrentInstance() as any;
// const $ElMessage = proxy.$ElMessage;
import { parseTime } from "@/utils";
import { attendanceRecordList } from "@/api/workbench/peopleAttendance";
import { dailyAttendanceList } from "@/api/workbench/peopleAttendance";
import dialogCom from "@/components/dialog/index.vue";

interface personFrom {
  title: string;
  failType: null | number;
  paramsinfo: string;
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  title: "",
  failType: null,
  paramsinfo: ""
});

const DialogProps = { title: "", footer: false };

const attendanceFailDialog = ref();
const openDialog = () => {
  attendanceFailDialog.value?.openDialog();
};

watch(
  () => props.title,
  newValue => {
    DialogProps.title = newValue;
    if (props.failType === 1) {
      let arr: any = [
        { prop: "time", label: "考勤日期", slotName: "time" },
        { prop: "shSignTime", label: "考勤时间", slotName: "shSignTime" },
        { prop: "realSignTime", label: "打卡时间", slotName: "realSignTime" },
        { prop: "SignStatusIntro", label: "考勤结果", width: 100 }
      ];
      table.columns = arr;
    } else {
      let arr: any = [
        { prop: "time", label: "考勤日期", slotName: "time" },
        { prop: "SignStatusIntro", label: "考勤结果" },
        { prop: "checkInTimeList", label: "考勤班次", slotName: "checkInTimeList" }
      ];
      table.columns = arr;
    }
  }
);
watch(
  () => props.paramsinfo,
  newValue => {
    let params = JSON.parse(newValue);
    if (params.late) {
      getattendanceRecordList(params);
    } else {
      getdailyAttendanceList(params);
    }
  }
);

let table = reactive({
  autoSetRest: false,
  currentPage: 1,
  pageSize: 50,
  total: 0,
  data: [],
  // 表头数据
  columns: []
});

const handlesSizeChange = (val: number) => {
  table.pageSize = val;
  let params = JSON.parse(props.paramsinfo);
  if (params.late) {
    getattendanceRecordList(params);
  } else {
    getdailyAttendanceList(params);
  }
};
const handlesCurrentChange = (val: number) => {
  table.currentPage = val;
  let params = JSON.parse(props.paramsinfo);
  if (params.late) {
    getattendanceRecordList(params);
  } else {
    getdailyAttendanceList(params);
  }
};

// 迟到记录
const getattendanceRecordList = (obj: any) => {
  let params = {
    fromTime: obj.fromTime,
    toTime: obj.toTime,
    staffId: obj.staffId,
    signStatus: obj.signStatus,
    attendanceGroupId: obj.attendanceGroupId,
    page: table.currentPage,
    size: table.pageSize
  };
  attendanceRecordList(params).then((res: any) => {
    if (res.code === 20000) {
      table.data = res.data.array;
      table.total = res.data.totalSize;
    }
  });
};
// 缺卡
const getdailyAttendanceList = (obj: any) => {
  let params = {
    fromTime: obj.fromTime,
    toTime: obj.toTime,
    page: table.currentPage,
    size: table.pageSize,
    staffId: obj.staffId,
    attendanceGroupId: obj.attendanceGroupId,
    unSignIn: obj.unSignIn ? obj.unSignIn : "", //上班是否缺卡
    unSignOut: obj.unSignOut ? obj.unSignOut : "", //下班是否缺卡
    absenteeism: obj.absenteeism ? obj.absenteeism : "" //旷工
  };
  dailyAttendanceList(params).then((res: any) => {
    if (res.code === 20000) {
      res.data.array.map((v: any) => {
        if (v.unSignOut === 1 && params.unSignOut === 1) {
          v.SignStatusIntro = "下班缺卡";
        }
        if (v.unSignIn === 1 && params.unSignIn === 1) {
          v.SignStatusIntro = "上班缺卡";
        }
        if (v.absenteeism === 1 && params.absenteeism === 1) {
          v.SignStatusIntro = "旷工";
        }
      });
      table.data = res.data.array;
      table.total = res.data.totalSize;
    }
  });
};

defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.attendanceFailDialog) {
  .noCheckBox {
    height: 630px;
    overflow: hidden;
    width: 100%;
    border-radius: 6px;
    background: #fff;
  }
}

:deep(.personAddTable) {
  flex: 1;
  height: 100%;
  padding: 10px;
  border-radius: 6px;
  border: 1px solid #e5e5e5;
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
</style>
