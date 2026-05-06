<template>
  <div>
    <dialogCom
      v-bind="DialogProps"
      ref="attendanceTimeDialog"
      :width="'600px'"
      @submit="submitForm"
      :customClass="'attendanceTimeDialog'"
    >
      <div class="attendanceTimeBox">
        <div class="flex-box flex-between">
          <div>
            <span class="font font16 color-333 mr10">设置班次:</span>
            <span v-if="topClass.attendanceShiftName"
              >{{ topClass.attendanceShiftName }} <span @click="changeClasses" class="changeAll pointer">更改班次</span></span
            >
            <span v-else>请先去添加班次 <span @click="changeClasses" class="changeAll pointer">去添加</span></span>
          </div>
          <!-- <div class="changeAll font" @click="changeAllClasses">更改全部班次</div> -->
        </div>
        <t-layout-page>
          <t-layout-page-item>
            <t-table
              ref="selectionTable"
              @selection-change="handleSelectionChange"
              :table="table"
              :columns="table.columns"
              row-key="week"
              :isShowPagination="false"
            >
            </t-table>
          </t-layout-page-item>
        </t-layout-page>
        <el-checkbox class="ml20" v-model="table.autoSetRest" label="Option 1">法定节假日自动排休</el-checkbox>
      </div>
    </dialogCom>
    <!-- 更改班次 -->
    <dialogCom v-bind="classrsDialogProps" ref="classesDialog" :width="'700px'" :top="'150px'" :customClass="'classesDialog'">
      <div class="attendanceTimeBox">
        <t-layout-page>
          <t-layout-page-item>
            <t-table :table="classesTable" :columns="classesTable.columns" :isShowPagination="false">
              <template #checkInTimes="{ scope }">
                <div v-for="(item, index) in JSON.parse(scope.row.checkInTimes)" :key="index">
                  {{ item.signInTime }} - {{ item.signOutTime }}
                </div>
              </template>
            </t-table>
          </t-layout-page-item>
        </t-layout-page>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { attendanceShiftList } from "@/api/workbench/peopleAttendance";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import dialogCom from "@/components/dialog/index.vue";
const DialogProps = { title: "工作日设置", footer: true };
const selectionTable = ref();

interface personFrom {
  autoSetRest: boolean;
  attendanceTimes: string;
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  attendanceTimes: "",
  autoSetRest: false
});
watch(
  () => props.autoSetRest,
  newValue => {
    table.autoSetRest = newValue;
  }
);
watch(
  () => props.attendanceTimes,
  newValue => {
    let newsTime = JSON.parse(newValue);
    console.log(newsTime, "newsTimenewsTime");
    if (newsTime[0].attendanceShift) {
      let checkInTimes = JSON.parse(newsTime[0].attendanceShift.checkInTimes);
      topClass.attendanceShiftId = newsTime[0].attendanceShiftId;
      topClass.attendanceShiftName = `${newsTime[0].attendanceShift.name} `;
      checkInTimes.map((v: any) => {
        topClass.attendanceShiftName = topClass.attendanceShiftName + `${v.signInTime}~${v.signOutTime} `;
      });
      //
    }
    table.data.map((v: any) => {
      v.attendanceShiftName = topClass.attendanceShiftName;
      v.attendanceShiftId = topClass.attendanceShiftId;
      JSON.parse(props.attendanceTimes).map((vv: any) => {
        if (v.week === vv.week) {
          selectionTable.value.toggleRowSelection(v, true);
        }
      });
    });
  }
);

let topClass = reactive({
  attendanceShiftId: "",
  attendanceShiftName: ""
});
// const changeAllClasses = () => {
//   table.data.map((v: any) => {
//     v.attendanceShiftId = topClass.attendanceShiftId;
//     v.attendanceShiftName = topClass.attendanceShiftName;
//   });
// };
//

const changeClasses = () => {
  classesDialog.value?.openDialog();
};
let table = reactive({
  autoSetRest: false,
  firstColumn: { type: "selection", fixed: true },
  data: [
    {
      weekName: "周一",
      week: 1,
      attendanceShiftId: "",
      attendanceShiftName: ""
    },
    {
      weekName: "周二",
      week: 2,
      attendanceShiftName: "",
      attendanceShiftId: ""
    },
    {
      weekName: "周三",
      week: 3,
      attendanceShiftName: "",
      attendanceShiftId: ""
    },
    {
      weekName: "周四",
      week: 4,
      attendanceShiftName: "",
      attendanceShiftId: ""
    },
    {
      weekName: "周五",
      week: 5,
      attendanceShiftName: "",
      attendanceShiftId: ""
    },
    {
      weekName: "周六",
      week: 6,
      attendanceShiftName: "",
      attendanceShiftId: ""
    },
    {
      weekName: "周日",
      week: 7,
      attendanceShiftName: "",
      attendanceShiftId: ""
    }
  ],
  // 表头数据
  columns: [
    { prop: "weekName", label: "工作日", width: "150px" },
    { prop: "attendanceShiftName", label: "时间" }
  ]
});
const selectList = ref();
const handleSelectionChange = (val: any) => {
  selectList.value = val;
};

const attendanceTimeDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const openDialog = () => {
  attendanceTimeDialog.value?.openDialog();
};
const classesDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const classrsDialogProps = { title: "更改班次", footer: false };
const chooseClasses = (row: any) => {
  classesDialog.value!.dialogVisible = false;
  // if (changeTop.value === "all") {
  topClass.attendanceShiftId = row.attendanceShiftId;
  let times = JSON.parse(row.checkInTimes);
  let shitName = `${row.name}：`;
  times.map((v: any) => {
    shitName = shitName + `${v.signInTime}~${v.signOutTime}  `;
  });
  console.log(shitName, "shitName");
  topClass.attendanceShiftName = shitName;
  table.data.map((v: any) => {
    v.attendanceShiftId = topClass.attendanceShiftId;
    v.attendanceShiftName = topClass.attendanceShiftName;
  });
  // } else {
  //   table.data[timeIndex.value].attendanceShiftId = row.attendanceShiftId;
  //   let times = JSON.parse(row.checkInTimes);
  //   table.data[timeIndex.value].attendanceShiftName = `班次 ${row.name}：${times[0].signInTime}~${times[0].signOutTime}`;
  // }
};
const classesTable = reactive({
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "班次名称", width: "200px" },
    { prop: "checkInTimes", label: "考勤时间", slotName: "checkInTimes" }
  ],
  operator: [
    {
      text: "选择",
      fun: chooseClasses
    }
  ],
  operatorConfig: {
    label: "操作",
    width: 100
  }
});

const emits = defineEmits(["timeinfo"]);
const submitForm = () => {
  let trues = false;
  selectList.value.map((v: any) => {
    if (v.attendanceShiftId === "") {
      trues = true;
    }
  });
  if (trues) {
    $ElMessage.error({ message: "请先选择班次时间" });
    return;
  }
  emits("timeinfo", [selectList.value, table.autoSetRest]);
  attendanceTimeDialog.value!.dialogVisible = false;
};

const getattendanceShiftList = () => {
  let params = {
    page: 1,
    size: 9999
  };
  attendanceShiftList(params).then((res: any) => {
    classesTable.data = res.data.array;
  });
};
getattendanceShiftList();

defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.attendanceTimeBox {
  // height: 500px;
  overflow: hidden;
  width: 100%;
  background: #fff;
  border-radius: 6px;
  border: 1px solid #e5e5e5;
  padding: 10px;
  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }
  .changeAll {
    color: #2e65df;
    cursor: pointer;
  }
}
:deep(.attendanceTimeDialog .el-dialog__body) {
  background: #f9f9f9;
  padding: 10px;
}
:deep(.classesDialog .el-dialog__body) {
  background: #f9f9f9;
  padding: 10px;
}
</style>
