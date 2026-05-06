<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-06-13 14:00:08
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-09 17:14:29
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\metting\schedule.vue
 * 
-->
<template>
  <div class="schedule flex-direction-c flex-box">
    <breadcrumb :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <div class="flex-box flex-between flex-ver-v">
      <el-form :inline="true" :model="schedule.form" class="mt20" label-width="80px">
        <el-form-item style="width: 240px">
          <el-select class="ml10" v-model="schedule.form.roomOrganizeId" placeholder="">
            <el-option
              v-for="(item, index) in organizeList"
              :key="index + 'meetingRoomList'"
              :label="item.shortName"
              :value="item.organizeId"
            />
          </el-select>
        </el-form-item>
        <el-form-item style="width: 180px">
          <el-input class="ml10" v-model="schedule.form.roomName" placeholder="请输入会议室/房间名称" clearable />
        </el-form-item>
        <el-form-item>
          <el-input class="ml10" v-model="schedule.form.title" placeholder="请输入会议主题" clearable />
        </el-form-item>
        <el-form-item>
          <el-input class="ml10" v-model="schedule.form.operatorName" placeholder="请输入创建人" clearable />
        </el-form-item>
        <el-form-item>
          <el-time-picker
            class="ml10"
            is-range
            range-separator="-"
            v-model="schedule.form.week"
            type="date"
            start-placeholder="开始时间"
            end-placeholder="结束时间"
            value-format="HH:mm"
            format="HH:mm"
            @change="changeTime"
          />
        </el-form-item>
        <el-form-item class="ml10">
          <el-button type="primary" @click="onSubmit">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
      <div>
        <el-button class="export_record" @click="exportRecord">导出记录</el-button>
      </div>
    </div>

    <!-- time btn -->
    <div class="timeBtn flex-box">
      <div class="time_left flex-box">
        <div class="currentDate">{{ currentDate }}年第{{ week }}周</div>
        <div class="dateWeek flex-box ml10">
          <el-button plain class="arrow_icon" @click="prevWeek"
            ><el-icon><ArrowLeft /></el-icon
          ></el-button>
          <el-date-picker
            ref="datePicker"
            class="ml6 mr6"
            v-model="schedule.form.weekDate"
            type="week"
            placeholder="请选择"
            value-format="YYYY-MM-DD"
            :cell-class-name="cellClaaName"
            :format="schedule.form.weekDate[0] + ' 至 ' + schedule.form.weekDate[1]"
            @change="changeWeek"
            :clearable="false"
          />
          <el-button plain class="arrow_icon" @click="nextWeek"
            ><el-icon><ArrowRight /></el-icon
          ></el-button>
          <el-button plain round @click="defaultWeek">本周</el-button>
        </div>
      </div>
      <div class="time_right">
        <el-checkbox-group v-model="schedule.form.statuss" @change="changeStatus">
          <el-checkbox label="未开始" :value="101" class="started" />
          <el-checkbox label="即将开始" :value="102" class="begin" />
          <el-checkbox label="会议中" :value="103" class="underway" />
          <el-checkbox label="已结束" :value="104" class="finished" />
          <el-checkbox label="已撤销" :value="105" class="revocation" />
        </el-checkbox-group>
      </div>
    </div>
    <!-- table 周会议 -->
    <t-layout-page class="flex-table mt20">
      <t-layout-page-item>
        <t-table
          :table="schedule.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="schedule.table.columns"
        >
          <template #one="{ scope }">
            <div class="meetingRecordList">
              <div
                class="meetingRecord flex-box"
                v-for="(item, index) in scope.row?.meetingScheduleDateList[0]?.meetingRecordList"
                :key="index + 'meetingRecord'"
                :class="STSTEMENTTIME_TYPE[item.status]"
                @click="toDetail(item)"
              >
                <div class="title flex1 overhidden">{{ item.title }}</div>
                <div class="time" v-if="item.multiDay !== 1">
                  {{ parseTime(item.startTime, "{h}:{i}") }}
                </div>
                <div class="time" v-else>00:00</div>
              </div>
            </div>
          </template>
          <template #two="{ scope }">
            <div class="meetingRecordList">
              <div
                class="meetingRecord flex-box"
                v-for="(item, index) in scope.row?.meetingScheduleDateList[1]?.meetingRecordList"
                :key="index + 'meetingRecord'"
                :class="STSTEMENTTIME_TYPE[item.status]"
                @click="toDetail(item)"
              >
                <div class="title flex1 overhidden text">{{ item.title }}</div>
                <div class="time" v-if="item.multiDay !== 1">{{ parseTime(item.startTime, "{h}:{i}") }}</div>
                <div class="time" v-if="item.multiDay === 1">00:00</div>
              </div>
            </div>
          </template>
          <template #three="{ scope }">
            <div class="meetingRecordList">
              <div
                class="meetingRecord flex-box"
                v-for="(item, index) in scope.row?.meetingScheduleDateList[2]?.meetingRecordList"
                :key="index + 'meetingRecord'"
                :class="STSTEMENTTIME_TYPE[item.status]"
                @click="toDetail(item)"
              >
                <div class="title flex1 overhidden">{{ item.title }}</div>
                <div class="time" v-if="item.multiDay !== 1">{{ parseTime(item.startTime, "{h}:{i}") }}</div>
                <div class="time" v-if="item.multiDay === 1">00:00</div>
              </div>
            </div>
          </template>
          <template #four="{ scope }">
            <div class="meetingRecordList">
              <div
                class="meetingRecord flex-box"
                v-for="(item, index) in scope.row?.meetingScheduleDateList[3]?.meetingRecordList"
                :key="index + 'meetingRecord'"
                :class="STSTEMENTTIME_TYPE[item.status]"
                @click="toDetail(item)"
              >
                <div class="title flex1 overhidden">{{ item.title }}</div>
                <div class="time" v-if="item.multiDay !== 1">{{ parseTime(item.startTime, "{h}:{i}") }}</div>
                <div class="time" v-if="item.multiDay === 1">00:00</div>
              </div>
            </div>
          </template>
          <template #five="{ scope }">
            <div class="meetingRecordList">
              <div
                class="meetingRecord flex-box"
                v-for="(item, index) in scope.row?.meetingScheduleDateList[4]?.meetingRecordList"
                :key="index + 'meetingRecord'"
                :class="STSTEMENTTIME_TYPE[item.status]"
                @click="toDetail(item)"
              >
                <div class="title flex1 overhidden">{{ item.title }}</div>
                <div class="time" v-if="item.multiDay !== 1">{{ parseTime(item.startTime, "{h}:{i}") }}</div>
                <div class="time" v-if="item.multiDay === 1">00:00</div>
              </div>
            </div>
          </template>
          <template #six="{ scope }">
            <div class="meetingRecordList">
              <div
                class="meetingRecord flex-box"
                v-for="(item, index) in scope.row?.meetingScheduleDateList[5]?.meetingRecordList"
                :key="index + 'meetingRecord'"
                :class="STSTEMENTTIME_TYPE[item.status]"
                @click="toDetail(item)"
              >
                <div class="title flex1 overhidden">{{ item.title }}</div>
                <div class="time" v-if="item.multiDay !== 1">{{ parseTime(item.startTime, "{h}:{i}") }}</div>
                <div class="time" v-if="item.multiDay === 1">00:00</div>
              </div>
            </div>
          </template>
          <template #seven="{ scope }">
            <div class="meetingRecordList">
              <div
                class="meetingRecord flex-box"
                v-for="(item, index) in scope.row?.meetingScheduleDateList[6]?.meetingRecordList"
                :key="index + 'meetingRecord'"
                :class="STSTEMENTTIME_TYPE[item.status]"
                @click="toDetail(item)"
              >
                <div class="title flex1 overhidden">{{ item.title }}</div>
                <div class="time" v-if="item.multiDay !== 1">{{ parseTime(item.startTime, "{h}:{i}") }}</div>
                <div class="time" v-if="item.multiDay === 1">00:00</div>
              </div>
            </div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <mettingInfo ref="mettingInfoRef" :id="detailId"></mettingInfo>
    <!-- 导出记录 -->
    <exportRecordDialog ref="exportRecordDialogRef"></exportRecordDialog>
  </div>
</template>

<script setup lang="ts">
import "dayjs/locale/zh-cn";
import { reactive, ref } from "vue";
import { useRouter } from "vue-router";
import { meetingRecordSchedule, myScopePortalAndRootOrganizes } from "@/api/workbench/metting";
import { STSTEMENTTIME_TYPE } from "@/utils/enums";
import { parseTime } from "@/utils";
import mettingInfo from "@/views/workbench/scheduleManage/mettingInfo.vue";
import exportRecordDialog from "./components/exportRecordDialog.vue";
import moment from "moment";
const router = useRouter();
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: "/workbench/metting" },
  { name: "会议日程", path: "" }
]);
const datePicker = ref();
const exportRecordDialogRef = ref();
const currentDate = ref(moment().format("YYYY"));
const week = ref(moment().week());

const schedule: any = reactive({
  form: {
    roomOrganizeId: "",
    // meetingRoomId: null,
    roomName: "",
    title: "",
    operatorName: "",
    startBucketTime: "", //时间段开始 比如 10:00:00
    endBucketTime: "", // 时间段结束 比如 11:00:00
    type: "",
    weekStartTime: moment().startOf("isoWeek").valueOf(), //周开始时间
    weekEndTime: moment().endOf("isoWeek").valueOf(), //周结束时间
    week: "",
    weekDate: [moment().weekday(1).format("YYYY-MM-DD"), moment().weekday(7).format("YYYY-MM-DD")], //[HH:mm,HH:mm ]
    statuss: [101, 102, 103, 104]
  },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    border: true,
    // 表头数据
    columns: [
      { prop: "name", label: "会议室/房间" },
      {
        prop: "meetingRecordList",
        label: "周一",
        slotName: "one",
        noShowTip: false,
        renderHeader: (item: any) => {
          return h(
            "div",
            { style: { "text-align": "center" } },
            {
              default: () => item.label
            }
          );
        }
      },
      {
        prop: "meetingRecordList",
        label: "周二",
        slotName: "two",
        noShowTip: false,
        renderHeader: (item: any) => {
          return h(
            "div",
            { style: { "text-align": "center" } },
            {
              default: () => item.label
            }
          );
        }
      },
      {
        prop: "meetingRecordList",
        label: "周三",
        slotName: "three",
        noShowTip: false,
        renderHeader: (item: any) => {
          return h(
            "div",
            { style: { "text-align": "center" } },
            {
              default: () => item.label
            }
          );
        }
      },
      {
        prop: "meetingRecordList",
        label: "周四",
        slotName: "four",
        noShowTip: false,
        renderHeader: (item: any) => {
          return h(
            "div",
            { style: { "text-align": "center" } },
            {
              default: () => item.label
            }
          );
        }
      },
      {
        prop: "meetingRecordList",
        label: "周五",
        slotName: "five",
        noShowTip: false,
        renderHeader: (item: any) => {
          return h(
            "div",
            { style: { "text-align": "center" } },
            {
              default: () => item.label
            }
          );
        }
      },
      {
        prop: "meetingRecordList",
        label: "周六",
        slotName: "six",
        noShowTip: false,
        renderHeader: (item: any) => {
          return h(
            "div",
            { style: { "text-align": "center" } },
            {
              default: () => item.label
            }
          );
        }
      },
      {
        prop: "meetingRecordList",
        label: "周日",
        slotName: "seven",
        noShowTip: false,
        renderHeader: (item: any) => {
          return h(
            "div",
            { style: { "text-align": "center" } },
            {
              default: () => item.label
            }
          );
        }
      }
    ]
  }
});
const cellClaaName = (val: any) => {
  if (moment(val).valueOf() === moment(schedule.form.weekDate[0]).valueOf()) {
    return "in-range start-date";
  } else if (moment(val).valueOf() === moment(schedule.form.weekDate[1]).valueOf()) {
    return "in-range end-date";
  } else if (
    moment(val).valueOf() > moment(schedule.form.weekDate[0]).valueOf() &&
    moment(val).valueOf() < moment(schedule.form.weekDate[1]).valueOf()
  ) {
    return "currentHighlight";
  }
};
//
const changeStatus = (val: any) => {
  schedule.form.statuss = val;
  getMeetingRecordSchedule();
};
//时间段 变更
const changeTime = (val: any) => {
  schedule.form.startBucketTime = val[0] + ":00";
  schedule.form.endBucketTime = val[1] + ":00";
  getMeetingRecordSchedule();
};
const changeWeek = (val: any) => {
  // val 获取到开始时间
  schedule.form.weekDate = [val, moment(val).add(6, "days").format("YYYY-MM-DD")];
  schedule.form.weekStartTime = moment(val).startOf("day").valueOf();
  schedule.form.weekEndTime = moment(val).add(6, "days").endOf("day").valueOf();
  week.value = moment(val).week();
  currentDate.value = moment(val).format("YYYY");
  getMeetingRecordSchedule();
};
const tabBack = (val: any) => {
  router.push(val.path);
};
const onSubmit = () => {
  schedule.table.currentPage = 1;
  getMeetingRecordSchedule();
};
const reset = () => {
  schedule.form = {
    // meetingRoomId: null,
    roomName: "",
    title: "",
    operatorName: "",
    startBucketTime: "", //时间段开始 比如 10:00:00
    endBucketTime: "", // 时间段结束 比如 11:00:00
    type: "",
    weekStartTime: moment().startOf("isoWeek").valueOf(), //周开始时间
    weekEndTime: moment().endOf("isoWeek").valueOf(), //周结束时间
    week: "",
    weekDate: [moment().weekday(1).format("YYYY-MM-DD"), moment().weekday(7).format("YYYY-MM-DD")], //[HH:mm,HH:mm ]
    statuss: [101, 102, 103, 104, 105]
  };
  if (organizeList.value.length > 0) {
    schedule.form.roomOrganizeId = organizeList.value[0].organizeId;
  }
  week.value = moment(new Date()).week();
  currentDate.value = moment(new Date()).format("YYYY");
  schedule.table.currentPage = 1;
  getMeetingRecordSchedule();
};
// 导出记录
const exportRecord = () => {
  exportRecordDialogRef.value.openDialog();
};
const handlesSizeChange = (val: number) => {
  schedule.table.pageSize = val;
  getMeetingRecordSchedule();
};
const handlesCurrentChange = (val: number) => {
  schedule.table.currentPage = val;
  getMeetingRecordSchedule();
};
const getMeetingRecordSchedule = async () => {
  let postData = {
    ...schedule.form,
    page: schedule.table.currentPage,
    size: schedule.table.pageSize
  };
  let res = await meetingRecordSchedule(postData);
  if (res.code === 20000) {
    let scheduleDayList: string[] = [];
    schedule.table.data = res.data.array;
    schedule.table.total = res.data.totalSize;
    // 获取 所选的这周
    Array.from({ length: 7 }, (_, index) => {
      scheduleDayList.push(moment(schedule.form.weekStartTime).add(index, "days").format("MM-DD"));
    });
    schedule.table.columns.forEach((item: any, index: any) => {
      if (index !== 0) {
        item.label = `${item.label.substring(0, 2)}\u00A0${scheduleDayList[index - 1]}`;
      }
    });
  }
};

const prevWeek = () => {
  //上一周
  let currentStartDay = moment(schedule.form.weekStartTime).subtract(7, "days").format("YYYY-MM-DD");
  changeWeek(currentStartDay);
};
const nextWeek = () => {
  //下一周
  let currentStartDay = moment(schedule.form.weekStartTime).add(7, "days").format("YYYY-MM-DD");
  changeWeek(currentStartDay);
};
const defaultWeek = () => {
  //下一周
  let currentStartDay = moment().weekday(1).format("YYYY-MM-DD");
  changeWeek(currentStartDay);
};
const mettingInfoRef = ref();
const detailId = ref();
const toDetail = async (item: any) => {
  detailId.value = item.meetingRecordId;
  nextTick(() => {
    mettingInfoRef.value?.openDialog();
  });
};
// 我有权限的门户单位列表+集团
const organizeList: any = ref([]);
const getMyScopePortalAndRootOrganizes = async () => {
  let postData = {
    accessCode: 705694
  };
  let res = await myScopePortalAndRootOrganizes(postData);
  if (res.code === 20000) {
    organizeList.value = res.data.array;
    if (organizeList.value.length > 0) {
      schedule.form.roomOrganizeId = organizeList.value[0].organizeId;
    }
  }
};
onMounted(async () => {
  // getMeetingRoomList();
  await getMyScopePortalAndRootOrganizes();
  getMeetingRecordSchedule();
});
</script>

<style scoped lang="scss">
:deep(.el-scrollbar__view) {
  height: 100%;
}
.schedule {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  padding: 10px 20px;
  :deep(.el-form--inline .el-form-item) {
    margin-right: 0px;
  }
  .timeBtn {
    height: 26px;
    align-items: center;
    justify-content: space-between;
    .time_left,
    .time_right {
      align-items: center;
      :deep(.started) .el-checkbox__inner {
        background: #eea038;
        border-color: #eea038;
        &::after {
          border-color: #ffffff;
        }
      }
      :deep(.begin) .el-checkbox__inner {
        background: #2e65df;
        border-color: #2e65df;
        &::after {
          border-color: #ffffff;
        }
      }
      :deep(.underway) .el-checkbox__inner {
        background: #00af4b;
        border-color: #00af4b;
        &::after {
          border-color: #ffffff;
        }
      }
      :deep(.finished) .el-checkbox__inner {
        background: #999999;
        border-color: #999999;
        &::after {
          border-color: #ffffff;
        }
      }
      :deep(.revocation) .el-checkbox__inner {
        background: #ff8383;
        border-color: #ff8383;
        &::after {
          border-color: #ffffff;
        }
      }
    }
    .currentDate {
      font-weight: 600;
      font-size: 18px;
      color: #333333;
      line-height: 18px;
      height: 18px;
    }
    .dateWeek {
      align-items: center;
      .arrow_icon {
        width: 26px;
        border-radius: 4px;
      }
    }
  }
  .meetingRecordList {
    max-height: 100px;
    width: 100%;
    overflow-y: scroll;
    &::-webkit-scrollbar {
      width: 0; /* 隐藏滚动条 */
    }
    .meetingRecord {
      width: 100%;
      height: 20px;
      padding: 4px;
      align-items: center;
      justify-content: space-between;
      overflow: hidden;
      border-radius: 2px;
      margin-bottom: 4px;
      cursor: pointer;
      .title {
        white-space: nowrap;
        // 溢出显示省略号
        text-overflow: ellipsis;
        font-weight: 400;
        color: #333333;
      }
      .time {
        min-width: 50px;
        width: 50px;
        line-height: 12px;
        text-align: right;
      }
    }
    .started {
      background: #ffddb0;
    }
    .begin {
      background: #a7c2ff;
    }
    .underway {
      background: #a6eaae;
    }
    .finished {
      background: #e0e0e0;
    }
    .revocation {
      background: #ffb6b6;
    }
  }
  :deep(.el-table) .el-table__row td:not(:nth-child(1)) .cell {
    padding: 0;
  }
}
</style>
<style>
.currentHighlight .el-date-table-cell {
  background-color: var(--el-datepicker-inrange-bg-color);
}
</style>
