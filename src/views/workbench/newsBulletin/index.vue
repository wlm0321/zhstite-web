<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-08 11:14:23
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 14:24:22
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\newsBulletin\index.vue
 * 
-->
<template>
  <div class="newsBulletin">
    <!-- tabs标签页 -->
    <Tabs
      v-model:tabsMenuValue="tabsMenuValue"
      :tabsMenuList="tabsMenuList"
      :tabComponents="tabComponents"
      :type="tabType"
      @change-tab="changeTab"
    />
  </div>
</template>

<script setup lang="ts" name="newsBulletin">
import Tabs from "@/components/Tabs/index.vue";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
import { portalConfig } from "./type";
import { cloneDeep } from "lodash";
import { limitsOperator } from "@/utils";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { newsBulletinType } = storeToRefs(userStore);
const tabType: any = ref("");
let tabsMenuValue = ref("pressCenter");
const changeTab = () => {
  // 获取name
  getType();
};
if (newsBulletinType.value) {
  switch (newsBulletinType.value) {
    case 101:
      tabsMenuValue.value = "pressCenter";
      break;
    case 102:
      tabsMenuValue.value = "straightLine";
      break;
    case 103:
      tabsMenuValue.value = "transitionReview";
      break;
    case 104:
      tabsMenuValue.value = "publicAnnouncement";
      break;
    default:
      break;
  }
}

let type = ref();
const getType = () => {
  // 把name变成type
  if (tabsMenuValue.value === "pressCenter") {
    type.value = 101;
  } else if (tabsMenuValue.value === "straightLine") {
    type.value = 102;
  } else if (tabsMenuValue.value === "transitionReview") {
    type.value = 103;
  } else if (tabsMenuValue.value === "publicAnnouncement") {
    type.value = 104;
  }
  userStore.setUserState("newsBulletinType", type.value);
};

const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "新闻中心", name: "pressCenter", close: false, code: true },
      { title: "直击一线", name: "straightLine", close: false, code: true },
      { title: "转型评述", name: "transitionReview", close: false, code: true },
      { title: "公告公示", name: "publicAnnouncement", close: false, code: true }
    ])
  )
);
const tabComponents: Record<portalConfig, Component> = {
  pressCenter: defineAsyncComponent(() => import("@/views/workbench/newsBulletin/pressCenter.vue")),
  straightLine: defineAsyncComponent(() => import("@/views/workbench/newsBulletin/pressCenter.vue")),
  transitionReview: defineAsyncComponent(() => import("@/views/workbench/newsBulletin/pressCenter.vue")),
  publicAnnouncement: defineAsyncComponent(() => import("@/views/workbench/newsBulletin/pressCenter.vue"))
};
onMounted(() => {
  console.log("onMounted");
});
onActivated(() => {
  console.log("onActivated");
});
</script>

<style scoped lang="scss">
.newsBulletin {
  height: 100%;
  position: relative;
}
</style>
