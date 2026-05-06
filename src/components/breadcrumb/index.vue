<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-26 16:42:11
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-15 15:07:50
 * @Description: 
 * @FilePath: \ztportal-web\src\components\breadcrumb\index.vue
 * 
-->
<template>
  <div class="breadcrumb flex-box flex-ver-v flex-ver-h-left">
    <div class="iconImg flex-box flex-ver-v flex-ver-h-left" @click="back">
      <div class="icon-back flex-box flex-ver">
        <el-icon color="#999"><ArrowLeft /></el-icon>
      </div>
    </div>
    <el-breadcrumb :separator-icon="ArrowRight">
      <el-breadcrumb-item
        v-for="(breI, breJ) in props.breadcrumbList"
        :key="breJ"
        @click="gotoPath()"
        :to="{ path: breI.path }"
        >{{ breI.name }}</el-breadcrumb-item
      >
    </el-breadcrumb>
  </div>
</template>

<script setup lang="ts">
import { ArrowRight, ArrowLeft } from "@element-plus/icons-vue";
import { Breadcrumb } from "./type";
import { useTabsStore } from "@/store/modules/tabs";

import { useRoute } from "vue-router";
const route = useRoute();
const tabsStore = useTabsStore();
const props = withDefaults(defineProps<Partial<Breadcrumb.breadcrumbList>>(), {
  value: "",
  breadcrumbTitle: "",
  slotIconName: null,
  breadcrumbList: () => [
    {
      name: "",
      path: ""
    }
  ]
});
const isIncludes = () => {
  if (route.path.includes("organizationFrame")) return "organizationFrame";
  if (route.path.includes("peopleAttendance")) return "peopleAttendance";
};
const gotoPath = () => {
  let type = isIncludes();
  switch (type) {
    case "organizationFrame":
      tabsStore.setSystemState("organizationValue", props.value);
      break;
    case "peopleAttendance":
      tabsStore.setSystemState("peopleAttendanceValue", props.value);
      break;
  }
};
const emits = defineEmits(["tabBack"]);
const back = () => {
  // console.log(props?.breadcrumbList);
  emits("tabBack", props?.breadcrumbList ? props?.breadcrumbList[0] : null);
};
</script>

<style scoped lang="scss">
.breadcrumb {
  padding: 20px 0 0 0px;
  width: 100%;
  font-size: 15px;
  line-height: 15px;
  .iconImg {
    margin-right: 20px;
    height: 18px;
    cursor: pointer;
    .icon-back {
      width: 26px;
      height: 26px;
      background: #ffffff;
      border-radius: 4px;
      border: 1px solid #e9e9e9;
    }
  }
  :deep(.el-breadcrumb) {
    font-size: 15px;
  }
}
</style>
