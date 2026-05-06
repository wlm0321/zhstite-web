<template>
  <div class="sealManagement">
    <!-- tabs标签页 -->
    <Tabs v-model:tabsMenuValue="tabsMenuValue" :tabsMenuList="tabsMenuList" :tabComponents="tabComponents" :type="tabType" />
  </div>
</template>
<script setup lang="ts">
import Tabs from "@/components/Tabs/index.vue";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
import { tabsConfig } from "./type";
import { limitsOperator, stringOperator } from "@/utils";
import { cloneDeep } from "lodash";
// import { useUserStore } from "@/store/modules/user";
// const userStore = useUserStore();
const tabType: any = ref("");
let tabsMenuValue = ref(stringOperator("080689") ? "seal" : "form");
const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "用印管理", name: "seal", close: false, code: "080689" },
      { title: "用印报表", name: "form", close: false, code: "281089" }
    ])
  )
);
const tabComponents: Record<tabsConfig, Component> = {
  seal: defineAsyncComponent(() => import("@/views/workbench/sealManagement/seal.vue")),
  form: defineAsyncComponent(() => import("@/views/workbench/sealManagement/form.vue"))
};
</script>

<style scoped lang="scss">
.sealManagement {
  height: 100%;
  width: 100%;
  position: relative;
}
</style>
