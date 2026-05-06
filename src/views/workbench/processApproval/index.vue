<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-08 11:14:23
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-09 17:11:29
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\processApproval\index.vue
 * 
-->
<template>
  <div class="processApproval">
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
<script setup lang="ts">
import Tabs from "@/components/Tabs/index.vue";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
import { portalConfig } from "./type";
import { cloneDeep } from "lodash";
import { limitsOperator } from "@/utils";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { flowType } = storeToRefs(userStore);
const tabType: any = ref("");
let tabsMenuValue = ref("launch");
const changeTab = () => {
  // 获取name
  getType();
  console.log(flowType.value, 11);
};
if (flowType.value) {
  switch (flowType.value) {
    case 101:
      tabsMenuValue.value = "launch";
      break;
    case 102:
      tabsMenuValue.value = "pending";
      break;
    case 103:
      tabsMenuValue.value = "completed";
      break;
    default:
      break;
  }
}

let type = ref();
const getType = () => {
  // 把name变成type
  if (tabsMenuValue.value === "launch") {
    type.value = 101;
  } else if (tabsMenuValue.value === "pending") {
    type.value = 102;
  } else if (tabsMenuValue.value === "completed") {
    type.value = 103;
  } else if (tabsMenuValue.value === "monitor") {
    type.value = 104;
  } else if (tabsMenuValue.value === "agent") {
    type.value = 105;
  }
  userStore.setUserState("flowType", type.value);
};

const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "发起流程", name: "launch", close: false, code: true },
      { title: "流程待办", name: "pending", close: false, code: true },
      { title: "流程已办", name: "completed", close: false, code: true },
      { title: "流程监控", name: "monitor", close: false, code: "701264" },
      { title: "流程代理", name: "agent", close: false, code: "436137" }
    ])
  )
);
const tabComponents: Record<portalConfig, Component> = {
  launch: defineAsyncComponent(() => import("@/views/workbench/processApproval/flow.vue")),
  pending: defineAsyncComponent(() => import("@/views/workbench/processApproval/flow.vue")),
  completed: defineAsyncComponent(() => import("@/views/workbench/processApproval/flow.vue")),
  monitor: defineAsyncComponent(() => import("@/views/workbench/processApproval/flow.vue")),
  agent: defineAsyncComponent(() => import("@/views/workbench/processApproval/flow.vue"))
};
</script>

<style scoped lang="scss">
.processApproval {
  height: 100%;
  display: flex;
  flex-direction: column;
  position: relative;
}
</style>
