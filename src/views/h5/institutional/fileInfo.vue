<template>
  <div class="h5-fileInfo">
    <div class="file-ppt" v-if="infoData.managementSystemFile.url">
      <pdfPreview
        v-if="isPDF(infoData.managementSystemFile.suffix)"
        :url="infoData?.managementSystemFile?.url"
        :width="'100%'"
        :height="'100%'"
        :isMobile="isH5"
      ></pdfPreview>
      <!-- <wordPreview
        v-else-if="isWord(infoData.managementSystemFile.suffix)"
        :url="infoData.managementSystemFile.url"
      ></wordPreview>

      <pptxPreview
        v-else-if="isPPT(infoData.managementSystemFile.suffix)"
        style="width: 100%"
        :url="infoData?.managementSystemFile?.url"
      ></pptxPreview> -->
    </div>
    <div v-if="infoData?.attachments" class="toAnnex flex-box flex-ver" @click="toAnnex">
      <img src="@/assets/H5/institutional/annex.png" alt="" />
      <span>附件</span>
    </div>
  </div>
</template>

<script setup lang="ts">
import { h5ManagementSystemHomePageInfo } from "@/api/H5/institutional";
// import pptxPreview from "@/components/pptxPreview/index.vue";
import pdfPreview from "@/components/pdfPreview/index.vue";
// import wordPreview from "@/components/wordPreview/index.vue";
import { useRouter } from "vue-router";
import { useRoute } from "vue-router";
const isH5 = true;
const router = useRouter();
const route = useRoute();
const isPDF = (suffix: any) => {
  return [".pdf"].includes(suffix.toLowerCase());
};
// const isWord = (suffix: any) => {
//   return [".doc", ".docx"].includes(suffix.toLowerCase());
// };
// const isPPT = (suffix: any) => {
//   return [".ppt", ".pptx"].includes(suffix.toLowerCase());
// };
const annexUrl = route.query.url;
// const getFileExtension = (url: any) => {
//   const segments = url.split(".");
//   return segments.length > 1 ? segments.pop().toLowerCase() : "";
// };
// const isPPT = (url: any) => {
//   const extension = getFileExtension(url);
//   return extension === "pptx" || extension === "ppt";
// };
// const isWord = (url: any) => {
//   const extension = getFileExtension(url);
//   return extension === "doc" || extension === "docx";
// };
// const isPDF = (url: any) => {
//   const extension = getFileExtension(url);
//   return extension === "pdf";
// };

let infoData: any = reactive({
  managementSystemFile: {
    suffix: "",
    url: "",
    attachments: []
  }
});
const urlDemo = (url: any) => {
  let filename = url.substring(url.lastIndexOf("/") + 1);
  return filename.substring(filename.lastIndexOf(".") + 1);
};

const getInfo = async () => {
  if (annexUrl) {
    infoData.managementSystemFile.url = annexUrl;
    infoData.managementSystemFile.suffix = "." + urlDemo(annexUrl);
  } else {
    let res = await h5ManagementSystemHomePageInfo({ managementSystemId: route.query.managementSystemId });
    console.log(res.data.managementSystemFile.attachments);

    if (res.data.managementSystemFile.suffix == ".pdf") {
      infoData.managementSystemFile.url = res.data.managementSystemFile.url;
      infoData.managementSystemFile.suffix = res.data.managementSystemFile.suffix;
      infoData.attachments = res.data.managementSystemFile.attachments;
      console.log(infoData);
    }
    // else {
    //   window.open("https://view.officeapps.live.com/op/view.aspx?src=" + res.data.managementSystemFile.url)
    // }
  }
};
const toAnnex = async () => {
  router.push({ path: "/h5/institutional/annex", query: { managementSystemId: route.query.managementSystemId } });
};
onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
.h5-fileInfo {
  height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
  background: #fff;
  #pdf-render {
    height: 100%;
    width: 100%;
  }
  .file-ppt {
    // width: 100vw;
    height: 100vh;
  }
  .toAnnex {
    z-index: 999;
    position: fixed;
    bottom: 10%;
    right: 0%;
    width: 152px;
    height: 60px;
    background: #ffffff;
    box-shadow: 0px 2px 8px 0px rgba(0, 0, 0, 0.13);
    border-radius: 100px 0px 0px 100px;
    border: 1px solid $primary-default-color;
    img {
      margin-left: 34px;
      margin-right: 14px;
      height: 28px;
      width: 28px;
    }
    span {
      height: 28px;
      font-size: 28px;
      font-weight: 400;
      color: $primary-default-color;
      line-height: 28px;
    }
  }
}
</style>
