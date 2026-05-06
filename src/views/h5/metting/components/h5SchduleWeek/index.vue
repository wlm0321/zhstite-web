<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-02 10:45:32
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 11:35:44
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\metting\components\h5SchduleWeek\index.vue
 * 
-->
<template>
  <div class="weekly-calendar">
    <!-- 日历 周 -->
    <div class="day-header flex-box">
      <!-- 箭头 icon -->
      <ElIcon class="arrowLeft" @click="lastWeek" size="18"><ArrowLeft /></ElIcon>
      <div v-for="weekDay in daysOfWeek" :key="weekDay" class="week_header">{{ weekDay }}</div>
      <ElIcon class="arrowRight" @click="nextWeek" size="18"><ArrowRight /></ElIcon>
    </div>
    <!-- 天 -->
    <div class="days-container flex-box">
      <div
        v-for="(day, dayJ) in currentWeekDates"
        :key="dayJ + 'currentWeekDates' + currentKey"
        class="week_box flex-box"
        @click="changeDay(day)"
      >
        <div class="week_day flex-box" :class="{ 'current-day': isToday(day) }" :key="dayJ + 'currentWeekDates' + currentKey">
          {{ day }}
        </div>
        <!-- dot 当天有会议 显示下标-->
        <div class="dot flex-box" v-if="dotShow(dayJ)"></div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from "vue";
import moment from "moment";
const props = defineProps<{ selectDot: number[] }>();
const emits = defineEmits<{
  (e: "onChangeDay", date: string): void;
  (e: "onchangeWeek", dateObj: object): void;
}>();
const selectDotList: any = ref([]);
const daysOfWeek = ["一", "二", "三", "四", "五", "六", "日"];
// 当前周
const startOfWeek = ref(moment().clone().startOf("isoWeek").format("YYYY-MM-DD"));
// 筛选项 当前周
const weekDates: any = ref([]);
// 重新 赋值 class
let currentKey = ref(0);
// 选中天 默认当天
const selectDay = ref(moment().startOf("day").format("YYYY-MM-DD"));
const currentWeekDates = computed(() => {
  let dates: any[] = [];
  let fiterWeekDate: any[] = [];
  Array.from(new Array(7), (item: any, index: any) => {
    dates.push(Number(moment(startOfWeek.value).add(index, "days").format("DD")));
    fiterWeekDate.push(moment(startOfWeek.value).add(index, "days").format("YYYY-MM-DD"));
    weekDates.value = fiterWeekDate;
  });
  return dates;
});
const isToday = (val: any) => {
  return val === Number(moment(selectDay.value).format("DD"));
};
//选择天
const changeDay = (val: number) => {
  let num = val < 10 ? "0" + val : val;
  let newSelectDay = weekDates.value!.filter((item: any) => Number(item.split("-")[2]) === Number(num));
  selectDay.value = newSelectDay[0];
  emits("onChangeDay", selectDay.value);
  nextTick(() => {
    ++currentKey.value;
  });
};
/**
 *
 * @param index 索引
 */
const dotShow = (index: number) => {
  return selectDotList.value.includes(index);
};
// 上周
const lastWeek = () => {
  selectDotList.value = []; // 重置点
  startOfWeek.value = moment(startOfWeek.value).clone().subtract(1, "weeks").startOf("isoWeek").format("YYYY-MM-DD");
  let postData = {
    weekStartTime: moment(startOfWeek.value).startOf("day").valueOf(),
    weekEndTime: moment(startOfWeek.value).endOf("isoWeek").endOf("day").valueOf()
  };
  emits("onchangeWeek", postData);
};
const nextWeek = () => {
  selectDotList.value = [];
  startOfWeek.value = moment(startOfWeek.value).clone().add(1, "weeks").startOf("isoWeek").format("YYYY-MM-DD");
  let postData = {
    weekStartTime: moment(startOfWeek.value).startOf("day").valueOf(),
    weekEndTime: moment(startOfWeek.value).endOf("isoWeek").endOf("day").valueOf()
  };
  emits("onchangeWeek", postData);
};
watch(
  () => props.selectDot,
  () => {
    selectDotList.value = props.selectDot;
  },
  {
    immediate: true
  }
);
defineExpose({ selectDay });
</script>

<style scoped lang="scss">
.weekly-calendar {
  width: 100%;
  height: 230px;
  display: flex;
  flex-direction: column;
  .day-header {
    height: 90px;
    padding: 30px 86px;
    justify-content: space-between;
    border-bottom: 1px solid #eeeeee;
    position: relative;
    .el-icon {
      position: absolute;
      top: 30px;
    }
    .arrowLeft {
      left: 30px;
    }
    .arrowRight {
      right: 30px;
    }
    .week_header {
      width: 62px;
      height: 62px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      font-size: 30px;
      color: #333333;
      line-height: 30px;
      text-align: center;
    }
  }
  .days-container {
    flex: 1;
    overflow: hidden;
    padding: 26px 86px 30px 86px;
    justify-content: space-between;
    .week_box {
      flex-direction: column;
    }
    .week_day {
      font-size: 32px;
      width: 62px;
      height: 62px;
      justify-content: center;
      align-items: center;
    }
    .current-day {
      background: #004a9a;
      color: #fff;
      border-radius: 50%;
    }
    .dot {
      margin-left: 25px;
      margin-top: 10px;
      width: 12px;
      height: 12px;
      border-radius: 50%;
      background: #004a9a;
      justify-content: center;
      align-items: center;
    }
  }
}
</style>
