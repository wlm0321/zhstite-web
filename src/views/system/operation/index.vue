<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-05-10 10:53:22
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 14:23:39
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\operation\index.vue
 * 
-->
<template>
  <div class="operation">
    <!-- tabs标签页 -->
    <Tabs v-model:tabsMenuValue="tabsMenuValue" :tabsMenuList="tabsMenuList" :tabComponents="tabComponents" :type="tabType" />
  </div>
</template>

<script setup lang="ts">
// import { defineComponent ,reactive,ref} from "vue";
import Tabs from "@/components/Tabs/index.vue";
import { useTabsStore } from "@/store/modules/tabs";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { operationType } from "@/components/Tabs/type";
const tabsMenuValue = ref("carousel");
const userTabs = useTabsStore();
const tabType: any = ref("");

const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "轮播图", name: "carousel", close: false, code: "334898" },
      { title: "宣传语", name: "tagline", close: false, code: "334898" }
    ])
  )
);
const tabComponents: Record<operationType, Component> = {
  carousel: defineAsyncComponent(() => import("@/views/system/operation/carousel.vue")),
  tagline: defineAsyncComponent(() => import("@/views/system/operation/tagline.vue"))
};
onMounted(() => {
  tabsMenuValue.value = userTabs.system.operationValue;
});
onUnmounted(() => {
  userTabs.setSystemState("operationValue", "carousel");
});
</script>

<style scoped lang="scss">
.operation {
  height: 100%;
}
</style>
