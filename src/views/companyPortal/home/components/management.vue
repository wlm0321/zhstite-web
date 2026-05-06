<template>
  <div class="shortcut">
    <!-- header -->
    <!-- <homeHeader title="管理制度" :identifying="'trendsLeft'" @even-more="evenMore"></homeHeader> -->
  </div>
</template>

<script setup lang="ts">
// import homeHeader from "./header.vue";
// const list = reactive([
//   {
//     name: "控股集团管理制度",
//     img: new URL("@/assets/home/home_shortcut_wenjian.png", import.meta.url).href
//   },
//   {
//     name: "控股集团管理流程",
//     img: new URL("@/assets/home/home_shortcut_wenjian.png", import.meta.url).href
//   },
//   {
//     name: "其他管理规定",
//     img: new URL("@/assets/home/home_shortcut_wenjian.png", import.meta.url).href
//   },
//   {
//     name: "人事管理",
//     img: new URL("@/assets/home/home_shortcut_wenjian.png", import.meta.url).href
//   },
//   {
//     name: "项目协同",
//     img: new URL("@/assets/home/home_shortcut_wenjian.png", import.meta.url).href
//   }
// ]);
// const evenMore = () => {
// };
</script>

<style scoped lang="scss">
.shortcut {
  overflow: auto;
  width: 410px;
  height: 248px;
  background: #fff;
  border-radius: 6px;
  padding: 10px 20px;
  .title-head {
    color: #333;
    font-weight: 600;
    font-size: 16px;
    margin-bottom: 20px;
  }
  .content {
    width: 33%;
    text-align: center;
    margin-bottom: 10px;
    .img {
      width: 60px;
      height: 60px;
    }
  }
  .content:hover {
    cursor: pointer;
    div {
      color: #2e65df;
    }
  }
  .content:nth-child(4n) {
    margin-right: 0px;
  }
}
</style>
