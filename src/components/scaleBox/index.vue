<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-25 08:59:28
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-03 15:00:29
 * @Description: 
 * @FilePath: \ztportal-web\src\components\scaleBox\index.vue
 * 
-->

<template>
  <div
    class="ScaleBox"
    :style="{
      width: '100%',
      height: '100%'
    }"
  >
    <slot></slot>
  </div>
</template>

<script setup lang="ts">
import { onMounted, onUnmounted, reactive } from "vue";
import { debounce } from "@/utils/scale";
// import mittBus from "@/utils/mittBus";
import { detectZoom, calculateNum } from "@/utils";
let scale = reactive({
  w: 1,
  h: 1
});
// import { useRoute } from "vue-router";
// const route = useRoute();

const height = ref(0);
const width = ref(0);

const defaultWidth = window.innerWidth; // 初始默认宽度  窗口的外部高度，包括所有界面元素（如工具栏/滚动条）不可变
const defaultHeight = window.innerHeight; // 初始默认高度 不可变

// let windowWidth = ref(window.innerWidth);
// let windowHeight = ref(window.innerHeight);
let getScale = () => {
  let w = window.innerWidth / defaultWidth;
  let h = window.innerHeight / defaultHeight;
  let zoom = detectZoom(); //浏览器 放大缩小
  let zoomRatio = calculateNum(zoom / 100);
  if (zoomRatio > 1 || zoomRatio < 1) {
    w = 1;
    h = 1;
    if (zoomRatio < 1) {
      // width.value = window.innerWidth / zoomRatio; // 宽度 = 实际缩小 放大后的宽度
      // height.value = window.innerHeight / zoomRatio;
    } else {
      // width.value = window.innerWidth * zoomRatio; // 宽度 = 实际缩小 放大后的宽度
      // height.value = window.innerHeight * zoomRatio;
    }
  } else {
    // console.log(w, h);
    if (zoomRatio === 1) {
      // 防止 默认初始值不是正常值 100%
      w = 1;
      h = 1;
      width.value = window.innerWidth;
      height.value = window.innerHeight;
    }
    if (w < 1) {
      width.value = window.innerWidth / w;
    }
    if (h < 1) {
      height.value = window.innerHeight / h;
    }
  }
  if (window.innerWidth <= 800 || window.innerHeight <= 600) {
    let scale = w < h ? w : h;
    return [scale, scale];
  }

  if (w >= 1) {
    // w = 1;
    // width.value = windowWidth.value;
  }
  scale.h = h;
  scale.w = w;
  return [h, w];
};
let setScale = () => {
  // 缩放比
  if (getScale()) {
    scale.h = getScale()[0];
    scale.w = getScale()[1];
  }
  // scale.w = getScale()[1];
  // console.log(scale.w);
};
let reCalc = debounce(setScale, 300);
// 获取屏幕尺寸
const getWindowResize = function () {
  width.value = window.innerWidth;
  height.value = window.innerHeight;
};
onMounted(() => {
  getWindowResize();
  setScale();
  window.addEventListener("resize", reCalc);
});
onUnmounted(() => {
  window.removeEventListener("resize", reCalc);
});
</script>

<style lang="scss" scoped>
.ScaleBox {
  width: 100vw;
  position: absolute;
  transform: scale(v-bind("scale.w")) translate(0, 0);
  display: flex;
  flex-direction: column;
  transform-origin: top left;
  left: 0;
  top: 0;
  transition: 0.2s;
  z-index: 999;
}
</style>
