<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-08 11:14:23
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 14:24:40
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\peopleAttendance\index.vue
 * 
-->
<template>
  <div class="newsBulletin">
    <!-- tabs标签页 -->
    <Tabs v-model:tabsMenuValue="tabsMenuValue" :tabsMenuList="tabsMenuList" :tabComponents="tabComponents" :type="tabType" />
  </div>
</template>
<script setup lang="ts">
import Tabs from "@/components/Tabs/index.vue";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
import { portalConfig } from "./type";
import { cloneDeep } from "lodash";
import { limitsOperator } from "@/utils";
// import { useRoute } from "vue-router";
import { useTabsStore } from "@/store/modules/tabs";

const tabType: any = ref("");
const userTabs = useTabsStore();
let tabsMenuValue = ref("attendanceOverview");

const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "考勤概览", name: "attendanceOverview", close: false, code: "216419" },
      { title: "考勤组管理", name: "groupManage", close: false, code: "249441" },
      { title: "班次管理", name: "classesManage", close: false, code: "838471" },
      { title: "考勤统计", name: "statisticsIndex", close: false, code: "826244" }
    ])
  )
);
const tabComponents: Record<portalConfig, Component> = {
  attendanceOverview: defineAsyncComponent(() => import("@/views/workbench/peopleAttendance/attendanceOverview.vue")),
  groupManage: defineAsyncComponent(() => import("@/views/workbench/peopleAttendance/groupManage.vue")),
  classesManage: defineAsyncComponent(() => import("@/views/workbench/peopleAttendance/classesManage.vue")),
  statisticsIndex: defineAsyncComponent(() => import("@/views/workbench/peopleAttendance/statisticsIndex.vue"))
};
// const init = () => {
//   let type = route.query.type;
//   switch (type) {
//     case "101":
//       tabsMenuValue.value = "attendanceOverview";
//       break;
//     case "102":
//       tabsMenuValue.value = "groupManage";
//       break;
//     case "103":
//       tabsMenuValue.value = "classesManage";
//       break;
//     case "104":
//       tabsMenuValue.value = "statisticsIndex";
//       break;
//     default:
//       tabsMenuValue.value = "attendanceOverview";
//       break;
//   }
// };
onMounted(() => {
  tabsMenuValue.value = userTabs.system.peopleAttendanceValue;
});
onUnmounted(() => {
  userTabs.setSystemState("peopleAttendanceValue", "attendanceOverview");
});
</script>

<style scoped lang="scss">
.newsBulletin {
  height: 100%;
  position: relative;
}
</style>
