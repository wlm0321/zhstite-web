<template>
  <div @touchmove="handleTouch" class="h5-annexInfo">
    <div class="file-ppt flex-box flex-ver flex1" v-if="infoData?.url">
      <pdfPreview
        v-if="isPDF(infoData.suffix)"
        :url="infoData?.url"
        :width="'100vh'"
        :height="'100vh'"
        :isMobile="isH5"
      ></pdfPreview>
      <wordPreview v-else-if="isDocx(infoData.suffix)" :height="'100%'" :width="'100%'" :url="infoData?.url"></wordPreview>
      <img class="annex-img flex-box flex-ver" v-if="isPic(infoData.suffix)" :src="infoData?.url" />
    </div>
  </div>
</template>

<script setup lang="ts">
import pdfPreview from "@/components/pdfPreview/index.vue";
import wordPreview from "@/components/wordPreview/index.vue";
import { useRoute } from "vue-router";
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const isH5 = true;
const route = useRoute();
const isPDF = (suffix: any) => {
  return [".pdf"].includes(suffix.toLowerCase());
};
const isDocx = (suffix: any) => {
  return [".docx"].includes(suffix.toLowerCase());
};
const isPic = (suffix: any) => {
  return [".png", ".jpg"].includes(suffix.toLowerCase());
};
const annexUrl = route.query.url;

let infoData: any = reactive({
  suffix: "",
  url: ""
});
const urlDemo = (url: any) => {
  let filename = url.substring(url.lastIndexOf("/") + 1);
  return filename.substring(filename.lastIndexOf(".") + 1);
};

const getInfo = async () => {
  if (annexUrl) {
    infoData.url = annexUrl;
    infoData.suffix = "." + urlDemo(annexUrl);
  }
};
onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
.h5-annexInfo {
  height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
  background: #fff;
  .docPreview {
    width: 100%;
  }
  :deep(.docx) {
    padding: 20px !important;
    width: 100% !important;
    p {
      span {
        max-width: 100%;
        div {
          max-width: 100%;
          img {
            max-width: 100% !important;
            object-fit: contain;
          }
        }
      }
    }
  }
  #pdf-render {
    height: 100%;
    width: 100%;
  }
  .file-ppt {
    // width: 100vw;
    height: 100vh;
  }
  .annex-img {
    width: 100%;
  }
}
</style>
