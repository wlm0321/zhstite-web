<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-28 10:28:52
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 14:25:11
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\useCarManage\carriageManagement.vue
 * 
-->
<template>
  <div class="carriageManagement flex-box flex-direction-c" ref="carriageManagementRef">
    <!-- header -->
    <div class="carriag_header flex-box flex-direction-c">
      <breadcrumb class="" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"> </breadcrumb>
      <!-- tabs -->
    </div>
    <Tabs
      class="flex-box flex1"
      v-model:tabsMenuValue="tabsMenuValue"
      :tabsMenuList="tabsMenuList"
      :tabComponents="tabComponents"
      :type="tabType"
      @change-tab="changeTab"
    />
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import Tabs from "@/components/Tabs/index.vue";
import { limitsOperator } from "@/utils";
import { carriageConfigType } from "./type";
import { useRouter } from "vue-router";
import { cloneDeep } from "lodash";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { carriageType } = storeToRefs(userStore);
const carriageManagementRef = ref();
const router = useRouter();
const breadcrumbList = reactive([
  { name: "我的用车", path: "/workbench/useCarManage" },
  { name: "车辆管理", path: "" }
]);
const breadcrumbTitle = ref("");
const tabBack = () => {
  router.push(breadcrumbList[0].path);
};
// tab
const tabType: any = ref("");
let tabsMenuValue = ref("information");
const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "车辆信息", name: "information", close: false, code: true },
      { title: "司机管理", name: "driverManage", close: false, code: "328631" },
      { title: "维修保养", name: "maintenance", close: false, code: "328731" },
      { title: "加油申请", name: "refueling", close: false, code: "328737" },
      { title: "保险记录", name: "insuranceRecord", close: false, code: "328733" },
      { title: "其他申请", name: "otherApplications", close: false, code: "328739" },
      { title: "合作公司", name: "cooperativeCompany", close: false, code: "328229" }
    ])
  )
);
const tabComponents: Record<carriageConfigType, Component> = {
  information: defineAsyncComponent(() => import("@/views/workbench/useCarManage/components/carriage/information.vue")),
  driverManage: defineAsyncComponent(() => import("@/views/workbench/useCarManage/components/carriage/driverManage.vue")),
  maintenance: defineAsyncComponent(() => import("@/views/workbench/useCarManage/components/carriage/maintenance.vue")),
  refueling: defineAsyncComponent(() => import("@/views/workbench/useCarManage/components/carriage/refueling.vue")),
  insuranceRecord: defineAsyncComponent(() => import("@/views/workbench/useCarManage/components/carriage/insuranceRecord.vue")),
  otherApplications: defineAsyncComponent(
    () => import("@/views/workbench/useCarManage/components/carriage/otherApplications.vue")
  ),
  cooperativeCompany: defineAsyncComponent(
    () => import("@/views/workbench/useCarManage/components/carriage/cooperativeCompany.vue")
  )
};
let type = ref();
const changeTab = () => {
  // 获取name
  getType();
};
const getType = () => {
  // 把name变成type
  if (tabsMenuValue.value === "information") {
    type.value = 101;
  } else if (tabsMenuValue.value === "driverManage") {
    type.value = 102;
  } else if (tabsMenuValue.value === "maintenance") {
    type.value = 103;
  } else if (tabsMenuValue.value === "refueling") {
    type.value = 104;
  } else if (tabsMenuValue.value === "insuranceRecord") {
    type.value = 105;
  } else if (tabsMenuValue.value === "otherApplications") {
    type.value = 106;
  } else if (tabsMenuValue.value === "cooperativeCompany") {
    type.value = 107;
  }
  userStore.setUserState("carriageType", type.value);
};
onMounted(() => {
  if (carriageType.value) {
    switch (carriageType.value) {
      case 101:
        tabsMenuValue.value = "information";
        break;
      case 102:
        tabsMenuValue.value = "driverManage";
        break;
      case 103:
        tabsMenuValue.value = "maintenance";
        break;
      case 104:
        tabsMenuValue.value = "refueling";
        break;
      case 105:
        tabsMenuValue.value = "insuranceRecord";
        break;
      case 106:
        tabsMenuValue.value = "otherApplications";
        break;
      case 107:
        tabsMenuValue.value = "cooperativeCompany";
        break;
      default:
        break;
    }
  }
});
</script>

<style scoped lang="scss">
.carriageManagement {
  width: 100%;
  height: 100%;
  border-radius: 6px;
  .carriag_header {
    background: #fff;
    border-radius: 6px;
    border-bottom-right-radius: 0;
    border-bottom-left-radius: 0;
    :deep(.breadcrumb) {
      padding-left: 20px;
      padding-bottom: 5px;
    }
  }
  :deep(.tabs-box) {
    height: calc(100% - 43px);
    .el-tabs__header.is-top {
      border-top-right-radius: 0;
      border-top-left-radius: 0;
    }
    .el-tabs__header {
      box-sizing: border-box;
      margin: 0;
    }
    .el-tabs__content > div {
      padding: 14px 20px;
      background: #fff;
    }
  }
  :deep(.el-tabs__content) {
    border-radius: 6px;
  }
}
</style>
