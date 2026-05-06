<template>
  <div class="h5-institutionalAnnex">
    <div class="annexList">
      <div class="annex-item flex-box flex-ver-v" v-for="(item, index) in annexList.value" :key="index" @click="goAnnex(item)">
        <img v-if="isWordFile(item.suffix)" src="@/assets/H5/institutional/WORD.png" />
        <img v-else-if="isPPTFile(item.suffix)" src="@/assets/H5/institutional/PPT.png" />
        <img v-if="isPDFFile(item.suffix)" src="@/assets/H5/institutional/PDF.png" />
        <div class="name">{{ truncateFileName(item.name, 40) + item.suffix }}</div>
      </div>
    </div>
    <div class="back flex-box flex-ver-h">
      <van-button class="button flex-box flex-ver" @click="back" round>
        <span>返回</span>
      </van-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { h5ManagementSystemHomePageInfo } from "@/api/H5/institutional";
import { showToast } from "vant";
import { useRoute } from "vue-router";
import { useRouter } from "vue-router";
const router = useRouter();
const route = useRoute();

const isWordFile = (suffix: any) => {
  // 判断文件后缀是否为Word
  return [".doc", ".docx"].includes(suffix.toLowerCase());
};
const isPPTFile = (suffix: any) => {
  // 判断文件后缀是否为PPT
  return [".ppt", ".pptx"].includes(suffix.toLowerCase());
};
const isPDFFile = (suffix: any) => {
  // 判断文件后缀是否为PDF
  return [".pdf"].includes(suffix.toLowerCase());
};
const truncateFileName = (fileName: any, maxLength: any) => {
  if (fileName.length <= maxLength) {
    return fileName;
  } else {
    return fileName.slice(0, maxLength - 3) + "...";
  }
};

const annexList: any = reactive([]);
const getList = async () => {
  let res = await h5ManagementSystemHomePageInfo({ managementSystemId: route.query.managementSystemId });
  annexList.value = res.data.managementSystemFile.attachments;
  console.log(annexList.value);
};
const back = () => {
  router.go(-1);
};
const goAnnex = (a: any) => {
  if (a.suffix == ".pdf") {
    router.push({ path: "/h5/institutional/fileInfo", query: { url: a.url } });
  } else if (a.suffix == ".pptx" || a.suffix == ".ppt") {
    showToast("暂不支持预览该类型，请更换电脑端查看");
  } else {
    // window.open("https://view.officeapps.live.com/op/embed.aspx?src=" + a.url);
    window.open("https://view.officeapps.live.com/op/embed.aspx?src=" + encodeURIComponent(a.url) + "&wdStartOn=1");
    // window.open("https://view.officeapps.live.com/op/view.aspx?src=" + a.url);
  }
};
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
.h5-institutionalAnnex {
  height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
  background: #fff;
  .annexList {
    height: 100%;
    width: 100%;
    padding: 30px;
    .annex-item {
      margin-top: 10px;
      height: 120px;
      border: #f2f2f2 soild 1px;
      img {
        margin-right: 20px;
        height: 80px;
        width: 80px;
      }
      .name {
        font-size: 30px;
        font-weight: 400;
        color: #333333;
        line-height: 38px;
      }
    }
  }
  .back {
    margin-top: auto;
    margin-bottom: 70px;
    .button {
      width: 590px;
      height: 106px;
      background: #fff;
      border: #2e65df solid 1px;
      span {
        height: 50px;
        font-size: 36px;
        font-weight: 500;
        color: #2e65df;
        line-height: 50px;
      }
    }
  }
}
</style>
