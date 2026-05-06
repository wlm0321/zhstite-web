<template>
  <div ref="pdfRef" class="pdf flex-box flex-ver"></div>
</template>

<script setup lang="ts" name="pdfWork">
import { ref, onMounted } from "vue";
import { useUserStore } from "@/store/modules/user";
import * as PDFJS from "pdfjs-dist/build/pdf";
import "pdfjs-dist/web/pdf_viewer.css";
import { ElLoading } from "element-plus";
PDFJS.GlobalWorkerOptions.workerSrc = "../../../node_modules/pdfjs-dist/build/pdf.worker.min.js";
// const { proxy } = getCurrentInstance() as any;
// const $ElLoading = proxy.$ElLoading;
// interface pdfType {
//   url: string;
//   webText: string;
// }
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const watermarkText = `${userInfo.value.name} 中天控股`; // 自定义的水印文本
const props = withDefaults(defineProps<Partial<{ url: string }>>(), {
  url: "",
  webtext: ""
});
// 设置pdf.worker.js文件的引入地址
// PDFJS.GlobalWorkerOptions.workerSrc = pdfjsWorker;

const pdfRef: any = ref(null); //渲染pdf的div

let pages: any = ref(0);
onMounted(() => {
  // 获取文件链接传参
  getDocx();
});
// const watermarkPoint = [
//   [40, -136],
//   [40, -136],
//   [120, -66],
//   [-120, 66],
//   [120, -66],
//   [120, 66]
// ]; // 水印坐标
//docx和pdf文档 在线预览功能
const getDocx = async () => {
  const loading = ElLoading.service({
    lock: true,
    background: "rgba(255, 255, 255, 0.4)"
  });
  PDFJS.getDocument({
    url: props.url,
    // url: "https://test-bucket.zhihanyun.com/portal/1704870192839_中天集团制度文件中天集团制度文件.pdf",
    cMapUrl: "https://unpkg.com/pdfjs-dist@2.0.943/cmaps/", // 显示pdf文件的水印
    cMapPacked: true
  }).promise.then((pdfDoc: any) => {
    pages.value = pdfDoc.numPages; // pdf的总页数
    renderPage(pdfDoc);
    loading.close();
  });
};
// 渲染PDF文件
const renderPage = async (pdfDoc: any) => {
  for (let i = 1; i <= pages.value; i++) {
    const page = await pdfDoc.getPage(i);
    // let viewport = page.getViewport({ scale: 1 });
    let viewport = page.getViewport(1);

    let divPage = window.document.createElement("div");
    // 使用canvas渲染
    let canvas = divPage.appendChild(window.document.createElement("canvas"));
    divPage.className = "page";
    pdfRef.value.appendChild(divPage);
    const pixelRatio = 1;
    canvas.width = viewport.width * pixelRatio;
    canvas.height = viewport.height * pixelRatio;
    canvas.style.width = viewport.width + "px";
    canvas.style.height = viewport.height + "px";
    canvas.style.maxWidth = "100%";
    let ctx: any = canvas.getContext("2d");
    let renderContext = {
      canvasContext: ctx,
      viewport: viewport,
      transform: [pixelRatio, 0, 0, pixelRatio, 0, 0]
    };
    await page.render(renderContext).promise.then(() => {
      let pattern = ctx.createPattern(initWatermark(page), "repeat");
      ctx.rect(0, 0, canvas.width, canvas.height);
      ctx.fillStyle = pattern;
      ctx.fill();
    }); // 一页一页的渲染
    divPage.className = "page complete";
  }
};
const initWatermark = (page: any) => {
  let canvas = document.createElement("canvas");
  let viewport = page.getViewport({ scale: 1 });
  const pixelRatio = 1;
  canvas.width = viewport.width * pixelRatio;
  canvas.height = viewport.height * pixelRatio;
  let ctx: any = canvas.getContext("2d");
  const devicePixelRatio = window.devicePixelRatio || 1;
  // 设置字体大小
  const fontSize = 12 * devicePixelRatio;
  const font = fontSize + "px serif";
  // 获取文字宽度
  ctx.font = font;
  const { width } = ctx.measureText(watermarkText);
  const canvasSize = Math.max(100, width) + 20 * devicePixelRatio;
  canvas.width = canvasSize;
  canvas.height = canvasSize;
  ctx.translate(canvas.width / 2, canvas.height / 2);
  // 旋转 45 度让文字变倾斜
  ctx.rotate((Math.PI / 180) * -25);
  ctx.fillStyle = "rgba(51, 51, 51, 0.08)";
  ctx.font = font;
  ctx.textAlign = "center";
  ctx.textBaseline = "middle";
  // 将文字画出来
  ctx.fillText(watermarkText, 0, 0);
  return canvas;
};
</script>

<style scoped lang="scss">
.pdf {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  .page {
    width: 100%;
    height: 100%;
  }
}
</style>
