<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-16 10:56:36
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-09 11:21:42
 * @Description: 
 * @FilePath: \ztportal-web\src\views\home\index.vue
 * 
-->
<template>
  <div class="groupHome">
    <!-- 轮播组件 -->
    <!-- <transition name="el-fade-in">
      <el-carousel class="carousel">
        <el-carousel-item v-for="(item, index) in imgList" :key="index">
          <img :src="item.img" alt="" />
        </el-carousel-item>
      </el-carousel>
    </transition> -->
    <SwiperCarouse :swiperParams="swiperParams" :data="swiperData" :swiperOption="swiperOption"> </SwiperCarouse>
    <!-- Main -->
    <div class="groupMain">
      <!-- 新闻 -->
      <newsBulletin></newsBulletin>
      <presidentTrends></presidentTrends>
      <groupIntro></groupIntro>
    </div>
  </div>
</template>

<script setup lang="ts" name="groupHome">
import { reactive } from "vue";
import SwiperCarouse from "@/components/CarouselModule/index.vue";
let swiperParams = reactive({
  width: 1440,
  height: 320
});
let swiperData = reactive([{}, {}]);
let swiperOption = reactive({
  carouselSlotName: null
});
import newsBulletin from "./components/newsBulletin.vue";
import presidentTrends from "./components/presidentTrends.vue";
import { useUserStore } from "@/store/modules/user";

import groupIntro from "./components/groupIntro.vue";
import { myPortalInfo } from "@/api/index";
const userStore = useUserStore();
// const imgList = reactive([
//   { img: new URL("@/assets/login/banner1.png", import.meta.url).href },
//   { img: new URL("@/assets/login/banner2.png", import.meta.url).href }
// ]);
const getGroupList = async () => {
  let postData = {
    portalType: 101,
    staffId: userStore.userInfo.staffId
  };
  let data = await myPortalInfo(postData);
  if (data.code === 20000) {
    // console.log(data);
  }
};
onMounted(() => {
  getGroupList();
});
</script>

<style scoped lang="scss">
.groupHome {
  width: 1440px;
  margin: auto;
  padding: 10px 10px 20px 10px;
  // background: #f9f9f9;
  background: #f2f4f7;
  .groupMain {
    margin-top: 10px;
    width: 1420px;
  }
}
.carousel {
  width: 1420px;
  height: 300px;
  img {
    width: 100%;
    height: 100%;
    border-radius: 6px;
  }
}
</style>
