<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-05 15:04:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 14:23:08
 * @Description: 
 * @FilePath: \ztportal-web\src\components\Tabs\index.vue
 * 
-->
<template>
  <div class="tabs-box">
    <div class="tabs-menu">
      <el-tabs
        v-model="newTabsMenuValue"
        :type="props.type"
        @tab-click="tabClick"
        @contextmenu="openMenu($event)"
        @tab-remove="tabRemove"
      >
        <el-tab-pane
          v-for="(item, index) in props.tabsMenuList"
          :key="item?.title + index"
          :label="item?.title"
          :name="item?.name"
          :closable="item?.close"
        >
          <!-- <template #label> {{ item?.title }} </template> -->
          <component
            v-if="item?.name && item.name === newTabsMenuValue && ((userInfo.accessCodes?.includes(item.code as string)) || (item.code === true))
            "
            :is="props.tabComponents[item.name]"
          />
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script setup lang="ts">
// import { useRoute } from "vue-router";
import { TabsPaneContext, TabPaneName } from "element-plus";
import { useUserStore } from "@/store/modules/user";

import { Tabs } from "./type";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const props = withDefaults(defineProps<Tabs.tabsMenu>(), {
  type: "",
  tabsMenuValue: "",
  tabsMenuList: () => [
    {
      title: "",
      name: "",
      label: "",
      close: true,
      code: ""
    }
  ],
  tabComponents: () => ({})
});
const emits = defineEmits(["changeTab", "update:tabsMenuValue"]);
// Tab Click
const tabClick = (tabItem: TabsPaneContext) => {
  const fullPath = tabItem.props.name as string;
  emits("update:tabsMenuValue", fullPath);
  emits("changeTab", fullPath);
  // router.push(fullPath);
};
// 右击打开页签操作
const openMenu = (e: MouseEvent) => {
  e.preventDefault();
};
// Remove Tab
const tabRemove = (fullPath: TabPaneName) => {
  console.log(fullPath);
};
const newTabsMenuValue = ref();
watch(
  () => props.tabsMenuValue,
  () => {
    newTabsMenuValue.value = props.tabsMenuValue;
  },
  {
    immediate: true
  }
);
</script>

<style scoped lang="scss">
.tabs-box {
  height: 100%;

  .tabs-menu {
    position: relative;
    width: 100%;
    height: 100%;

    :deep(.el-tabs) {
      display: flex;
      flex-direction: column;
      --el-tabs-header-height: 48px;
      height: 100%;

      .el-tabs__header {
        background-color: var(--el-color-white);
        border-radius: 6px;
        height: 48px;
        padding: 0 30px;
        margin: 0 0 10px;
        order: -1;
      }

      .el-tabs__nav-wrap::after {
        background: transparent;
      }

      .el-tabs__active-bar {
        height: 3px;
      }

      .el-tabs__content {
        flex: 1;

        .el-tab-pane {
          height: 100%;
        }
      }
    }
  }
}
</style>
