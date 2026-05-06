<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-11 15:15:55
 * @LastEditors: wlm 962157073@qq.com
 * @LastEditTime: 2025-06-16 15:25:01
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\commission\components\defaultComposition.vue
 * 
-->
<template>
  <div class="defalutColumnsOne pos-r">
    <!-- 根据 location顺序 -->
    <!-- 分为上下 -->
    <div @click="iframeShow = true" style="width: 800px; height: 300px">123223</div>
    <div class="layoutCompont_header fle-box" v-if="defaultComponent.length" style="display: none">
      <!--上 -->
      <div class="flex-box headerBox flex-direction-c">
        <!-- 分为 上下 1-5 -->
        <!-- location 123 row布局-->
        <div class="headerBox_top flex-box">
          <div
            :class="`location${headJ + 1}`"
            class="location"
            v-for="(headI, headJ) in defaultComponent!.slice(0, 5)"
            :key="headJ + 'hedaerLeft'"
          >
            <component :is="(LayoutComponents as any)[headI?.code]" v-if="headI?.code" />
          </div>
        </div>
        <!-- location 345 row布局 -->
        <!--  :style="{ height: bottomHeight }" -->
        <div class="headerBox_bottom flex-box">
          <div
            :class="`location${headJ + 6}`"
            class="location"
            v-for="(headI, headJ) in defaultComponent!.slice(5,7)"
            :key="headJ + 'hedaerLeft'"
          >
            <component :is="(LayoutComponents as any)[headI?.code]" v-if="headI?.code" :apps="headI?.apps" />
          </div>
        </div>
      </div>
    </div>
    <div class="scrollBar flx-center" v-else>
      <noData></noData>
    </div>
    <div @click="iframeShow = true">1</div>
    <iframe v-if="iframeShow" class="iframeAi" src="http://192.168.0.118:3300/" frameborder="0" />
  </div>
</template>

<script setup lang="ts">
import noData from "@/components/noData/index.vue";
import { ref, defineAsyncComponent } from "vue";
import { numberCode } from "./type";
import { storeToRefs } from "pinia";
import { useUserStore } from "@/store/modules/user";
import { myPortalInfo } from "@/api/index";
import { useDebounceFn } from "@vueuse/core";

// import { cloneDeep } from "lodash";
import type { Component } from "vue";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const defaultComponent = ref<any[]>([]);
const layoutData = ref();
// const apps = ref(); // 已选的应用
const LayoutComponents: Record<numberCode, Component> = {
  "20001": defineAsyncComponent(() => import("@/components/configComponent/chairman.vue")), //董事长动态
  "20002": defineAsyncComponent(() => import("@/components/CarouselModule/index.vue")), //新闻轮播
  "20010": defineAsyncComponent(() => import("@/components/configComponent/commission.vue")), // 待办
  "20005": defineAsyncComponent(() => import("@/components/configComponent/schedule.vue")), //日历
  "20003": defineAsyncComponent(() => import("@/components/configComponent/news.vue")), //新闻公告
  "20006": defineAsyncComponent(() => import("@/components/configComponent/notification.vue")), //文件通知
  "20011": defineAsyncComponent(() => import("@/components/configComponent/application.vue")), // 快捷应用
  "20012": defineAsyncComponent(() => import("@/views/workbench/commission/components/iconCenterTop.vue")), // 常用流程
  // "20013": defineAsyncComponent(() => import("@/views/workbench/commission/components/documentCenter.vue")), //文档中心
  "20004": defineAsyncComponent(() => import("@/views/workbench/commission/components/policy.vue")) //管理制度
};
const iframeShow = ref(false);
const getMyPortalInfo = async () => {
  let postData = {
    portalType: 102,
    staffId: userInfo.value.staffId
  };
  let res = await myPortalInfo(postData);
  if (res.code === 20000) {
    let newData: any[] = [];
    Array.from(new Array(7), (item: any, index: any) => {
      let flag = res.data?.layout.components.some((comI: any) => {
        return comI.location === index + 1;
      });
      if (!flag) {
        newData.push({ location: index + 1 });
      } else {
        let filterData = res.data?.layout.components.filter((filI: any) => filI.location === index + 1);
        newData.push(filterData[0]);
      }
    });
    defaultComponent.value = newData;
    layoutData.value = res.data;
    // console.log(defaultComponent.value, 123);
  }
};
// 默认高度 881
const bottomHeight = ref("280px");
const screenHeight = ref(0);
const listeningWindow = useDebounceFn(() => {
  screenHeight.value = document.documentElement.clientHeight; // 可见区域高度
  // console.log(screenHeight.value);
  if (screenHeight.value > 881) {
    bottomHeight.value = screenHeight.value - 591 + "px";
  } else {
    bottomHeight.value = "280px";
  }
}, 100);
window.addEventListener("resize", listeningWindow, false);
onMounted(() => {
  listeningWindow();
  getMyPortalInfo();
});
</script>

<style scoped lang="scss">
.defalutColumnsOne {
  width: 100%;
  height: 100%;
  display: flex;
  flex-wrap: wrap;
  .layoutCompont_header {
    height: 100%;
    width: 100%;
    margin-bottom: 10px;
    display: flex;
    .headerBox {
      width: 100%;
      flex: 1;
      .headerBox_top {
        height: calc(calc(100% / 3 * 2));
        min-height: 526px;
        flex-wrap: wrap;
        width: 100%;
      }
      .headerBox_bottom {
        overflow: hidden;
        height: calc(100% / 3);
        min-height: 280px;
        // height: 280px;
        margin-top: 10px;
      }
    }
    .location1,
    .location2 {
      width: calc(50% - 5px);
      // height: 258px;
      height: calc(50% - 5px);
    }
    .location1,
    .location3,
    .location4 {
      margin-right: 10px;
    }
    .location3,
    .location4 {
      width: calc(calc(calc(100% - 322px) / 2) - calc(20px / 3));
      // width: calc(calc(100% / 3) - calc(20px / 3));
      height: calc(50% - 5px);
      margin-top: 10px;
    }
    .location5 {
      width: calc(322px - calc(20px / 3));
      height: calc(50% - 5px);
      margin-top: 10px;
      min-width: calc(322px - calc(20px / 3));
    }
    // .location5,
    .location6,
    .location7 {
      width: calc(50% - 5px);
    }
    .location6 {
      margin-right: 10px;
    }
  }
}
.scrollBar {
  overflow: hidden;
  height: 100%;
  width: 100%;
}
.iframeAi {
  position: fixed;
  width: 1440px;
  height: 80%;
  left: 50%;
  top: 50%;
  transform: translate(-50%, -50%);
  z-index: 10000000;
}
</style>
