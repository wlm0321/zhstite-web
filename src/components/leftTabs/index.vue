<template>
  <div class="tabs-box">
    <div class="tabs-menu">
      <div class="left-title">报表目录</div>
      <el-tabs
        v-model="newTabsMenuValue"
        tab-position="left"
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
  tabsMemoList: () => [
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
:deep(.el-tabs__nav-wrap).is-left {
  width: 100% !important;
}
:deep(.el-tabs__item).is-active {
  background: #e6edf5 !important;
}
:deep(.el-tabs__item):hover {
  color: #333;
  background: #e6edf5 !important;
}
:deep(.el-tabs--left) .el-tabs__nav.is-left {
  width: 100% !important;
}
:deep(.el-tabs--left) .el-tabs__item.is-left {
  justify-content: flex-start !important;
  padding: 0;
  padding-left: 15px;
}
:deep(.tabs-menu) .el-tabs .el-tabs__header {
  padding-left: 0 !important;
  padding-right: 0 !important;
}
.tabs-box {
  height: 100%;

  .tabs-menu {
    position: relative;
    width: 100%;
    height: 100%;
    .left-title {
      position: absolute;
      z-index: 99;
      top: 15px;
      left: 15px;
      font-size: 16px;
      font-weight: 600;
      color: #333;
    }

    :deep(.el-tabs) {
      display: flex;
      flex: 1;
      flex-direction: row;
      --el-tabs-header-height: 48px;
      height: 100%;

      .el-tabs__header {
        background: #fff;
        border-radius: 6px;
        height: 100%;
        width: 200px;
        margin-right: 10px;
        order: -1;
        padding-top: 45px;
      }

      .el-tabs__nav-wrap::after {
        background: transparent;
      }

      .el-tabs__active-bar {
        height: 0px;
        width: 0px;
      }

      .el-tabs__content {
        flex: 1; // 自动填充剩余宽度

        .el-tab-pane {
          height: 100%;
        }
      }
    }
  }
}
</style>
