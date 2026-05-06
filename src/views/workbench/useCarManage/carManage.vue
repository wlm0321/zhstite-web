<template>
  <div class="carManage flex-box flex-direction-c" ref="carManage">
    <!-- header -->
    <div class="carManage_header flex-box flex-direction-c">
      <breadcrumb class="" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"> </breadcrumb>
      <!-- tabs -->
      <div v-if="stringOperator('328429') && tabsMenuValue !== 'vehicleVerification'">
        <el-button type="primary" class="toConfig mr10" @click="toConfig">
          <span>审批配置</span>
        </el-button>
      </div>
    </div>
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
import { tabConfig } from "./type";
import { cloneDeep } from "lodash";
import { limitsOperator, stringOperator } from "@/utils";
import { useUserStore } from "@/store/modules/user";
// import { useTabsStore } from "@/store/modules/tabs";
const userStore = useUserStore();
const { carManageType } = storeToRefs(userStore);
// import { useRoute } from "vue-router";

// const route = useRoute();
// const userStore = useUserStore();
const breadcrumbList = reactive([
  { name: "我的用车", path: "/workbench/useCarManage" },
  { name: "车务管理", path: "" }
]);
const breadcrumbTitle = ref("");
const router = useRouter();
const tabBack = () => {
  router.push(breadcrumbList[0].path);
};
// 审批配置
const toConfig = () => {
  router.push({
    path: "/workbench/useCarManage/approvalConfig"
  });
};
const tabType: any = ref("");
// const userTabs = useTabsStore();
let tabsMenuValue = ref("useCarManage");

const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "派车管理", name: "vehicleManage", close: false, code: "328328" },
      { title: "司机上报", name: "vehicleVerification", close: false, code: "328434" }
    ])
  )
);
const tabComponents: Record<tabConfig, Component> = {
  vehicleManage: defineAsyncComponent(() => import("@/views/workbench/useCarManage/vehicleManage.vue")),
  vehicleVerification: defineAsyncComponent(() => import("@/views/workbench/useCarManage/vehicleVerification.vue"))
};
let type = ref();
const changeTab = () => {
  // 获取name
  getType();
};
const getType = () => {
  // 把name变成type
  if (tabsMenuValue.value === "vehicleManage") {
    type.value = 101;
  } else if (tabsMenuValue.value === "vehicleVerification") {
    type.value = 102;
  }
  userStore.setUserState("carManageType", type.value);
};
onMounted(() => {
  if (carManageType.value) {
    switch (carManageType.value) {
      case 101:
        tabsMenuValue.value = "vehicleManage";
        break;
      case 102:
        tabsMenuValue.value = "vehicleVerification";
        break;
      default:
        break;
    }
  }
});

// onMounted(() => {
//   tabsMenuValue.value = userTabs.system.useCarManage;
// });
// onUnmounted(() => {
//   userTabs.setSystemState("useCarManage", "carManage");
// });
</script>

<style scoped lang="scss">
.carManage {
  height: 100%;
  position: relative;
  .carManage_header {
    position: relative;
    background: #fff;
    border-radius: 6px;
    border-bottom-right-radius: 0;
    border-bottom-left-radius: 0;
    :deep(.breadcrumb) {
      padding-left: 20px;
      padding-bottom: 5px;
    }
    .toConfig {
      position: absolute;
      right: 10px;
      top: 15px;
      z-index: 99;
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
}
</style>
