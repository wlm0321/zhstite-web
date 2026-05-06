<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-08 09:58:22
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 14:23:19
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\index.vue
 * 
-->
<template>
  <div class="organizationFrame">
    <!-- tabs标签页 -->
    <Tabs v-model:tabsMenuValue="tabsMenuValue" :tabsMenuList="tabsMenuList" :tabComponents="tabComponents" :type="type" />
  </div>
</template>

<script setup lang="ts" name="organizationFrame">
import Tabs from "@/components/Tabs/index.vue";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
import { useTabsStore } from "@/store/modules/tabs";
import { organizationConfig } from "@/components/Tabs/type";
// import type { tabType } from "@/components/Tabs/type";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
const type: any = ref("");
const tabsMenuValue = ref("framework");
const userTabs = useTabsStore();

const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "组织架构", name: "framework", close: false, code: "334898" },
      { title: "岗位管理", name: "stationManage", close: false, code: "336983" },
      { title: "人员管理", name: "personnelManage", close: false, code: "521214" },
      { title: "角色管理", name: "roleManage", close: false, code: "517777" },
      { title: "类型管理", name: "typeManage", close: false, code: "633906" },
      { title: "可见配置", name: "visibleConfiguration", close: false, code: "446969" }
    ])
  )
);
const tabComponents: Record<organizationConfig, Component> = {
  framework: defineAsyncComponent(() => import("@/views/system/organizationFrame/framework.vue")),
  stationManage: defineAsyncComponent(() => import("@/views/system/organizationFrame/stationManage.vue")),
  personnelManage: defineAsyncComponent(() => import("@/views/system/organizationFrame/personnelManage.vue")),
  roleManage: defineAsyncComponent(() => import("@/views/system/organizationFrame/roleManage.vue")),
  typeManage: defineAsyncComponent(() => import("@/views/system/organizationFrame/typeManage.vue")),
  visibleConfiguration: defineAsyncComponent(() => import("@/views/system/organizationFrame/visibleConfiguration.vue"))
};

onMounted(() => {
  tabsMenuValue.value = userTabs.system.organizationValue;
});
onUnmounted(() => {
  userTabs.setSystemState("organizationValue", "framework");
});
</script>

<style scoped lang="scss">
.organizationFrame {
  height: 100%;
}
</style>
