<template>
  <div class="pdfPreview flex-box flex-direction-c" :class="$props.isMobile === true ? 'h5iew' : ''">
    <el-watermark class="con" style="flex: 1" :content="config.content" :font="config.font">
      <canvas id="pdf-render" :class="$props.isMobile === true ? 'w100h100' : ''"></canvas>
    </el-watermark>
    <div :class="$props.isMobile === true ? '' : 'hidden'" class="page-controls flex-box flex-ver flex1">
      <el-button class="mr10" @click="previousPage" :disabled="data.currentPage <= 1">上一页</el-button>
      <span class="mr10">{{ data.currentPage }} / {{ data.totalPages }}</span>
      <el-button class="mr10" @click="nextPage" :disabled="data.currentPage >= data.totalPages">下一页</el-button>
      <!-- <div class="zoom-controls">
        <el-button @click="zoomOut" :disabled="data.zoomLevel <= 0.1">缩小</el-button>
        <el-button @click="zoomIn" :disabled="data.zoomLevel >= 3">放大</el-button>
      </div> -->
    </div>
    <!-- <div class="page-controls flex-box flex-ver" :class="$props.isMobile === true ? 'hidden' : ''">
      <el-button class="mr10" @click="previousPage" :disabled="data.currentPage <= 1">上一页</el-button>
      <span class="mr10">{{ data.currentPage }} / {{ data.totalPages }}</span>
      <el-button class="mr10" @click="nextPage" :disabled="data.currentPage >= data.totalPages">下一页</el-button>
      <div class="zoom-controls">
        <el-button @click="zoomOut" :disabled="data.zoomLevel <= 0.1">缩小</el-button>
        <el-button @click="zoomIn" :disabled="data.zoomLevel >= 3">放大</el-button>
      </div>
    </div> -->
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from "vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const emit = defineEmits(["data"]);
const data = reactive({
  currentPage: 1,
  totalPages: 0,
  zoomLevel: 1.8
});
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const props = withDefaults(defineProps<{ url: string; height: string; width: string; isMobile: any }>(), {
  url: "",
  height: "100%",
  width: "100%",
  isMobile: ""
});
let pdfDoc: any = null;
const getPdf = async () => {
  let pdfjs = await import("pdfjs-dist/build/pdf");
  let pdfjsWorker = await import("pdfjs-dist/build/pdf.worker.entry");
  pdfjs.GlobalWorkerOptions.workerSrc = pdfjsWorker;
  let url = ref(props.url);

  // pdfjs.getDocument(url.value).promise.then((doc: any) => {
  //   pdfDoc = doc;
  //   getPdfPage(1);
  // });
  pdfjs.getDocument(url.value).promise.then((doc: any) => {
    pdfDoc = doc;
    data.totalPages = pdfDoc.numPages;
    getPdfPage(data.currentPage);
  });
  emit("data", data);
};
let renderTask: any = null; // 添加一个变量用于跟踪渲染任务

const getPdfPage = (number: number) => {
  pdfDoc.getPage(number).then((page: any) => {
    const viewport = page.getViewport();
    viewport.dpi = 300; // 将默认的 DPI 从 72 提高到 300
    const canvas: any = document.getElementById("pdf-render");
    const context = canvas.getContext("2d");
    context.imageSmoothingQuality = "high"; // 设置为高质量的图像平滑

    // 启用抗锯齿
    context.imageSmoothingEnabled = true;
    context.mozImageSmoothingEnabled = true;
    context.webkitImageSmoothingEnabled = true;

    canvas.width = viewport.viewBox[2];
    canvas.height = viewport.viewBox[3];
    viewport.width = viewport.viewBox[2];
    viewport.height = viewport.viewBox[3];
    const scaledWidth = viewport.viewBox[2] * data.zoomLevel;
    const scaledHeight = viewport.viewBox[3] * data.zoomLevel;
    canvas.width = scaledWidth;
    canvas.height = scaledHeight;
    const offsetX = (canvas.width - scaledWidth) / 2;
    const offsetY = (canvas.height - scaledHeight) / 2;
    viewport.width = scaledWidth;
    viewport.height = scaledHeight;
    viewport.offsetX = offsetX;
    viewport.offsetY = offsetY;
    // 检查之前的渲染任务是否存在，如果存在则取消
    if (renderTask && typeof renderTask.cancel === "function") {
      renderTask.cancel();
    }

    let renderContext = {
      canvasContext: context,
      viewport: viewport,
      transform: [data.zoomLevel, 0, 0, -data.zoomLevel, offsetX, canvas.height - offsetY]
    };

    // 进行渲染，并保存渲染任务
    renderTask = page.render(renderContext);

    // 在渲染任务完成后将任务变量重置为 null
    renderTask.promise.then(() => {
      renderTask = null;
    });
  });
};
const nextPage = () => {
  if (data.currentPage < data.totalPages) {
    data.currentPage += 1;
    getPdfPage(data.currentPage);
    emit("data", data);
  }
};

const previousPage = () => {
  if (data.currentPage > 1) {
    data.currentPage -= 1;
    getPdfPage(data.currentPage);
    emit("data", data);
  }
};

const zoomIn = () => {
  if (data.zoomLevel < 3) {
    data.zoomLevel += 0.2;
    getPdfPage(data.currentPage);
  }
};

const zoomOut = () => {
  if (data.zoomLevel > 1.8) {
    data.zoomLevel -= 0.2;
    getPdfPage(data.currentPage);
  }
};

// const handleZoom = (event: WheelEvent) => {
//   event.preventDefault();
//   if (event.deltaY < 0) {
//     zoomIn();
//   } else {
//     zoomOut();
//   }
// };

defineExpose({
  nextPage,
  previousPage,
  zoomIn,
  zoomOut
});
onMounted(() => {
  getPdf();
});
</script>

<style scope lang="scss">
.hidden {
  display: none !important;
}
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}

.pdfPreview {
  position: relative;
  height: 100%;
  -webkit-font-smoothing: antialiased;
  // width: 100%;
  .page-controls {
    overflow-y: auto;
    margin-top: 10px;
    margin-bottom: 10px;
  }
}

.pdf-preview canvas {
  height: 100% !important;
}
.h5View {
  width: 100%;
}
#pdf-render {
  width: 100%;
  overflow-y: auto;
}
.w100h100 {
}
</style>
