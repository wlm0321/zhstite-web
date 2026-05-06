<template>
  <div class="h5-fileMessageAnnex">
    <div class="annexList">
      <div
        class="annex-item flex-box flex-ver-v flex-between"
        v-for="(item, index) in annexList.value"
        :key="index"
        @click="goAnnex(item)"
      >
        <div class="item-left flex-box flex-ver-v">
          <img v-if="isWordFile(item.suffix)" src="@/assets/H5/institutional/WORD.png" />
          <img v-else-if="isPPTFile(item.suffix)" src="@/assets/H5/institutional/PPT.png" />
          <img v-if="isPDFFile(item.suffix)" src="@/assets/H5/institutional/PDF.png" />
          <img v-if="isExcelFile(item.suffix)" src="@/assets/H5/institutional/EXCEL.png" />
          <img v-if="isPic(item.suffix)" :src="item.url" />
          <div class="name">{{ truncateFileName(item.name, 30) + item.suffix }}</div>
        </div>
        <div class="item-right">
          <span @click.stop="download(item)">下载</span>
        </div>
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
// import mammoth from "mammoth";
import { passDownloadURL } from "@/utils/is";
import { h5FileNoticeInfo } from "@/api/H5/file";
import { showToast } from "vant";
import { onMounted } from "vue";
import { useRoute, useRouter } from "vue-router";

const router = useRouter();
const route = useRoute();
// const convertToDocx = (event: any) => {
//   const file = event.target.files[0];
//   console.log(file);
//   const reader = new FileReader();
//   reader.onload = (e: any) => {
//     const arrayBuffer = e.target.result;
//     mammoth
//       .convertToHtml({ arrayBuffer: arrayBuffer })
//       .then(result => {
//         const docx = result.value; // 转换后的HTML内容
//         // 接下来你可以处理这个HTML，例如将其插入到一个DOM元素中显示，或者进一步转换成.docx文件
//         console.log(docx);
//       })
//       .catch(err => console.error(err));
//   };
//   console.log(file);
//   reader.readAsArrayBuffer(file);
// };
const isWordFile = (suffix: any) => {
  // 判断文件后缀是否为Word
  return [".doc", ".docx"].includes(suffix.toLowerCase());
};
const isPPTFile = (suffix: any) => {
  // 判断文件后缀是否为PPT
  return [".ppt", ".pptx"].includes(suffix.toLowerCase());
};
const isExcelFile = (suffix: any) => {
  // 判断文件后缀是否为excel
  return [".xls", ".xlsx"].includes(suffix.toLowerCase());
};
const isPDFFile = (suffix: any) => {
  // 判断文件后缀是否为PDF
  return [".pdf"].includes(suffix.toLowerCase());
};
const isPic = (suffix: any) => {
  return [".jpg", ".png"].includes(suffix.toLowerCase());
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
  let res = await h5FileNoticeInfo({ fileNoticeId: route.query.fileNoticeId });
  if (res.code === 20000) {
    annexList.value = res.data?.file;
  }
};
const back = () => {
  router.go(-1);
};
const goAnnex = (item: any) => {
  if (item.suffix == ".pdf") {
    router.push({ path: "/h5/fileMessage/annexInfo", query: { url: item.url, suffix: item.suffix } });
  } else if (item.suffix == ".pptx" || item.suffix == ".ppt") {
    showToast("暂不支持预览该类型，请更换电脑端查看");
  } else if (item.suffix == ".png" || item.suffix == ".jpg") {
    router.push({ path: "/h5/fileMessage/annexInfo", query: { url: item.url, suffix: item.suffix } });
  } else if (item.suffix == ".docx") {
    router.push({ path: "/h5/fileMessage/annexInfo", query: { url: item.url, suffix: item.suffix } });
  } else {
    window.open("https://view.officeapps.live.com/op/embed.aspx?src=" + encodeURIComponent(item.url) + "&wdStartOn=1");
    // window.open("https://view.officeapps.live.com/op/view.aspx?src=" + encodeURIComponent(item.url)); 旧
    // window.open("http://www.pfile.com.cn/api/profile/onlinePreview?url=" + encodeURIComponent(item.url));
  }
};
const download = (item: any) => {
  passDownloadURL(item.url);
};
// const downloadFile = (url: any, name: any) => {
//   let fileUrl = url;
//   let fileName = name;

//   fetch(fileUrl)
//     .then(res => res.blob())
//     .then(blob => {
//       const url = window.URL.createObjectURL(blob);
//       const a = document.createElement("a");
//       a.href = url;
//       a.download = fileName;
//       document.body.appendChild(a);
//       a.click();
//       window.URL.revokeObjectURL(url);
//       document.body.removeChild(a);
//     });
// };
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
.h5-fileMessageAnnex {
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
      .item-left {
        width: 85%;
      }
      .item-right {
        span {
          font-size: 30px;
          color: #2e65df;
          line-height: 30px;
        }
      }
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
