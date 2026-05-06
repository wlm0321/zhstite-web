<template>
  <div class="w100Per flex-box">
    <el-watermark :content="config.content" :font="config.font" class="w100Per">
      <div id="pptx" class="pptx w100per flex1 flex-box flex-ver-h"></div>
    </el-watermark>
    <!-- <div id="pptx" v-if="detailItem.fileType === 'pptx'"></div> -->
  </div>
</template>

<script lang="ts" setup>
import { onMounted } from "vue";
import { useUserStore } from "@/store/modules/user";
declare global {
  var $: any;
}
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const props = withDefaults(defineProps<{ url: string }>(), {
  url: ""
});
// js部分 jquery已在index.html中引入 无需另外安装
// let childRef = document.getElementsByClassName("pptx"); //用docx-preview渲染
const handlePPtx = () => {
  $("#pptx").pptxToHtml({
    // pptxFileUrl: detailItem.value.filePath, //pptx文件地址
    pptxFileUrl: props.url, //pptx文件地址
    slidesScale: "50%",
    slideMode: false /** true,false*/,
    slideType: "divs2slidesjs" /*'divs2slidesjs' (default) , 'revealjs'(https://revealjs.com)  -TODO*/,
    revealjsPath: "" /*path to js file of revealjs - TODO*/,
    keyBoardShortCut: false /** true,false ,condition: slideMode: true XXXXX - need to remove - this is doublcated*/,
    mediaProcess: true /** true,false: if true then process video and audio files */,
    jsZipV2: false,
    themeProcess: true /*true (default) , false, "colorsAndImageOnly"*/,
    incSlide: {
      width: 0,
      height: 0
    },
    slideModeConfig: {
      first: 1,
      nav: true /** true,false : show or not nav buttons*/,
      navTxtColor: "black" /** color */,
      keyBoardShortCut: true /** true,false ,condition: */,
      showSlideNum: true /** true,false */,
      showTotalSlideNum: true /** true,false */,
      autoSlide: true /** false or seconds , F8 to active ,keyBoardShortCut: true */,
      randomAutoSlide: false /** true,false ,autoSlide:true */,
      loop: false /** true,false */,
      background: false /** false or color*/,
      transition:
        "default" /** transition type: "slid","fade","default","random" , to show transition efects :transitionTime > 0.5 */,
      transitionTime: 1 /** transition time between slides in seconds */
    }
  });
};
onMounted(() => {
  handlePPtx();
});
</script>

<style lang="scss" scoped>
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
:deep(.pptx) {
  // width: 100%;
  overflow-y: auto;
}
</style>
