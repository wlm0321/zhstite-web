<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-26 16:19:27
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Main\index.vue
 * 
-->
<template>
  <Maximize v-if="maximize" />
  <!-- <Tabs /> -->
  <!-- <ScaleBox :width="1920" bgc="transparent" :delay="100" height="1080" class="ScaleBox"> -->
  <el-main class="elMain_bk" v-if="isRouterShow">
    <router-view v-slot="{ Component, route }">
      <!-- appear初次添加动画   out-in: 当前元素先进行过渡，完成之后新元素过渡进入；-->
      <transition
        appear
        name="fade-transform"
        mode="out-in"
        enter-active-class="animate__animated animate__fadeIn"
        leave-active-class="animate__animated animate__fadeOut"
      >
        <keep-alive :include="keepAliveName">
          <component :is="Component" :key="route?.fullPath" v-if="isRouterShow" />
        </keep-alive>
      </transition>
    </router-view>
  </el-main>
  <!-- </ScaleBox> -->
</template>

<script setup lang="ts">
import "animate.css";
import { ref, onBeforeUnmount, watch } from "vue";
// import ScaleBox from "vue3-scale-box";
import { storeToRefs } from "pinia";
import { useDebounceFn } from "@vueuse/core";
import { useGlobalStore } from "@/store/modules/global";
import { useKeepAliveStore } from "@/store/modules/keepAlive";
import Maximize from "./components/Maximize.vue";
import { getKeepAliveRouterName } from "@/utils";
import { useAuthStore } from "@/store/modules/auth";
// import Tabs from "@/layout/components/Tabs/index.vue";
// import { useWindowSize } from "@vueuse/core";
import { useRoute } from "vue-router";
const $route = useRoute();
const globalStore = useGlobalStore();
const authStore = useAuthStore();
const { maximize, isCollapse, layout, isMainShow } = storeToRefs(globalStore);
const keepAliveStore = useKeepAliveStore();
const { keepAliveName } = storeToRefs(keepAliveStore);
keepAliveStore.setKeepAliveName(getKeepAliveRouterName(authStore?.flatMenuListGet, []));
// const { width } = useWindowSize();
//默认设计图尺寸
// 注入刷新页面方法
let isRouterShow = computed(() => {
  // console.log(route.name, keepAliveName.value, "isRouterShow");
  // 如果有缓存 不进行刷新
  let isKeepAlive = keepAliveName.value.some((item: any) => item === $route.name);
  if (!isKeepAlive) {
    return isMainShow.value;
  }
  return true;
});
const refreshCurrentPage = (val: boolean) => globalStore.setGlobalState("isMainShow", val);
provide("refresh", refreshCurrentPage);

// watch(
//   () => isMainShow.value,
//   (newVal, oldVal) => {
//     console.log(newVal, oldVal, "isRouterShow");
//     if (newVal !== oldVal) {
//       isRouterShow.value = isMainShow.value;
//     }
//   },
//   { immediate: false }
// );
// 监听当前页面是否最大化，动态添加 class
watch(
  () => maximize.value,
  () => {
    const app = document.getElementById("app") as HTMLElement;
    if (maximize.value) app.classList.add("main-maximize");
    else app.classList.remove("main-maximize");
  },
  { immediate: true }
);

// 监听布局变化，在 body 上添加相对应的 layout class
watch(
  () => layout.value,
  () => {
    const body = document.body as HTMLElement;
    body.setAttribute("class", layout.value);
  },
  { immediate: true }
);

// 监听窗口大小变化，折叠侧边栏
const screenWidth = ref(0);
const listeningWindow = useDebounceFn(() => {
  screenWidth.value = document.body.clientWidth;
  if (!isCollapse.value && screenWidth.value < 1200) globalStore.setGlobalState("isCollapse", true);
  if (isCollapse.value && screenWidth.value > 1200) globalStore.setGlobalState("isCollapse", false);
}, 100);
window.addEventListener("resize", listeningWindow, false);
onBeforeUnmount(() => {
  window.removeEventListener("resize", listeningWindow);
});
</script>

<style scoped lang="scss">
// .ScaleBox {
//   transform: scale(var(--scale)) translate(0, 0) !important;
//   top: 0 !important;
//   left: 0 !important;
// }
.el-main {
  box-sizing: border-box;
  padding: 0;
  width: 100%;
  overflow: scroll;
  background: #f2f4f7;

  // background-color: var(--el-bg-color-page);
  // background-color: #f9f9f9;
  :deep(.t_layout_page_item) {
    // margin: 0;
    margin-bottom: 8px;
  }
}

.el-main::-webkit-scrollbar {
  display: none;
}

.el-footer {
  height: auto;
  padding: 0;
}

:deep(.t_layout_page) {
  padding: 0;

  .t_layout_page_item {
    margin: 0;
  }

  .el-table__header tr th {
    background: #f0f0f0;
  }
}

:deep(.defaultTTable) {
  .t_layout_page_item {
    margin-bottom: 8px;
    padding: 20px;
  }
}
.animate__fadeOut {
  animation-duration: 0.2s;
}
.animate__fadeIn {
  animation-duration: 0.6s;
}
</style>
