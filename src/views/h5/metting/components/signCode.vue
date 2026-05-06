<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-07-10 10:07:27
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-31 15:06:45
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\metting\components\signCode.vue
 * 
-->
<template>
  <div class="signCode flex-box">
    <img :src="props.codeUrl" alt="" class="img" ref="poster" />
    <!-- <div ref="poster" class="trans_box" :style="{ width: imgSize + 'px', height: imgSize + 'px' }">
      <img :src="props.codeUrl" alt="" :style="{ width: imgSize + 'px', height: imgSize + 'px' }" />
    </div> -->
    <!-- <div class="signCode_table flex-box">
      <div
        v-for="(item, index) in postState.table.data"
        :key="index + 'data'"
        class="table_row flex-box"
        :class="index === tableSelectIndex ? 'chooseDown' : ''"
        @click="chooseSize(index)"
      >
        <div class="print_size">{{ item.print }}</div>
        <div class="screen_size">{{ item.screen }}</div>
      </div>
    </div> -->
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from "vue";
// import JSZip from "jszip";
// import FileSaver from "file-saver";
// import html2canvas from "html2canvas";
// import axios from "axios";
import { passSignCodeURL } from "@/utils/is";

// import { downloadRes } from "@/utils";

const props = defineProps({
  codeUrl: {
    // 原始图片路径
    type: String,
    default: () => {
      return "";
    }
  }
});
const tableSelectIndex = ref(1); //默认选择的尺寸
const imgSize = ref(0);
// 列表数据
const postState = reactive({
  table: {
    data: [
      { print: "打印尺寸", screen: "屏幕尺寸", size: 0 },
      { print: "15cm*15cm", screen: "430px*430px", size: 430 },
      { print: "30cm*30cm", screen: "860px*860px", size: 860 },
      { print: "50cm*50cm", screen: "1280px*1280px", size: 1280 }
    ]
  }
});
// const chooseSize = (index: number) => {
//   tableSelectIndex.value = !!index ? index : tableSelectIndex.value;
// };
// 绑定内容生成图片
const poster = ref();
// const posterimg = ref();
const downLoadUrl = () => {
  imgSize.value = postState.table.data[tableSelectIndex.value].size;
  nextTick(() => {
    passCode(props.codeUrl);
    // 使用xhr下载文件
    // const xhr = new XMLHttpRequest();
    // xhr.open("GET", props.codeUrl, true);
    // xhr.responseType = "blob";
    // xhr.onload = () => {
    //   // 下载之后生成文件url 模拟a标签点击下载
    //   FileSaver.saveAs(xhr.response, "xhr.png"); // 利用file-saver保存文件

    //   // const url = window.URL.createObjectURL(xhr.response);
    //   // const a = document.createElement("a");
    //   // a.href = url;
    //   // a.download = fileName;
    //   // a.click();
    //   // document.body.removeChild(a); // 下载完成后，从页面中移除a标签
    // };
    // });
    // fetch(props.codeUrl).then((res: any) => {
    //   console.log("res", res);
    //   const imageUrl = res.url;
    //   const a = document.createElement("a");
    //   a.href = imageUrl;
    //   a.download = `${imgSize.value}*${imgSize.value}.png`;
    //   a.target = "_self";
    //   a.click();

    //   // const link = document.createElement("a");
    //   // link.setAttribute("href", res.url);
    //   // link.setAttribute("download", `${imgSize.value}*${imgSize.value}.png`); // 自定义文件名
    //   // link.setAttribute("target", "_blank");
    //   // link.style.visibility = "hidden";
    //   // document.body.appendChild(link);
    //   // link.click();
    // });

    // html2canvas(poster.value, {
    //   backgroundColor: "#f5f5f5", //海报的背景颜色
    //   useCORS: true, // 允许跨域
    //   width: 330, //生成海报的w  默认是px
    //   height: 330 //生成海报的h 默认是px
    // }).then(async (res: any) => {
    //   // res其实就是我们所讲的res 的意思 返回报文的意思
    //   let baseImg = res.toDataURL("image/png");
    //   htmlAxios(baseImg);
    // });
    // downloadRes(props.codeUrl, `${imgSize.value}*${imgSize.value}.png`);
    // const link = document.createElement("a");
    // link.setAttribute("href", props.codeUrl);
    // link.setAttribute("download", `${imgSize.value}*${imgSize.value}.png`); // 自定义文件名
    // link.setAttribute("target", "_blank");
    // document.body.appendChild(link);
    // link.click();
  });
};
// const htmlAxios = (url: any) => {
//   axios({
//     url,
//     method: "GET",
//     responseType: "blob" // 重要！
//   }).then((response: any) => {
//     const blob = new Blob([response.data], { type: "application/octet-stream" });
//     FileSaver.saveAs(blob, "html2canvas.png"); // 利用file-saver保存文件
//   });
// };
const passCode = (item: any) => {
  passSignCodeURL(item);
};
defineExpose({ tableSelectIndex, downLoadUrl });
</script>

<style scoped lang="scss">
.signCode {
  width: 100%;
  overflow: hidden;
  position: relative;
  flex-direction: column;
  align-items: center;
  background: #fff;
  .trans_box {
    z-index: -1;
    position: absolute;
  }
  .img {
    width: 330px;
    height: 330px;
    box-shadow: 0px 6px 18px 0px rgba(0, 42, 87, 0.26);
    border-radius: 11px;
    margin-top: 20px;
    margin-bottom: 30px;
  }
  .signCode_table {
    width: 100%;
    margin-top: 20px;
    flex-direction: column;
    & > div:nth-child(2n) {
      background: #f6f6f6;
    }
    .table_row {
      height: 70px;
      & > div {
        width: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 28px;
        color: #666666;
      }
    }
    .chooseDown {
      background: #004a9a !important;
      & > div {
        color: #fff;
      }
    }
  }
}
</style>
