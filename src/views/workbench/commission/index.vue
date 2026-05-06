<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-12 17:50:28
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-13 11:10:09
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\commission\index.vue
 * 
-->
<template>
  <div class="commission">
    <transition
      appear
      name="fade-commission"
      enter-active-class="animate__animated animate__fadeInLeft"
      leave-active-class="animate__animated animate__fadeOutLeft"
      mode="out-in"
    >
      <component :is="companyComponents[layout]" :layoutLlist="layoutLlist"></component>
    </transition>
  </div>
</template>

<script setup lang="ts">
import "animate.css";
import { companyPortalConfig } from "./components/type";
import { myPortalInfo } from "@/api/index";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();

let layout = ref("");
const companyComponents: companyPortalConfig = {
  defaultComposition: defineAsyncComponent(() => import("@/views/workbench/commission/components/defaultComposition.vue")) //默认选择的布局
};
const layoutLlist = ref([]);

const getGroupList = async () => {
  let postData = {
    portalType: 102,
    staffId: userStore.userInfo.staffId
  };
  let data = await myPortalInfo(postData);
  if (data.code === 20000) {
    layoutLlist.value = data.data.layout.components;
    switch (data.data.layoutType) {
      case 102:
        layout.value = "defaultComposition";
        break;
      default:
        break;
    }
  }
};
onMounted(() => {
  getGroupList();
});
</script>

<style scoped lang="scss">
.commission {
  height: 100%;
  box-sizing: border-box;
}
</style>
