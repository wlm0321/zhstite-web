<template>
  <div class="trendsRight">
    <!-- header -->
    <homeHeader title="管理制度" :identifying="'trendsRight'" @even-more="evenMore"></homeHeader>
    <!-- Main -->
    <div class="trends_main mt20">
      <!-- 默认第一条数据 -->
      <div class="flow_diagram mb14">
        <div class="name">{{ firstName }}</div>
        <div class="text mt18">
          {{ firstText }}
        </div>
      </div>
      <div class="herf_file mb10 flex-box flex-between flex-ver-h" v-for="(fileI, fileJ) in fileData" :key="fileJ + 'fileData'">
        <div class="file_name flex-box flex-ver-v flex-ver-h-left">
          <img :src="fileI.img" alt="" class="img mr15" />
          <span class="name">{{ fileI.name }}</span>
        </div>
        <div class="flie_text">
          {{ fileI.unit }}
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts" name="trendsRight">
// import { defineComponent ,reactive,ref} from "vue";
import homeHeader from "./header.vue";
const firstName = ref("2021-09-26.pdf");
const firstText = ref("控股集团制度和流程列表");
const fileData = reactive([
  {
    img: new URL("@/assets/home/home_telephone.png", import.meta.url).href,
    name: "控股集团管理制度.xlsx",
    unit: "文件"
  },
  {
    img: new URL("@/assets/home/home_telephone.png", import.meta.url).href,
    name: "控股集团管理流程.xlsx",
    unit: "文件"
  }
]);
const evenMore = () => {
  console.log();
};
</script>

<style scoped lang="scss">
.trendsRight {
  padding: 18px 20px 14px;
  .trends_main {
    background: var(--el-color-white);
    .flow_diagram {
      background: #f9f9f9;
      padding: 20px;
      height: 90px;
      border-radius: 6px;
      .name {
        font-weight: 700;
        // color: var(--el-color-primary);
        color: #2e65df;
        font-size: 14px;
        line-height: 14px;
      }
      .text {
        font-weight: 900;
        color: #333;
        // color: var(--el-menu-text-color);
        font-size: 18px;
        line-height: 18px;
      }
    }
    .flow_diagram:hover {
      cursor: pointer;
      background: #e8eefd;
      .text {
        color: #2e65df;
      }
      .name {
        color: #2e65df;
      }
    }
    .herf_file {
      height: 40px;
      background: #f8faff;
      border-radius: 4px;
      padding: 9px 22px 9px 6px;
      .img {
        width: 24px;
        height: 22px;
      }
      .name {
        font-size: 14px;
        line-height: 22px;
        color: #333;
        // color: var(--el-menu-text-color);
      }
      .flie_text {
        font-size: 12px;
        color: $color-high-grey;
      }
    }
    .herf_file:hover {
      cursor: pointer;
      .name {
        color: #2e65df;
      }
    }
  }
}
</style>
