<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-18 14:52:20
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-10 10:00:56
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\h5IndexAsync.vue
 * 
-->
<template>
  <suspense>
    <el-container class="h5Layout">
      <el-main class="elMain_bk" v-if="isRouterShow">
        <router-view v-slot="{ Component, route }">
          <!-- appear初次添加动画   out-in: 当前元素先进行过渡，完成之后新元素过渡进入；-->
          <transition appear name="fade-transform" mode="out-in">
            <keep-alive :include="keepAliveName">
              <component :is="Component" :key="route?.fullPath" v-if="isRouterShow" />
            </keep-alive>
          </transition>
        </router-view>
      </el-main>
    </el-container>
  </suspense>
</template>
<script setup lang="ts" name="h5LayoutAsync">
import { useKeepAliveStore } from "@/store/modules/keepAlive";
import { setRem, addRem, reduceRem, clearRem } from "@/utils/rem";
import { useAuthStore } from "@/store/modules/auth";
import { ROUTER_H5_LIST } from "@/config";
import { useRoute } from "vue-router";
import { getKeepAliveRouterName } from "@/utils";
import { finishActivity } from "@/utils/is";
// 注入刷新页面方法
const authStore = useAuthStore();
const keepAliveStore = useKeepAliveStore();
const { keepAliveName } = storeToRefs(keepAliveStore);
keepAliveStore.setKeepAliveName(getKeepAliveRouterName(authStore.flatMenuListGet, []));
const isRouterShow = ref(true);
const Useroute = useRoute();
window.addSizeRem = function () {
  addRem();
};
window.reduceRem = function () {
  reduceRem();
};
const routerChange = (val: string) => {
  // h5白名单 跟app 无关联 不走方法
  if (!ROUTER_H5_LIST.includes(val)) {
    if (val.includes("info")) {
      //详情页面 h5调用 客户端方法showFontSize  打开字体
      finishActivity({ show: true });
    } else {
      finishActivity({ show: false });
      clearRem();
    }
  }
};
document.body.addEventListener(
  "touchmove",
  function (e: any) {
    if (e._isScroller) return;
    // 阻止默认事件
    e.preventDefault();
  },
  {
    passive: false
  }
);
onMounted(() => {
  setRem();
});
watch(
  () => Useroute.path,
  (newVal: string) => {
    routerChange(newVal);
  },
  { immediate: true }
);
</script>
<style scoped lang="scss">
.h5Layout {
  width: 100%;
  height: 100vh;
  display: flex;
  flex-direction: column;
  background: #fff;
  :deep(.popup_header) {
    height: 1rem;
    line-height: 1rem;
    position: absolute;
    text-align: center;
    width: 200px;
    margin-right: -100px;
    top: var(--van-popup-close-icon-margin);
    right: 50%;
  }
  :deep(.van-field__label--required::before) {
    display: none;
  }
  :deep(.van-field__label--required::after) {
    margin-left: 2px;
    color: var(--van-field-required-mark-color);
    content: "*";
  }
}

.el-main {
  box-sizing: border-box;
  padding: 0;
  height: 100%;
  width: 100%;
  overflow: scroll;
}

.el-main::-webkit-scrollbar {
  display: none;
}
:deep(.van-field__error-message) {
  line-height: var(--van-field-error-message-font-size);
}
:deep(.van-tabs__line) {
  width: 50px;
}
:deep(.van-search) {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 10px 30px;
  width: 100%;
  height: 100px;
  background: #ffffff;
  span {
    height: 32px;
    line-height: 32px;
    font-size: 32px;
  }
  // --van-search-input-height: 30px;
  // --van-search-label-font-size: 30px;
  .van-search__content {
    padding: 0 30px;
    border-radius: 40px;
    height: 80px;
    width: 100%;
    display: flex;
    align-items: center;
    .van-search__field {
      height: 80px;
      display: flex;
      justify-content: flex-start;
      align-items: center;
      .van-field__left-icon {
        width: 32px;
        height: 32px;
        display: flex;
        align-items: center;
      }
      .van-icon-search {
        font-size: 40px;
      }
      .van-field__value {
        width: 100%;
        font-size: 34px;
        display: flex;
        align-items: center;
      }
      .van-field__body {
        width: 100%;
      }
    }
  }
  .van-field__control {
    font-size: 30px;
  }
  .van-field__left-icon {
    margin-right: 20px;
  }
  .van-badge__wrapper van-icon van-icon-search {
    font-size: 32px;
    height: 32px;
  }
}
.default {
  width: 100vw;
  height: 100vh;
}
</style>
