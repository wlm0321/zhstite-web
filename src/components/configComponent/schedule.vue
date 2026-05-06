<template>
  <div class="schedule flex-box">
    <!-- <img src="@/assets/logo/home_semicircle.png" class="home_semicircle" /> -->
    <homeHeader title="" :identifying="'trendsLeft'" slotName="btnAdd">
      <template #btnGroup>
        <div class="flex-box positionRt">
          <div class="flx-just-start Rt_left">
            <div class="title mr6 text-ellipsis">{{ moment(calendarRef).format("MM") }}月</div>
            <el-button style="padding: 5px 6px" size="small" :icon="ArrowLeft" @click="prevMonth" />
            <el-button style="padding: 5px 6px" class="ml8" size="small" :icon="ArrowRight" @click="nextMonth" />
            <!-- <el-button size="small" round class="ml8" @click="toToday">今天</el-button> -->
          </div>
        </div>
      </template>
      <template #btnAdd>
        <el-button size="small" type="primary" plain round class="paBtn" @click="addDate">新建</el-button>
      </template>
    </homeHeader>

    <div class="flex-box flex1 overhidden">
      <el-calendar class="calendar" :row="8" ref="calendar" v-model="calendarRef">
        <template #header></template>
        <template #date-cell="{ data }">
          <div class="pos-r w100Per flx-center flex-direction-c borR" @click="dataClick(data)">
            <div class="font14 color">{{ data.day.split("-")[2] }}</div>
            <div class="circle">
              <div class="flex-box circle_flex">
                <div v-for="(item, index) in calendarList" :key="index">
                  <div
                    v-if="
                      Number(item.type) === 102 &&
                      Number(data.day.split('-')[2]) >= item.startDay &&
                      Number(data.day.split('-')[2]) <= item.endDay &&
                      Number(data.day.split('-')[1]) === item.month
                    "
                    class="calendar-points bgc-g"
                  ></div>
                  <div
                    v-if="
                      Number(item.type) === 101 &&
                      Number(data.day.split('-')[2]) >= item.startDay &&
                      Number(data.day.split('-')[2]) <= item.endDay &&
                      Number(data.day.split('-')[1]) === item.month
                    "
                    class="calendar-points bgc-p"
                  ></div>
                </div>
              </div>
            </div>
          </div>
        </template>
      </el-calendar>
      <!-- <div class="flex-box flex1 flex-direction-c">
        <div class="detail-list flex-box">
          <div class="flex1" v-if="calendarInfo.length > 0">
            <div class="flex-box flex-ver-v mb10" v-for="(item, index) in calendarInfo" :key="index" @click="goInfo">
              <div class="con">
                <div class="left" :class="item.type === 102 ? 'bgc-g' : 'bgc-p'"></div>
                <div class="times text-ellipsis">{{ item.time }}</div>
                <div class="color-333 font14 text-sle">{{ item.content }}</div>
              </div>
            </div>
          </div>
          <el-empty
            v-else
            class="no-padding flex-box flex-ver"
            style="flex: 1"
            image="https://zh-test-bucket.oss-cn-hangzhou.aliyuncs.com/portal/1712717482989_noData.png"
            description="暂无日程"
            :image-size="160"
          />
        </div>
      </div> -->
    </div>
  </div>
  <!-- 新建、编辑日程 -->
  <dialogCom
    v-bind="DialogProps"
    title="新建日程"
    ref="Dialog"
    :width="'800px'"
    :top="'20vh'"
    @submit="submitForm"
    @cancel="resetForm"
    :customClass="'scheduleManageDialog'"
  >
    <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
      <template #startTime>
        <div class="flex-box">
          <el-date-picker
            v-model="formOpts.formData.startDate"
            type="date"
            placeholder="选择开始日期"
            format="YYYY-MM-DD"
            :disabled="checkAllDay"
            value-format="YYYY-MM-DD"
          />
          <el-time-select
            v-model="formOpts.formData.startMinute"
            class="ml10"
            start="00:00"
            end="23:55"
            :disabled="checkAllDay"
            step="00:05"
            placeholder="选择开始时间"
          />
          <div class="ml10 mr10">至</div>
          <el-date-picker
            v-model="formOpts.formData.endDate"
            type="date"
            placeholder="选择结束日期"
            format="YYYY-MM-DD"
            :disabled="checkAllDay"
            value-format="YYYY-MM-DD"
          />
          <el-time-select
            v-model="formOpts.formData.endMinute"
            class="ml10"
            start="00:00"
            end="23:55"
            :disabled="checkAllDay"
            step="00:05"
            placeholder="选择结束时间"
          />
          <el-checkbox style="min-width: 50px" class="ml10" v-model="checkAllDay" @change="checkAll">全天</el-checkbox>
        </div>
      </template>
      <template #content>
        <el-input
          v-model="formOpts.formData.content"
          :rows="4"
          maxlength="100"
          show-word-limit
          type="textarea"
          placeholder="请输入"
        />
      </template>
      <template #remind>
        <el-select v-model="formOpts.formData.remind" placeholder="请选择">
          <el-option label="5分钟提醒" :value="101" />
          <el-option label="半小时提醒" :value="102" />
          <el-option label="1小时提醒" :value="103" />
        </el-select>
      </template>
    </t-form>
  </dialogCom>
  <!-- 查看当天日程 -->
  <dialogCom v-bind="checkDateDialogProps" :title="checkDateTitle" ref="checkDateDialog" :width="'551px'">
    <div class="data_content">
      <div
        v-for="(item, index) in calendarInfo"
        :key="index + 'calendarInfo'"
        class="calendarInfo"
        :class="item.type === 101 ? 'conference' : 'schedule'"
        @click="goInfo"
      >
        <div class="title">
          <span class="content">{{ item.content }}</span>
          <span class="tag" v-if="item.type === 101">会议</span>
        </div>
        <div class="time">
          {{ item.time }}
        </div>
        <div class="delete" v-if="item.type === 102" @click.stop="deleteSchedule(item)">删除</div>
      </div>
    </div>
  </dialogCom>
  <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
    <div class="delText flx-center">是否删除？</div>
  </dialogCom>
</template>

<script setup lang="ts">
import moment from "moment";
import homeHeader from "@/views/companyPortal/home/components/header.vue";
import { ref } from "vue";
import { deepClone, parseTime } from "@/utils";
import dialogCom from "@/components/dialog/index.vue";
import { ArrowRight, ArrowLeft } from "@element-plus/icons-vue";
import { scheduleRecordList, scheduleRecordAdd, scheduleRecordDelete } from "@/api/LayoutClassic/workbench/scheduleManage/index";
// import { ElMessageBox } from "element-plus";
import { useRouter } from "vue-router";
const router = useRouter();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const pickerTime = ref(new Date());
const calendarRef = ref(new Date());
interface listAgency {
  startTime: string | number;
  endTime: string | number;
  type: number;
  content: string;
  time: string;
  startDay: number;
  endDay: number;
  month: number;
}
const calendarList = ref<listAgency[]>([]);
const calendarInfo = ref<listAgency[]>([]);
// const evenMore = () => {
//   router.push("workbench/scheduleManage");
// };
const saveDay: any = ref();
const dataClick = (data: any) => {
  if (data.type && data.type !== "current-month") {
    searchData(data.day);
    return;
  }
  saveDay.value = data.day;
  checkDateTitle.value = moment(moment(data.day).valueOf()).format("M月DD日");
  params.startTime = moment(data.day).startOf("day").valueOf();
  params.endTime = moment(data.day).endOf("day").valueOf();
  getScheduleRecordList(1);
};
const params: any = reactive({
  startTime: "",
  endTime: ""
});

const nowTime = ref();
nowTime.value = parseTime(new Date().getTime(), "{y}年{m}月");
const useTime = ref();
useTime.value = parseTime(new Date().getTime(), "{y}-{m}");
// const toToday = () => {
//   let now = new Date().getTime();
//   let m = Number(parseTime(now, "{m}"));
//   let y = Number(parseTime(now, "{y}"));
//   let d = Number(parseTime(now, "{d}"));
//   searchData(now);
//   useTime.value = `${y}-${m}`;
//   nowTime.value = `${y}年${m}月`;
//   dataClick({ day: `${y}-${m}-${d}` });
// };
// 下月
const nextMonth = () => {
  let now = new Date(useTime.value).getTime();
  let m = Number(parseTime(now, "{m}"));
  let y = Number(parseTime(now, "{y}"));
  m = m + 1;
  if (m > 12) {
    m = 1;
    y = y + 1;
  }
  searchData(`${y}-${m}`);
  useTime.value = `${y}-${m}`;
  nowTime.value = `${y}年${m}月`;
};
// 上月
const prevMonth = () => {
  let now = new Date(useTime.value).getTime();
  let m = Number(parseTime(now, "{m}"));
  let y = Number(parseTime(now, "{y}"));
  m = m - 1;
  if (m < 1) {
    m = 12;
    y = y - 1;
  }
  searchData(`${y}-${m}`);
  useTime.value = `${y}-${m}`;
  nowTime.value = `${y}年${m}月`;
};

// 日期选择
const searchData = (val: any) => {
  let year = new Date(val).getFullYear();
  let month: any = new Date(val).getMonth() + 1;
  let day: any = new Date(val).getDate();
  let lastDate = new Date(year, month, 0).getDate();
  month = month > 9 ? month : "0" + month;
  day = day < 10 ? "0" + day : day;
  let sTime = `${year}-${month}-01 00:00:00`;
  let eTime = `${year}-${month}-${lastDate} 23:59:59`;

  params.startTime = moment(sTime).valueOf();
  params.endTime = moment(eTime).valueOf();
  calendarRef.value = new Date(`${year}-${month}-${day}`); //切换日历
  pickerTime.value = new Date(`${year}-${month}`);
  calendarInfo.value = [];
  getScheduleRecordList(0);
};
const getScheduleRecordList = (val: number) => {
  let infos = {
    startTime: params.startTime,
    endTime: params.endTime
  };
  scheduleRecordList(infos).then((res: any) => {
    if (val === 0) {
      res.data.array.map((v: any) => {
        v.startDay = Number(parseTime(v.startTime, "{d}"));
        v.endDay = Number(parseTime(v.endTime, "{d}"));
        v.month = Number(parseTime(v.startTime, "{m}"));
      });
      calendarList.value = res.data.array;
    } else {
      res.data.array.map((v: any) => {
        if (v.startTime >= params.startTime && v.endTime <= params.endTime) {
          //当天
          v.time = `${parseTime(v.startTime, "{m}-{d} {h}:{i}")}~${parseTime(v.endTime, "{m}-{d} {h}:{i}")}`;
        } else if (v.startTime >= params.startTime && params.endTime <= v.endTime) {
          // 开始当天，结束后几天
          // let h = Number(parseTime(v.startTime, "{h}"));
          v.time = `${parseTime(v.startTime, "{m}-{d} {h}:{i}")}~${parseTime(v.endTime, "{m}-{d} {h}:{i}")}`;
        } else if (v.startTime <= params.startTime && v.endTime <= params.endTime) {
          // 开始前几，结束当天
          // let h = Number(parseTime(v.startTime, "{h}"));
          v.time = `${parseTime(v.startTime, "{m}-{d} {h}:{i}")}~${parseTime(v.endTime, "{m}-{d} {h}:{i}")}`;
        } else {
          // 全天
          v.time = "全天";
        }
      });
      calendarInfo.value = res.data.array;
      nextTick(() => {
        if (res.data.array.length > 0) {
          checkDateDialog.value?.openDialog();
        }
      });
    }
  });
};

const timerange = ref<[any, any]>();
const submitForm = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.startTime = new Date(`${params.startDate} ${params.startMinute}`).getTime();
    params.endTime = new Date(`${params.endDate} ${params.endMinute}`).getTime();
    scheduleRecordAdd(params).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({
          message: "新增成功"
        });
        Dialog.value!.dialogVisible = false;
        formOpts.formData.content = "";
        formOpts.formData.remind = "";
        timerange.value = ["", ""];
        checkAllDay.value = false;
        searchData(moment(calendarRef.value).valueOf());
        // let date = {
        //   day: parseTime(new Date().getTime(), "{y}-{m}-{d}")
        // };
        // dataClick(date);
      }
    });
  });
};
const resetForm = () => {
  formOpts.formData = {};
  // 清空校验
  console.log(TFormDemo.value);
  TFormDemo.value.clearValidate();
  Dialog.value!.dialogVisible = false;
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    remind: "",
    content: "",
    startDate: "",
    startMinute: "",
    startTime: "",
    endTime: "",
    endMinute: "",
    endDate: ""
  },
  fieldList: [
    {
      label: "日期",
      value: "startTime",
      slotName: "startTime"
    },
    { label: "内容描述", value: "content", slotName: "content" },
    { label: "设置提醒", value: "remind", slotName: "remind" }
  ],
  rules: {
    content: [{ required: true, message: "请输入内容", trigger: "blur" }],
    endMinute: [{ required: true, message: "请选择时间", trigger: "change,blur" }]
  }
});
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { footer: true };
const TFormDemo: any = ref<HTMLElement | null>(null);
const addDate = () => {
  let startDate = parseTime(new Date().getTime(), "{y}-{m}-{d}");
  let startMinute = parseTime(new Date().getTime(), "{h}:{i}");
  let endMinute = parseTime(new Date().getTime() + 60 * 60 * 1000, "{h}:{i}");
  formOpts.formData.startDate = startDate;
  formOpts.formData.endDate = startDate;
  formOpts.formData.startMinute = startMinute;
  formOpts.formData.endMinute = endMinute;
  Dialog.value?.openDialog();
};

const checkAllDay = ref(false);
const checkAll = (val: any) => {
  if (val) {
    let date = parseTime(new Date().getTime(), "{y}-{m}-{d}");
    formOpts.formData.startDate = date;
    formOpts.formData.endDate = date;
    formOpts.formData.startMinute = "00:00";
    formOpts.formData.endMinute = "23:59";
  }
};
//查看当天日程
const checkDateDialogProps = { footer: false };
const checkDateTitle = ref("");
const checkDateDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const delDialog = ref();
const scheduleRecordId = ref();
const delDialogProps = { footer: true };
const deleteSchedule = (item: any) => {
  if (item.scheduleRecordId) {
    scheduleRecordId.value = item.scheduleRecordId;
    delDialog.value?.openDialog();
  }
  // ElMessageBox.confirm("确认删除吗？", "", {
  //   confirmButtonText: "确定",
  //   cancelButtonText: "取消",
  //   type: "warning"
  // })
};
const deleteSubmit = async () => {
  let res = await scheduleRecordDelete({ scheduleRecordId: scheduleRecordId.value });
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    scheduleRecordId.value = null;
    delDialog.value.dialogVisible = false;
    searchData(saveDay.value);
    dataClick({ day: saveDay.value });
  }
};

const goInfo = () => {
  router.push({
    path: "/workbench/scheduleManage",
    query: {}
  });
};
onMounted(() => {
  // let now: any = parseTime(new Date().getTime(), "{y}-{m}-{d}");
  // let date = {
  //   day: now
  // };
  searchData(new Date().getTime());
  // pickerTime.value = now;
  // dataClick(date);
});
</script>

<style>
.calendar .el-calendar__body {
  padding: 0;
}
.calendar .el-calendar__body td .el-calendar-day {
  height: max-content !important;
}
</style>
<style scoped lang="scss">
.schedule {
  width: 100%;
  height: 100%;
  border-radius: 6px;
  background: #fff;
  padding: 10px;
  flex-direction: column;
  position: relative;
  overflow: hidden;
  .home_semicircle {
    position: absolute;
    width: 17px;
    height: 17px;
    left: 10px;
    top: 10px;
  }
  // :deep(.home_main_headline) {
  //   padding-left: 4px;
  //   margin-top: 2px;
  // }
  // :deep(.home_main_headline)::before {
  //   content: "日程";
  //   color: #004a9a;
  // }
  :deep(.home_main_header) {
    overflow: hidden;
    padding-left: 0;
    padding-right: 0px;
    margin-bottom: 7px;
  }
  .bgc-g {
    background: #8fdc88;
  }
  .bgc-o {
    background: #ffca6a;
  }
  .bgc-p {
    background: #babaff;
  }
  .title {
    font-size: 16px;
    font-family: PingFangSC-Semibold, PingFang SC;
    font-weight: 600;
    color: #333333;
  }
  .calendar {
    width: 100%;
    // max-width: 376px;
    // max-height: 316px;
    // min-width: 283px;
    min-width: 100%;
    border: 1px solid #e9e9e9;
    border-radius: 10px;
    overflow: auto;
    padding: 0 5px 0px;
    .borR {
      border-radius: 4px;
    }
    :deep(.prev) {
      .color {
        color: #ccc;
      }
    }
    :deep(.current) {
      .color {
        color: #666666;
      }
    }
    :deep(.el-calendar__header) {
      display: none;
    }
    :deep(.el-calendar-table thead th) {
      padding: 4px 0;
    }
    :deep(.el-calendar__body) {
      height: 100%;
      display: flex;
      td {
        // height: 36px;
        width: 376px;
        border: none;
        .el-calendar-day {
          padding: 2px 0 0 0;
          margin: 1px 0;
          // height: 36px;
          // width: 37px;
          text-align: center;
          display: flex;
          flex-direction: column;
          align-items: center;
          &:hover {
            border-radius: 6px;
            background-color: var(--el-calendar-selected-bg-color);
          }
        }
      }
      .color {
        width: 50%;
        height: 50%;
        padding: 1px 2px;
        display: flex;
        justify-content: center;
        align-items: center;
      }
      td.is-selected {
        background: transparent;
        .el-calendar-day {
          border-radius: 6px;
          color: #fff;
          .color {
            background-color: $primary-color;
            color: #fff;
            border-radius: 50%;
          }
        }
      }
      .circle {
        width: 100%;
        height: 10px;
        align-items: center;
        display: flex;
        justify-content: space-around;
        .circle_flex {
          overflow: hidden;
          justify-content: space-around;
        }
      }
    }
    .calendar-points {
      width: 4px;
      height: 4px;
      border-radius: 50%;
      margin-right: 2px;
      margin-bottom: 2px;
    }
  }
  .positionRt {
    flex: 1;
    display: flex;
    justify-content: space-between;
    align-items: center;
    overflow: hidden;
    .Rt_left {
      overflow: auto;
    }
  }
  .paBtn {
    cursor: pointer;
    z-index: 1;
    border: 1px solid $primary-color;
  }
  .detail-list {
    flex: 1;
    overflow: hidden;
    overflow-y: auto;
    // background: red;
    .points {
      min-width: 10px;
      height: 10px;
      border-radius: 50%;
    }
    .con {
      cursor: pointer;
      width: 100%;
      height: 60px;
      background: #f8f8f8;
      border-radius: 6px;
      padding: 8px;
      position: relative;
      padding-left: 15px;
      .left {
        width: 6px;
        height: 60px;
        position: absolute;
        left: 0px;
        top: 0;
        border-radius: 6px 0px 0px 6px;
      }
      &:hover {
        background: #edf3f9;
      }
      .times {
        font-size: 14px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: $primary-color;
        margin-bottom: 2px;
      }
    }
  }
}
.text-sle {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-size: 14px;
  color: #333;
}
.tForm {
  background: #fff;
  padding: 10px;
  border-radius: 6px;
}
.data_content {
  width: 100%;
  max-height: 245px;
  background: #ffffff;
  border-radius: 6px;
  padding: 15px 14px 12px 14px;
  overflow: scroll;
  .conference {
    &::before {
      background: #babaff;
    }
  }
  .schedule {
    &::before {
      background: #8fdc88;
    }
  }
  .calendarInfo {
    height: 50px;
    background: #edf3f9;
    border-radius: 4px;
    margin-bottom: 6px;
    padding: 4px 20px 8px 20px;
    position: relative;
    cursor: pointer;
    &::before {
      content: "";
      position: absolute;
      left: 0px;
      top: 0px;
      width: 6px;
      height: 50px;
      border-radius: 4px 0px 0px 4px;
    }
    .title {
      width: 100%;
      height: 20px;
    }
    .content {
      height: 12px;
      font-size: 14px;
      color: #004a9a;
      line-height: 12px;
      max-width: 365px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      display: inline-block;
    }
    .tag {
      padding: 4px 6px;
      margin-left: 6px;
      width: 36px;
      height: 20px;
      background: #e2e2ff;
      border-radius: 4px;
      font-size: 12px;
      color: #5b5bf0;
      line-height: 12px;
      display: inline-block;
    }
    .time {
      margin-top: 6px;
      font-weight: 400;
      font-size: 14px;
      color: #999999;
      height: 12px;
      line-height: 12px;
    }
    .delete {
      position: absolute;
      right: 20px;
      top: 50%;
      margin-top: -6px;
      font-weight: 400;
      font-size: 12px;
      color: #999999;
      height: 12px;
      width: 24px;
      cursor: pointer;
      line-height: 12px;
    }
  }
}
</style>
