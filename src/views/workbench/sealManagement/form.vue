<template>
  <div class="form">
    <div class="tabBox">
      <leftTabs
        v-model:tabsMenuValue="tabsMenuValue"
        :tabsMenuList="tabsMenuList"
        :tabComponents="tabComponents"
        :type="tabType"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import leftTabs from "@/components/leftTabs/index.vue";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
import { leftTabsConfig } from "./type";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";

const tabType: any = ref("");
let tabsMenuValue = ref("eventStatistic");
const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "用印事项分类统计", name: "eventStatistic", close: false, code: "285572" },
      { title: "用印合同分类统计", name: "contractStatistic", close: false, code: "417693" },
      { title: "建设公章授权表", name: "authorizeForm", close: false, code: "424250" },
      { title: "用印统计表", name: "sealStatisticalForm", close: false, code: "631324" }
    ])
  )
);
const tabComponents: Record<leftTabsConfig, Component> = {
  eventStatistic: defineAsyncComponent(() => import("@/views/workbench/sealManagement/components/eventStatistic.vue")),
  contractStatistic: defineAsyncComponent(() => import("@/views/workbench/sealManagement/components/contractStatistic.vue")),
  authorizeForm: defineAsyncComponent(() => import("@/views/workbench/sealManagement/components/authorizeForm.vue")),
  sealStatisticalForm: defineAsyncComponent(() => import("@/views/workbench/sealManagement/components/sealStatisticalForm.vue"))
};
</script>

<style scoped lang="scss">
.form {
  height: 100%;
  width: 100%;
  .tabBox {
    // width: 20%;
    height: 100%;
    .tabBox-title {
      font-size: 16px;
      font-weight: 600;
      color: var(--el-menu-text-color);
    }
  }
}
</style>
