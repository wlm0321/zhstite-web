<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-31 14:50:29
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\indexAsync.vue
 * 
-->
<template>
  <suspense>
    <template #default>
      <div class="default" v-if="reloadComponent">
        <transition
          appear
          name="fade-transform"
          enter-active-class="animate__animated animate__fadeIn"
          leave-active-class="animate__animated animate__fadeOut"
          mode="out-in"
        >
          <keep-alive :include="keepAliveName">
            <component :is="LayoutComponents[layout]" />
          </keep-alive>
        </transition>
      </div>
    </template>
    <template #fallback>
      <Loading />
    </template>
  </suspense>
</template>
<script setup lang="ts" name="layoutAsync">
import { defineAsyncComponent } from "vue";
import "animate.css";
import type { Component } from "vue";
import TencentCloudChat from "@tencentcloud/chat";
import { commonImGenSig } from "@/api/message/index";
import { useUserStore } from "@/store/modules/user";
import mittBus from "@/utils/mittBus";
import { LayoutType } from "@/store/interface";
import { useGlobalStore } from "@/store/modules/global";
import Loading from "@/components/Loading/index.vue";
import { storeToRefs } from "pinia";
import { useTheme } from "@/hooks/useTheme";
import { useRoute } from "vue-router";
import { tranvserveRouter } from "@/config/index";
// import { useRouter } from "vue-router";
// const router = useRouter();
const LayoutComponents: Record<LayoutType, Component> = {
  vertical: defineAsyncComponent(() => import("@/layout/LayoutVertical/index.vue")),
  classic: defineAsyncComponent(() => import("@/layout/LayoutClassic/index.vue")),
  transverse: defineAsyncComponent(() => import("@/layout/LayoutTransverse/index.vue")),
  columns: defineAsyncComponent(() => import("@/layout/LayoutColumns/index.vue"))
};
const globalStore = useGlobalStore();
const userStore = useUserStore();
const reloadComponent = ref(true);
// 全局样式 设置
//Pinia状态管理
// 使用 pinia 进行状态管理设置主题色，在页面加载时先判断本地是否已经设置主题色，如果没有就取默认值，如果有进行设置即可。
// 每次点击设置主题色进行颜色修改即可，pinia 结合storeToRefs也是响应式的，页面可以实时相应你所设置的主题色。
import { useKeepAliveStore } from "@/store/modules/keepAlive";
const keepAliveStore = useKeepAliveStore();
const { keepAliveName } = storeToRefs(keepAliveStore);
const { changePrimary } = useTheme();
const { primary, textPrimay, layout, toNextPath, fromPath } = storeToRefs(globalStore);
mittBus.on("anewRefresh", val => {
  globalStore.setGlobalState("isMainShow", val);
});
// im------
const options = reactive({
  SDKAppID: 1400231028,
  userSig: "",
  username: ""
});
let chat = TencentCloudChat.create(options);
const getCommonImGenSig = () => {
  commonImGenSig().then((res: any) => {
    options.userSig = res.data.userSig;
    options.username = res.data.username;
    let promise = chat.login({ userID: options.username, userSig: options.userSig });
    promise
      .then(function () {
        // console.log(imResponse.data); // 登录成功
      })
      .catch(function (imError: any) {
        console.warn("login error:", imError); // 登录失败的相关信息
      });
  });
};
chat.setLogLevel(3);
chat.on(TencentCloudChat.EVENT.MESSAGE_RECEIVED, function (event: any) {
  event.data.map((v: any) => {
    let jss = JSON.parse(v.payload);
    if (jss.type === 101) {
      userStore.readNum = Number(userStore.readNum) + 1;
    }
  });
  // 收到推送的单聊、群聊、群提示、群系统通知的新消息，可通过遍历 event.data 获取消息列表数据并渲染到页面
  // event.name - TencentCloudChat.EVENT.MESSAGE_RECEIVED
  // event.data - 存储 Message 对象的数组 - [Message]
});
// const reload: Function = inject("reload") as Function;
onMounted(() => {
  // 刷新 获取权限问题
  userStore.GetInfo();
  getCommonImGenSig();
  changePrimary(primary.value, textPrimay.value);
});
const route = useRoute();

watch(
  () => route.path,
  () => {
    if (tranvserveRouter.includes(fromPath.value) || tranvserveRouter.includes(toNextPath.value)) {
      // window.location.reload();
      // window.location.href = window.location.href;
      reloadComponent.value = false;
      setTimeout(() => {
        reloadComponent.value = true;
      }, 100);
    } else {
      mittBus.emit("anewRefresh", false);
      setTimeout(() => {
        mittBus.emit("anewRefresh", true);
        // tryHideFullScreenLoading();
      }, 100);
    }
  }
);
// watch(
//   () => layout.value,
//   (newVal, oldVal) => {
//     console.log(newVal, oldVal, toNextPath.value, " layout.value");
//     // if (newVal !== oldVal) {
//     //   setTimeout(() => {
//     router.push(toNextPath.value);
//     //   }, 100);
//     // }
//   }
// );
onUnmounted(() => {
  // console.log("destroy");
  chat.destroy();
});
</script>

<style scoped lang="scss">
.layout {
  min-width: 730px;
}
.default {
  width: 100vw;
  height: 100vh;
}
.animate__fadeOut {
  animation-duration: 0.2s;
}
.animate__fadeIn {
  animation-duration: 0.6s;
}
</style>
