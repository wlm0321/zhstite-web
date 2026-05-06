<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-07-12 18:55:45
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-08-26 16:03:19
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\LayoutClassic\index.vue
 * 
-->
<!-- 经典布局 -->
<template>
  <el-container class="layout">
    <el-header :style="{ backgroundColor: headerBkColor }">
      <!-- , padding: layoutHeaderPadding -->
      <div class="el-header" :style="{ width: '100%', margin: 'auto' }">
        <div class="header-lf">
          <div class="" @click="goIndex">
            <div class="logo flx-just-start" v-if="globalStore?.defaultRouter === 'configurationSystem'">
              <img class="logo-img" src="@/assets/logo/header_classicLogo.png" alt="logo" />
              |
              <span class="logo-text">
                {{ $t(`header.${navTitle}`) }}
              </span>
            </div>
            <div v-else class="logo flx-just-start">
              <img class="logo-img" src="@/assets/logo/header_logo.png" alt="logo" />
              |
              <!-- 组件化 全局参数改变 -->
              <component v-if="globalStore?.defaultRouter !== 'workOrderRouter'" :is="headerComp[option]" />
            </div>
          </div>
          <!-- <ToolBarLeft /> -->
        </div>
        <div class="header-ri">
          <ToolBarRight />
        </div>
      </div>
    </el-header>
    <!-- 工作台配置 operation  -->
    <el-header :style="{ padding: layoutHeaderPadding }" v-if="globalStore?.navTitle === 'workbenchConfiguration'" class="mt10">
      <!-- back -->
      <div class="workbenchCfBk flex-box flex-ver">
        <el-icon :size="14">
          <ArrowLeft />
        </el-icon>
        <span class="bk_text ml7">返回</span>
      </div>
      <!-- operation btn -->
      <div class="operation_btn flex-box ml10">
        <div class="dropdown_left flex-box">
          <div
            class="btnBox mr10 flex-box flex-ver"
            v-for="(opeI, opeJ) in operationBtn"
            :key="opeJ + 'operationBtn'"
            :class="{ active: opeJ === activeIndex }"
            @mouseenter="mouseenter(opeJ)"
          >
            <el-dropdown>
              <div class="flex-box flex-ver">
                <img :src="opeI.img" alt="" class="img" /> <span class="text ml10">{{ opeI.text }}</span>
              </div>
              <template #dropdown>
                <el-dropdown-menu class="layoutBox" v-if="activeIndex === 0">
                  <el-dropdown-item
                    v-for="(layI, layJ) in layoutList"
                    :key="layJ + 'layoutList'"
                    class="layoutList"
                    @mouseenter="mouseenterLayoutIco(layJ)"
                    @mouseleave="mouseleaveLayoutIco()"
                    @click="changeLayoutIco(layI)"
                  >
                    <div class="flex-box flex-ver-h-left flex-ver-v layoutMain">
                      <img
                        :src="
                          layoutIcoItem === layI.code
                            ? layI.choiceIcoUrl
                            : layoutEnterIcoIndex === layJ
                            ? layI.choiceIcoUrl
                            : layI.imageUrl
                        "
                        alt=""
                        class="layout_img"
                      />
                      <span class="layout_text">{{ layI.intro }}</span>
                    </div>
                  </el-dropdown-item>
                </el-dropdown-menu>
                <el-dropdown-menu class="themeBox" v-if="activeIndex === 1">
                  <el-dropdown-item v-for="(theI, theJ) in themeList" :key="theJ + 'themeList'" class="themeList">
                    <div class="flex-box flex-ver-h-left flex-ver-v layoutMain">
                      <img :src="theI.imageUrl" alt="" class="layout_img" />
                      <span class="layout_text">{{ theI.intro }}</span>
                    </div>
                  </el-dropdown-item>
                </el-dropdown-menu>
                <el-dropdown-menu class="styleBox" v-if="activeIndex === 2">
                  <el-dropdown-item v-for="(styI, styJ) in styleList" :key="styJ + 'styleList'" class="styleList">
                    <div class="flex-box flex-ver-h-left flex-ver-v layoutMain">
                      <img :src="styI.imageUrl" alt="" class="layout_img" />
                      <span class="layout_text">{{ styI.intro }}</span>
                    </div>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </div>

        <!-- save btn -->
        <div class="operability_btn flex-box">
          <img src="@/assets/system/layout/pcPreview.png" alt="" class="pcPreview mr10" />
          <img src="@/assets/system/layout/phonePreview.png" alt="" class="phonePreview mr20" />
          <el-button round class="btn">预览</el-button>
          <el-button round type="primary" class="btn" @click="saveConfig" :loading="btnLoading">保存</el-button>
        </div>
      </div>
    </el-header>
    <el-container
      class="classic-content"
      :class="{ pd10: globalStore?.defaultRouter === 'configurationSystem' }"
      :style="{ width: '100%', padding: layoutHeaderPadding }"
    >
      <el-aside :style="{ height: asideHeight }">
        <div class="aside-box" :style="{ width: isCollapse ? '65px' : '160px' }" v-if="layout !== 'transverse'">
          <el-scrollbar>
            <el-menu
              :default-active="activeMenu"
              :router="false"
              :collapse="isCollapse"
              :collapse-transition="false"
              :unique-opened="true"
            >
              <SubMenu :menuList="menuList" />
            </el-menu>
          </el-scrollbar>
        </div>
      </el-aside>
      <el-container class="classic-main ml10">
        <Main v-if="layout !== 'transverse'" />
      </el-container>
      <!-- v-dialogDrag="true"  -->
      <div class="shortcut_com" v-dialogDrag="true" v-if="globalStore?.defaultRouter !== 'configurationSystem'">
        <shortcut></shortcut>
      </div>
    </el-container>
  </el-container>
</template>

<script setup lang="ts" name="layoutClassic">
import { computed } from "vue";
import shortcut from "@/components/configComponent/shortcut.vue";
import type { Component } from "vue";
import mittBus from "@/utils/mittBus";
import { useRoute, useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";
import { useAuthStore } from "@/store/modules/auth";
import { myPortalInfo } from "@/api/index";
import { useGlobalStore } from "@/store/modules/global";
import Main from "@/layout/components/Main/index.vue";
import SubMenu from "@/layout/components/Menu/SubMenu.vue";
import { debounce } from "@/utils/scale";
import { enumsList } from "@/api";
// import ToolBarLeft from "@/layout/components/Header/ToolBarLeft.vue";
import ToolBarRight from "@/layout/components/Header/ToolBarRight.vue";
// import { qiankunWindow } from "vite-plugin-qiankun/dist/helper";
import { HeaderComp } from "@/store/interface";
import { useI18n } from "vue-i18n";
const { t } = useI18n();
let $t = t;
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const globalStore = useGlobalStore();
//默认设计图尺寸
// const defaultWidth = ref(1430);
let layoutHeaderPadding = ref("0");
const option = computed(() => globalStore.headerComp);
const headerComp: Record<HeaderComp, Component> = {
  select: defineAsyncComponent(() => import("@/layout/components/Header/components/headerSelect.vue"))
  // select: modules["/src/views" + '/layout/components/Header/components/headerSelect' + ".vue"],
};
const { layout } = storeToRefs(globalStore);
const layoutCount = () => {
  // 返回窗口的文档显示区的宽度
  let width = ref(window.innerWidth);
  if (width.value >= 1430 && globalStore?.defaultRouter !== "configurationSystem") {
    // let countValue = width.value - defaultWidth.value;
    // padding = `0 ${countValue / 2}px 0 ${countValue / 2}px`;
    let padding = "10px 80px";
    layoutHeaderPadding.value = padding;
    return;
  } else {
    layoutHeaderPadding.value = "10px";
    return "10px";
  }
};
const rcWidth = debounce(layoutCount, 100);
const route = useRoute();
const asideHeight = ref(route.path === "/workbench" ? "100%" : "100%");
watch(
  () => route.path,
  newValue => {
    if (newValue === "/workbench") {
      asideHeight.value = "100%";
    } else {
      asideHeight.value = "100%";
    }
  }
);
const router = useRouter();
const btnLoading = ref(false);
const authStore = useAuthStore();
const isCollapse = computed(() => globalStore.isCollapse);
const menuList = computed(() => authStore.showMenuListGet || []);
const activeMenu = computed(() => (route.meta.activeMenu ? route.meta.activeMenu : route.path) as string);
const headerBkColor = computed(() => globalStore.headerBkColor);
const navTitle = computed(() => globalStore.navTitle);
const layoutList = ref(); //布局枚举列表
const layoutIcoItem = ref(null);
let layoutEnterIcoIndex = ref(null);
const themeList = ref(); // 主题枚举列表
const styleList = ref(); //样式枚举列表
const layoutData = ref();
const operationBtn = reactive([
  { img: new URL("@/assets/workbenchConfiguration/layout.png", import.meta.url).href, text: "切换布局" },
  { img: new URL("@/assets/workbenchConfiguration/theme.png", import.meta.url).href, text: "页面主题" },
  { img: new URL("@/assets/workbenchConfiguration/style.png", import.meta.url).href, text: "组件样式" }
]);
const mouseenterLayoutIco = (index: any) => {
  layoutEnterIcoIndex.value = index;
};
const mouseleaveLayoutIco = () => {
  layoutEnterIcoIndex.value = null;
};
const changeLayoutIco = (layI: any) => {
  layoutIcoItem.value = layI.code;
};
const activeIndex = ref(0);
const mouseenter = (val: any) => {
  activeIndex.value = val;
};
const goIndex = () => {
  console.log(userInfo.value.type, "userInfo.value.type");
  if (userInfo.value?.type === 105) {
    router.push("/workbench/processApproval");
  } else {
    router.push("/workbench");
  }
};
const saveConfig = () => {
  btnLoading.value = true;
  mittBus.emit("saveWorkbenchConfig", true);
};
mittBus.on("closeBtnLoading", (val: any) => {
  btnLoading.value = val;
});
const getEnumsList = (list: number[]) => {
  Object.keys(list).forEach(async (item: any) => {
    let res = await enumsList({ enumType: list[item] });
    if (list[item] === 111) {
      layoutList.value = res.data.array;
    }
    if (list[item] === 111) {
      layoutList.value = res.data.array;
    }
    if (list[item] === 110) {
      themeList.value = res.data.array;
    }
    if (list[item] === 107) {
      styleList.value = res.data.array;
    }
  });
};
const getMyPortalInfo = async () => {
  let postData = {
    portalType: 102,
    staffId: userInfo.value.staffId
  };
  let res = await myPortalInfo(postData);
  if (res.code === 20000) {
    layoutData.value = res.data;
    layoutIcoItem.value = res.data.layout.layoutType;
  }
};
watch(
  () => globalStore.defaultRouter,
  () => {
    layoutCount();
  }
);
watch(
  () => globalStore.navTitle,
  newVal => {
    if (newVal === "workbenchConfiguration") {
      let enums = [111, 110, 107]; // 111布局类型  110 主题类型 107:组件样式类型
      getEnumsList(enums);
      getMyPortalInfo();
    }
  },
  { immediate: true }
);
onMounted(() => {
  layoutCount();
  window.addEventListener("resize", rcWidth);
});
onUnmounted(() => {
  window.removeEventListener("resize", rcWidth);
});
</script>

<style scoped lang="scss">
.el-container {
  width: 100%;
  height: 100%;
  background: #f2f4f7;
  overflow: hidden;

  :deep(.el-header) {
    box-sizing: border-box;
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 55px;
    padding: 0;
    .header-lf {
      display: flex;
      align-items: center;
      overflow: hidden;
      white-space: nowrap;

      .logo {
        flex-shrink: 0;
        // width: 262px;
        margin-right: 16px;
        margin-left: 14px;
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
          color: var(--el-menu-text-color);
          white-space: nowrap;
        }
      }

      .tool-bar-lf {
        .collapse-icon {
          color: #e5eaf3;
        }

        .el-breadcrumb__inner.is-link {
          color: #e5eaf3;

          &:hover {
            color: var(--el-color-primary);
          }
        }

        .el-breadcrumb__item:last-child .el-breadcrumb__inner,
        .el-breadcrumb__item:last-child .el-breadcrumb__inner:hover {
          color: #cfd3dc;
        }
      }
    }

    .header-ri {
      .tool-bar-ri {
        .toolBar-icon,
        .username {
          color: #e5eaf3;
        }
      }
    }

    .workbenchCfBk,
    .operation_btn {
      height: 48px;
      background: #ffffff;
      border-radius: 6px;

      .btnBox {
        padding: 8px 31px;

        .img {
          width: 24px;
          height: 22px;
        }

        .text {
          color: #333;
          font-size: 14px;

          &:hover {
            color: var(--el-menu-active-color) !important;
          }
        }

        &:hover,
        &:active {
          cursor: pointer;
        }
      }

      .btnBox.active {
        border-radius: 6px;
        color: var(--el-menu-active-color) !important;
        background-color: var(--el-color-primary-light-9) !important;
      }
    }

    .workbenchCfBk {
      width: 86px;
      cursor: pointer;

      .bk_text {
        font-size: 18px;
        color: #333;
        font-weight: 500;
      }
    }

    .operation_btn {
      padding: 4px;
      flex: 1;
      justify-content: space-between;

      .pcPreview,
      .phonePreview {
        cursor: pointer;
        width: 30px;
        height: 30px;
      }
    }

    .operability_btn {
      margin-right: 10px;
      align-items: center;

      .btn {
        width: 80px;
      }
    }
  }

  .classic-content {
    position: relative;
    display: flex;
    height: calc(100% - 55px);
    padding: 10px;
    margin: auto;
    overflow: hidden;
    :deep(.el-aside) {
      border-radius: 6px;
      z-index: 5;
      width: auto;
      background-color: var(--el-menu-bg-color);
      // border-right: 1px solid var(--el-border-color-light);

      .aside-box {
        display: flex;
        flex-direction: column;
        height: 100%;
        transition: width 0.3s ease;

        .el-menu {
          width: 100%;
          overflow-x: hidden;
          border-right: none;
          padding: 4px;

          .el-menu:hover {
            border-radius: 6px;
          }
        }
      }
    }

    .classic-main {
      display: flex;
      flex-direction: column;
    }
  }

  .pd10 {
    padding: 10px;
  }
}
.shortcut_com {
  width: 1px;
  :deep(.el-popper) {
    background: transparent;
  }
  :deep(.el-popper.is-light) {
    border: 0;
  }
}
.layoutBox,
.themeBox,
.styleBox {
  padding: 10px 0 0 0;

  :deep(.layoutList),
  :deep(.themeList),
  :deep(.styleList) {
    height: 48px;
    background: #ffffff;
    padding: 9px 14px;
    box-sizing: border-box;
    border-bottom: 1px solid #eeeeee;

    .layout_img {
      width: 40px;
      height: 30px;
      margin-right: 15px;
    }

    &:hover {
      background: #e5edff;
    }
  }
}

html.dark {
  .el-container {
    :deep(.el-header) {
      border-bottom: 1px solid var(--el-border-color-light);
    }
  }
}
</style>
