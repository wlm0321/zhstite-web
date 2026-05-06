<!-- 横向布局 -->
<template>
  <el-container class="layout">
    <el-header>
      <div class="layWid flex-box flex-between">
        <div class="logo flx-just-start" @click="goIndex">
          <img class="logo-img" src="@/assets/logo/header_logo.png" alt="logo" />
          <span v-if="showSelect()">|</span>
          <!-- 组件化 全局参数改变 -->
          <component :is="headerComp[option]" v-if="showSelect()" />
          <!-- <span class="logo-text">{{ title }}</span> -->
        </div>
        <ToolBarRight />
      </div>

      <!-- 横向布局 首页/index 没有菜单栏  -->
      <!-- <el-menu
        mode="horizontal"
        :default-active="activeMenu"
        :router="false"
        :unique-opened="true"
        v-if="currentRouteHerf.path !== HOME_URL"
      > -->
      <!-- 不能直接使用 SubMenu 组件，无法触发 el-menu 隐藏省略功能 -->
      <!-- <template v-for="subItem in menuList" :key="subItem.path">
          <el-sub-menu v-if="subItem.children?.length" :index="subItem.path + 'el-sub-menu'" :key="subItem.path">
            <template #title>
              <el-icon>
                <component :is="subItem.meta.icon"></component>
              </el-icon>
              <span>{{ subItem.meta.title }}</span>
            </template>
            <SubMenu :menuList="subItem.children" />
          </el-sub-menu>
          <el-menu-item v-else :index="subItem.path" :key="subItem.path + 'el-menu-item'" @click="handleClickMenu(subItem)">
            <el-icon>
              <component :is="subItem.meta.icon"></component>
            </el-icon>
            <template #title>
              <span>{{ subItem.meta.title }}</span>
            </template>
          </el-menu-item>
        </template> -->
      <!-- </el-menu> -->
    </el-header>
    <Main />
  </el-container>
</template>

<script setup lang="ts" name="layoutTransverse">
import { defineAsyncComponent, computed, type Component } from "vue";
// import { useAuthStore } from "@/store/modules/auth";
import { useRouter, useRoute } from "vue-router";
import Main from "@/layout/components/Main/index.vue";
import ToolBarRight from "@/layout/components/Header/ToolBarRight.vue";
// import mittBus from "@/utils/mittBus";
// import SubMenu from "@/layout/components/Menu/SubMenu.vue";
import { useGlobalStore } from "@/store/modules/global";
import { HeaderComp } from "@/store/interface";
// const modules = import.meta.glob("@/views/**/*.vue");
// const route = useRoute();
const router = useRouter();
// const authStore = useAuthStore();
const globalStore = useGlobalStore();
// const authStore = useAuthStore();
const option = computed(() => globalStore.headerComp);
const headerComp: Record<HeaderComp, Component> = {
  select: defineAsyncComponent(() => import("@/layout/components/Header/components/headerSelect.vue"))
  // select: modules["/src/views" + '/layout/components/Header/components/headerSelect' + ".vue"],
};
const route = useRoute();

// const currentRouteHerf = router.currentRoute.value;
// const menuList = computed(() => authStore.showMenuListGet);
// const activeMenu = computed(() => (route.meta.activeMenu ? route.meta.activeMenu : route.path) as string);
// const menuList = computed(() => authStore.showMenuListGet);
// const selectList = computed(() => globalStore.selectList);
const goIndex = () => {
  // if (!!menuList.value.length) {
  //   router.push({ path: menuList.value[0].path });
  // }
  router.push({ path: "/workbench" });
};
// watch(
//   () => route.path,
//   () => {
//     mittBus.emit("anewRefresh", false);
//     setTimeout(() => {
//       mittBus.emit("anewRefresh", true);
//       // tryHideFullScreenLoading();
//     }, 50);
//   }
// );
const showSelect = () => {
  return route.path !== "/message" && route.path !== "/information";
};
onMounted(() => {
  //计算header两边的留白
});
// watch(() => {});
</script>

<style scoped lang="scss">
.el-container {
  width: 100%;
  height: 100%;

  :deep(.el-header) {
    box-sizing: border-box;
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 55px;
    background-color: var(--el-color-primary);
    border-bottom: 1px solid var(--el-border-color-light);
    .layWid {
      width: 100%;
      margin: auto;
    }
    .logo {
      width: 230px;
      margin-right: 30px;
      margin-left: 20px;
      cursor: pointer;
      color: $border-default-color;

      .logo-img {
        width: 113px;
        object-fit: contain;
        margin-right: 17px;
      }

      .logo-text {
        margin-left: 12px;
        font-size: 16px;
        font-weight: bold;
        color: #dadada;
        white-space: nowrap;
      }
    }

    .el-menu {
      flex: 1;
      height: 100%;
      overflow: hidden;
      border-bottom: none;

      .el-sub-menu__hide-arrow {
        width: 65px;
        height: 55px;
      }

      .is-active {
        background-color: var(--el-color-primary) !important;
        border-bottom-color: var(--el-color-primary) !important;

        &::before {
          width: 0;
        }

        .el-sub-menu__title {
          background-color: var(--el-color-primary) !important;
          border-bottom-color: var(--el-color-primary) !important;
        }
      }
    }

    .tool-bar-ri {
      .toolBar-icon,
      .username {
        color: #e5eaf3;
      }
    }
  }
}
</style>
