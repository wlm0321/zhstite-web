<template>
  <div class="trendsInfo">
    <!-- tabs标签页 -->
    <Tabs v-model:tabsMenuValue="tabsMenuValue" :tabsMenuList="tabsMenuList" :tabComponents="tabComponents" :type="tabType" />
  </div>
</template>
<script setup lang="ts">
import Tabs from "@/components/Tabs/index.vue";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
import { portalConfig } from "./type";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
// v-if="stringOperator('124489')"
// import { useUserStore } from "@/store/modules/user";
// const userStore = useUserStore();
const tabType: any = ref("");
let tabsMenuValue = ref("headQuarters");
const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "总部", name: "headQuarters", close: false, code: "883916" },
      { title: "经营机构", name: "manageTeam", close: false, code: "316380" }
    ])
  )
);
const tabComponents: Record<portalConfig, Component> = {
  headQuarters: defineAsyncComponent(() => import("@/views/workbench/trendsInfo/headQuarters.vue")),
  manageTeam: defineAsyncComponent(() => import("@/views/workbench/trendsInfo/manageTeam.vue"))
};
</script>

<style scoped lang="scss">
.trendsInfo {
  height: 100%;
  width: 100%;
  position: relative;
}
</style>
