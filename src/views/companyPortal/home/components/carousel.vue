<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-11 17:12:28
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-12 09:52:26
 * @Description: 
 * @FilePath: \ztportal-web\src\views\companyPortal\home\components\carousel.vue
 * 
-->
<template>
  <div class="carousel">
    <!-- 轮播组件 -->
    <SwiperCarouse :swiperParams="swiperParams"> </SwiperCarouse>
  </div>
</template>

<script setup lang="ts">
import { reactive } from "vue";
import SwiperCarouse from "@/components/CarouselModule/index.vue";

let swiperParams = reactive({
  width: 620,
  height: 248
});
// let swiperData = reactive([{}, {}]);
// let swiperOption = reactive({
//   carouselSlotName: null
// });
</script>

<style scoped lang="scss">
.carousel {
  width: 100%;
  height: 100%;
}
</style>
