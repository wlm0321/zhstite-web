<template>
  <div class="scheduleManage flex-box">
    <!-- <div class="schedule-left">
      <div class="title">日程选择</div>
      <div class="mt10">
        <el-checkbox-group v-model="checkedCities" @change="checkChange">
          <div v-for="city in cities" :key="city.id">
            <el-checkbox :label="city.id">{{ city.label }}</el-checkbox>
          </div>
        </el-checkbox-group>
      </div>
      <el-calendar class="calendar" ref="calendar" v-model="smCalendar">
        <template #header="{ date }">
          <span class="calendar-date">{{ date }}</span>
        </template>
        <template #date-cell="{ data }">
          <div class="pos-r" @click="dataClick(data)">
            <div>{{ data.day.split("-").slice(2).join("-") }}</div>
          </div>
        </template>
      </el-calendar>
    </div> -->
    <div class="schedule-right">
      <div class="content_box flex-box flex-direction-c">
        <div class="calendar-title flex-box flex-between">
          <div class="flex-box flex-ver-v">
            <div class="ml10 mr10">{{ nowTime }}</div>
            <el-button style="padding: 5px 6px" size="small" :icon="ArrowLeft" @click="prevMonth" />
            <el-button style="padding: 5px 6px" class="ml8" size="small" :icon="ArrowRight" @click="nextMonth" />
            <el-button size="small" round class="ml18" @click="toToday">今天</el-button>
          </div>
          <div>
            <el-button type="primary" class="mr20" round :icon="CirclePlus" @click="addDate(null)">新建日程</el-button>
          </div>
        </div>
        <!-- 日历 -->
        <FullCalendar style="flex: 1" :options="calendarOptions" ref="calendars" />
        <!-- 内容展示框 -->
        <dialogCom
          v-bind="contentDialogProps"
          title="查看日程"
          ref="contentDialog"
          :width="'400px'"
          :top="'15%'"
          @cancel="resetForm"
          :customClass="'scheduleManageDialog'"
        >
          <!--  v-if="contentShow" -->
          <div class="content-show">
            <div class="flex-box flex-between flex-ver-v"></div>
            <div class="flex-box flex-ver-v">
              <img src="@/assets/fullcalendar/shijian.png" class="tubiao" />
              <div class="font12 name ml15">
                {{ parseTime(contentInfo.info.startTime, "{y}-{m}-{d} {h}:{i}") }}-{{
                  parseTime(contentInfo.info.endTime, "{y}-{m}-{d} {h}:{i}")
                }}
              </div>
            </div>
            <div class="flex-box flex-ver-left mt15">
              <img src="@/assets/fullcalendar/neirong.png" class="tubiao" />
              <div class="toMeeting font12 name ml15" @click="showDetail(contentInfo.info.type)">
                {{ contentInfo.info.content }}
              </div>
            </div>
            <div class="flex-box flex-ver-v mess" v-if="contentInfo.info.type === 101 && contentInfo.info?.RemindTimeTypeIntro">
              <img src="@/assets/fullcalendar/lingsheng.png" class="tubiao" />
              <div class="font12 name ml10 mr10">
                开始<span class="num">{{ contentInfo.info.RemindTimeTypeIntro }}</span
                >前，提醒我
              </div>
            </div>
            <div class="flex-box flex-ver mess mt15" v-if="contentInfo.info.type === 102">
              <el-button type="primary" @click="delEvents(contentInfo.info)">删除</el-button>
            </div>
          </div>
        </dialogCom>
        <!-- 新建、编辑日程 -->
        <dialogCom
          v-bind="DialogProps"
          title="新建日程"
          ref="Dialog"
          :width="'800px'"
          :top="'15%'"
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
      </div>
    </div>

    <mettingInfo ref="mettingInfoRef" :id="contentInfo.info.dataId"></mettingInfo>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import mettingInfo from "@/views/workbench/scheduleManage/mettingInfo.vue";
import { deepClone, parseTime } from "@/utils";
import { CirclePlus } from "@element-plus/icons-vue";
import { ArrowRight, ArrowLeft } from "@element-plus/icons-vue";
import {
  scheduleRecordList,
  scheduleRecordAdd,
  scheduleRecordInfo,
  scheduleRecordDelete
} from "@/api/LayoutClassic/workbench/scheduleManage/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import FullCalendar from "@fullcalendar/vue3";
import dayGridPlugin from "@fullcalendar/daygrid";
import interactionPlugin from "@fullcalendar/interaction";
import timeGridPlugin from "@fullcalendar/timegrid";
// 右边大日历
const params = reactive({
  startTime: "",
  endTime: ""
});
const nowTime = ref();
nowTime.value = parseTime(new Date().getTime(), "{y}年{m}月");
const useTime = ref();
useTime.value = parseTime(new Date().getTime(), "{y}-{m}");
const toToday = () => {
  let now = new Date().getTime();
  let m = Number(parseTime(now, "{m}"));
  let y = Number(parseTime(now, "{y}"));
  gotoDate(now);
  searchData(now);
  useTime.value = `${y}-${m}`;
  nowTime.value = `${y}年${m}月`;
};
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
  let lastDate = new Date(year, month, 0).getDate();
  month = month > 9 ? month : "0" + month;
  let sTime = `${year}-${month}-01 00:00:00`;
  let eTime = `${year}-${month}-${lastDate} 23:59:59`;
  gotoDate(sTime);
  params.startTime = new Date(sTime).getTime().toString();
  params.endTime = new Date(eTime).getTime().toString();
  getScheduleRecordList();
};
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
        checkAllDay.value = false;
        getScheduleRecordList();
      }
    });
  });
};
const resetForm = () => {
  formOpts.formData = {};
  // 清空校验
  TFormDemo.value?.clearValidate();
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
const contentDialogProps = { footer: false };
const TFormDemo: any = ref<HTMLElement | null>(null);
const addDate = (date: any) => {
  let startDate = date ? parseTime(new Date(date).getTime(), "{y}-{m}-{d}") : parseTime(new Date().getTime(), "{y}-{m}-{d}");
  let startMinute = parseTime(new Date().getTime(), "{h}:{i}");
  let endMinute = parseTime(new Date().getTime() + 60 * 60 * 1000, "{h}:{i}");
  formOpts.formData.startDate = startDate;
  formOpts.formData.endDate = startDate;
  formOpts.formData.startMinute = startMinute;
  formOpts.formData.endMinute = endMinute;
  nextTick(() => {
    Dialog.value?.openDialog();
  });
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
// 日历详情弹框
const contentInfo = reactive({
  info: {
    ScheduleTypeIntro: "",
    content: "",
    endTime: "",
    remind: "",
    startTime: "",
    RemindTimeTypeIntro: "",
    type: 0,
    dataId: null
  }
});
// 日历
const calendars = ref();
const calendarOptions = reactive({
  plugins: [dayGridPlugin, interactionPlugin, timeGridPlugin],
  initialView: "dayGridMonth",
  locale: "zh-cn",
  headerToolbar: {
    left: "",
    center: "",
    right: ""
  },
  // events: [],
  events: calendars.value, //绑定展示事
  //事件事件+文本
  eventClick: (info: any) => {
    console.log(info);
    // let innerWidth = window.innerWidth;
    // contentShow.value = true;
    //0425 产品 小屏幕-> 改成弹框形式
    // contentFrom.top = info.jsEvent.pageY;
    // if (innerWidth - info.jsEvent.pageX < 300) {
    //   contentFrom.left = info.jsEvent.pageX - 300;
    // } else {
    //   contentFrom.left = info.jsEvent.pageX;
    // }
    getInfo(info.event._def.extendedProps.scheduleRecordId);
  },
  clientEvents: (info: any) => {
    console.log(info);
  },
  dateClick: (info: any) => {
    addDate(info.dateStr);
  },
  dayClick: (info: any) => {
    console.log(info, "dayClick");
  },
  editable: true
});
const contentDialog = ref();
const getInfo = async (val: number) => {
  let res = await scheduleRecordInfo({ scheduleRecordId: val });
  if (res.code === 20000) {
    contentInfo.info = res.data;
    nextTick(() => {
      if (contentInfo.info.type === 101) {
        mettingInfoRef.value?.openDialog();
      } else {
        contentDialog.value?.openDialog();
      }
    });
  }
  // scheduleRecordInfo({ scheduleRecordId: val }).then((res: any) => {
  //   contentInfo.info = res.data;
  // });
};
const delEvents = (info: any) => {
  if (info.scheduleRecordId) {
    scheduleRecordId.value = info.scheduleRecordId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const scheduleRecordId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    scheduleRecordId: scheduleRecordId.value
  };
  let res = await scheduleRecordDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    scheduleRecordId.value = null;
    delDialog.value.dialogVisible = false;
    getScheduleRecordList();
  }
};

const gotoDate = (times: any) => {
  nowTime.value = parseTime(new Date().getTime(), "{y}年{m}月");
  calendars.value.getApi().gotoDate(times);
};
const getScheduleRecordList = () => {
  let infos = { startTime: params.startTime, endTime: params.endTime };
  scheduleRecordList(infos).then((res: any) => {
    let arr: any = [];
    res.data.array.map((v: any) => {
      let h = Number(parseTime(v.startTime, "{h}"));
      let i = parseTime(v.startTime, "{h}:{i}");
      const t = ref("");
      if (h >= 12) {
        t.value = `下午${i} ${v.content || ""}`;
      } else {
        t.value = `上午${i} ${v.content || ""}`;
      }
      arr.push({
        title: t.value,
        start: parseTime(v.startTime, "{y}-{m}-{d}"),
        end: parseTime(v.endTime + 24 * 60 * 60 * 1000, "{y}-{m}-{d}"),
        color: v.type === 102 ? "#c1f1bd" : "#BABAFF",
        scheduleRecordId: v.scheduleRecordId
      });
    });
    calendarOptions.events = arr;
  });
};
const mettingInfoRef = ref();
const showDetail = (val: any) => {
  if (val === 101) {
    mettingInfoRef.value?.openDialog();
  }
};

onMounted(() => {
  gotoDate(new Date());
  searchData(new Date().getTime());
});
</script>

<style scope lang="scss">
.fc .fc-daygrid-event {
  margin-top: 3px !important;
}
.content_box .fc-daygrid-block-event .fc-event-title {
  color: #333;
}
.scheduleManage .calendar .el-calendar-table .el-calendar-day {
  padding: 5px;
  height: 45px;
}
.scheduleManage .fc .fc-daygrid-day.fc-day-today {
  background: #f5f5f5;
}
/* .scheduleManage .fc .fc-daygrid-day.fc-day-today .fc-daygrid-day-number {
  background: #2e65df;
} */
.scheduleManage .fc .fc-toolbar.fc-header-toolbar {
  margin-bottom: 14px;
}
.scheduleManage .fc-view-harness {
  height: 100% !important;
}
</style>
<style scoped lang="scss">
.scheduleManage {
  height: 100%;
  .schedule-left {
    width: 274px;
    height: 100%;
    border-radius: 6px;
    background: #fcfcfc;
    border-radius: 6px 0px 0px 6px;
    padding: 18px 20px;
    position: relative;
    .calendar {
      // width: 234px;
      position: absolute;
      left: 0px;
      bottom: -10px;
      margin-bottom: 10px;
      .calendar-date {
        font-weight: 900;
      }
      .calendar-points {
        width: 4px;
        height: 4px;
        border-radius: 50%;
        margin-right: 2px;
        margin-bottom: 2px;
      }
    }
  }
  .schedule-right {
    border-radius: 6px;
    width: 100%;
    height: 100%;
    padding-top: 15px;
    background: #fff;
  }
  .content_box {
    height: 100%;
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
}
.calendar-title {
  font-size: 22px;
  font-family: PingFangSC-Semibold, PingFang SC;
  font-weight: 600;
  color: #333333;
  margin-left: 20px;
}
.tForm {
  background: #fff;
  padding: 10px;
  border-radius: 6px;
}
.content-show {
  background: #fff;
  border-radius: 8px;
  border: 1px solid #e6e6e6;
  padding: 15px 12px;
  .toMeeting {
    cursor: pointer;
  }
  .richeng {
    width: 20px;
    height: 19px;
  }
  .tubiao {
    width: 14px;
    height: 14px;
  }
  .name {
    font-family: PingFangSC-Semibold, PingFang SC;
    font-weight: 600;
    color: #333333;
  }
  .close {
    width: 12px;
    height: 12px;
    cursor: pointer;
  }
  .mess {
    border-top: 1px solid #e6e6e6;
    margin-top: 10px;
    padding-top: 10px;
    .num {
      color: #2e65df;
    }
  }
}
</style>
