<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-05-15 17:29:00
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-16 09:47:56
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\manageSystem\pdfView.vue
 * 
-->
<template>
  <div class="pdfRiview flex-box flex-direction-c">
    <div class="iconImg flex-box flex-ver-v flex-ver-h-left">
      <div class="icon-back flex-box flex-ver">
        <el-icon class="back" color="#999" @click="tabBack"><ArrowLeft /></el-icon>
      </div>
      <span class="fileName ml8 mt1">{{ annexPostData.fileName }}</span>
    </div>
    <div class="annexView flex-box flex-ver flex1">
      <pdfWorker v-if="isPDF(suffix)" :url="downUrl"></pdfWorker>
      <wordPreview v-else-if="isWord(suffix)" :height="'100%'" :width="'100%'" :url="downUrl"></wordPreview>
      <pptxPreview v-else-if="isPPT(suffix)" :url="downUrl"></pptxPreview>
    </div>
  </div>
</template>
<script setup lang="ts">
import { download } from "@/api/index";
import { useUserStore } from "@/store/modules/user";
import { useRouter } from "vue-router";
const userStore = useUserStore();
const router = useRouter();
import pdfWorker from "@/components/pdfJsWorker/index.vue";
const { annexPostData } = storeToRefs(userStore);
const tabBack = () => {
  router.go(-1);
};
let downUrl = ref();
let suffix = ref();
const get = async () => {
  let res = await download(annexPostData.value);
  downUrl.value = res.data.downloadUrl;
  suffix.value = res.data.suffix;
};
const isPDF = (suffix: any) => {
  return [".pdf"].includes(suffix?.toLowerCase());
};
const isWord = (suffix: any) => {
  return [".doc", ".docx"].includes(suffix?.toLowerCase());
};
const isPPT = (suffix: any) => {
  return [".ppt", ".pptx"].includes(suffix?.toLowerCase());
};
onMounted(() => {
  get();
});
</script>

<style lang="scss" scoped>
.pdfRiview {
  width: 100%;
  height: 100%;
  padding: 20px;
  background: #fff;
  overflow: hidden;
  .iconImg {
    width: 100%;
    margin-right: 20px;
    margin-bottom: 10px;
    height: 18px;
    .fileName {
      width: 95%;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }
    .icon-back {
      cursor: pointer;
      width: 26px;
      height: 26px;
      background: #ffffff;
      border-radius: 4px;
      border: 1px solid #e9e9e9;
    }
  }
  .annexView {
    overflow-y: auto;
  }
}
</style>
