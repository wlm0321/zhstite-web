<template>
  <div>
    <homeHeader class="mb15" title="知识仓库" :identifying="'trendsLeft'" @even-more="evenMore"></homeHeader>
    <div class="tit" v-for="(item, index) in list" :key="index">
      <div class="pos-r flex-box flex-ver-v">
        <div class="points"></div>
        <div class="w300 sle">{{ item.name }}</div>
      </div>
      <div class="flex-box flex-ver-v flex-between mt5">
        <div class="w240 color-999 font12">{{ item.a }}</div>
        <div class="color-999 font12 ml20">{{ item.time }}</div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import homeHeader from "./header.vue";
const evenMore = () => {
  console.log();
};
const list = reactive([
  {
    name: "行政办公标准化工作手册（定稿）2023版",
    a: "按照总部相关行政管理制度，并结合总部日常办公工作要求，现制定行政办公标准化工作手册。",
    time: "2023-07-26"
  },
  {
    name: "​部门培训-《每刻报销》系统上线",
    a: "部门培训-《每刻报销》系统上线",
    time: "2023-06-14"
  },
  {
    name: "华南集团财务管理部2023年第二次财务培训",
    a: "1、金税四期财务需注意事项及思维 2、企业注销及股权需注意事项",
    time: "2023-05-06"
  }
  // {
  //   name: "安徽公司项目财务综合交底",
  //   a: "安徽公司项目财务综合交底",
  //   time: "2023-05-06"
  // },
  // {
  //   name: "华南集团2023年第一次培训",
  //   a: "数字化集采实操培训",
  //   time: "2023-04-14"
  // }
]);
</script>

<style scoped lang="scss">
.tit {
  height: 62px;
  border-bottom: 1px solid #eeeeee;
  // border: 1px solid #eeeeee;
  padding-top: 10px;
  &:hover {
    cursor: pointer;
    .w300 {
      color: #2e65df;
    }
  }
  .points {
    width: 6px;
    height: 6px;
    background: #dcdcdc;
    border-radius: 50%;
    position: absolute;
    left: 0;
  }
  .w300 {
    width: 300px;
    margin-left: 14px;
  }
  .w240 {
    width: 240px;
    margin-left: 15px;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
  .active {
    background: #faa100;
  }
}
</style>
