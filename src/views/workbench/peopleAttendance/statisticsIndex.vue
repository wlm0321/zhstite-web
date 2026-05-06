<template>
  <div class="statisticsIndex flex-box">
    <div v-if="type === 0" class="statisticsList flex-box">
      <div class="list mr10 flex-box" v-for="(item, index) in list" :key="index" @click="changeType(item.type)">
        <div class="mr16">
          <img :src="item.img" class="statistics-index-img" />
        </div>
        <div>
          <div class="font14 font">{{ item.name }}</div>
          <div class="font14 color-666 mt4">{{ item.intro }}</div>
        </div>
      </div>
    </div>
    <!-- headline -->
    <div class="headline" v-if="type !== 0">
      <div class="flex-box flex-ver-v headlineBox" @click="resetType">
        <el-icon class="headLineIcon"><Back /></el-icon>
        <span class="text ml10">{{ headline }}</span>
      </div>
      <el-divider />
    </div>
    <!-- 月度汇总 -->
    <statisticsMonth v-if="type === 1"></statisticsMonth>
    <!-- 每日考勤 -->
    <statisticsDay v-if="type === 2"></statisticsDay>
    <!-- 原始记录 -->
    <sourceRecord v-if="type === 3"></sourceRecord>
  </div>
</template>
<script setup lang="ts">
import { ref } from "vue";
import statisticsMonth from "@/views/workbench/peopleAttendance/statisticsMonth.vue";
import statisticsDay from "@/views/workbench/peopleAttendance/statisticsDay.vue";
import sourceRecord from "@/views/workbench/peopleAttendance/sourceRecord.vue";
const type = ref(0);
const list = [
  {
    name: "月度汇总",
    intro: "按月统计考勤情况",
    img: new URL("@/assets/workbench/peopleAttendance/yue.png", import.meta.url).href,
    type: 1
  },
  {
    name: "每日考勤",
    intro: "记录员工每天考勤",
    img: new URL("@/assets/workbench/peopleAttendance/ri.png", import.meta.url).href,
    type: 2
  },
  {
    name: "原始记录",
    intro: "记录员工每条打卡记录",
    img: new URL("@/assets/workbench/peopleAttendance/yuanshi.png", import.meta.url).href,
    type: 3
  }
];
const headline = ref();
const changeType = (val: any) => {
  headline.value = list[val - 1]?.name || "";
  type.value = val;
};
const resetType = () => {
  type.value = 0;
};
</script>

<style scoped lang="scss">
.statisticsIndex {
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 20px;
  border-radius: 6px;
  flex-direction: column;
  .font {
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
  }
  .statisticsList {
    .list {
      width: 228px;
      height: 71px;
      background: #f9f9f9;
      border-radius: 9px;
      padding: 14px;
      cursor: pointer;
      .statistics-index-img {
        width: 44px;
        height: 44px;
      }
      &:hover {
        background: #e5edff;
      }
    }
  }
  .headline {
    cursor: pointer;
    margin: -20px -20px 0 -20px;
    .headlineBox {
      height: 36px;
      margin-left: 20px;
      &:hover {
        color: var(--el-color-primary);
        .headLineIcon {
          color: var(--el-color-primary);
        }
      }
      .headLineIcon {
        color: #333;
      }
      .headLineIcon &:hover {
        color: var(--el-color-primary);
      }
    }
    :deep(.el-divider--horizontal) {
      margin: 0px 0 10px 0;
    }
  }
}
</style>
