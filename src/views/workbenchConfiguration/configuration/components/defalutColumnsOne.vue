<template>
  <div class="defalutColumnsOne">
    <!-- 根据 location顺序 -->
    <!-- 分为上下 -->
    <div class="layoutCompont_header fle-box">
      <!-- 分为 左右 -->
      <div class="flex-box headerBox">
        <!-- 分为 左右 -->
        <!-- location 123 row布局-->
        <div class="headerBox_left fle-box">
          <div
            :class="`location${headJ + 1}`"
            class="location"
            v-for="(headI, headJ) in defaultComponent!.slice(0, 3)"
            :key="headJ + 'hedaerLeft'"
          >
            <component
              :is="(LayoutComponents as any)[headI?.code]"
              v-if="headI?.code"
              class="component"
              :layoutData="layoutData"
              :apps="headI.apps ? headI.apps : []"
              :showLength="headJ === 0 && headI.apps ? 18 : 6"
            />
            <!-- default Btn -->
            <div v-else class="flex-box flex-ver">
              <el-button round class="default_btn" @click="addModule(headJ)"
                ><el-icon color="#2E65DF"><Plus /></el-icon>添加组件</el-button
              >
            </div>
            <!-- operation btn -->
            <div class="operation_btn">
              <img
                src="@/assets/workbenchConfiguration/config_edit.png"
                alt=""
                class="edit"
                v-if="headI?.code === '20011' || headI?.code === '20012'"
                @click="openUseCode(headI, headJ)"
              />
              <img
                src="@/assets/workbenchConfiguration/config_delete.png"
                alt=""
                class="delete ml8"
                @click="deleteComponent(headI, headJ)"
              />
            </div>
          </div>
        </div>
        <!-- location 4 row布局 -->
        <div class="headerBox_right fle-box">
          <div :class="`location4`" class="location">
            <component
              :is="(LayoutComponents as any)[defaultComponent[3]?.code]"
              v-if="defaultComponent[3]?.code"
              class="component"
            />
            <!-- default Btn -->
            <div v-else class="flex-box flex-ver">
              <el-button round class="default_btn"
                ><el-icon color="#2E65DF"><Plus /></el-icon>添加组件</el-button
              >
            </div>
            <!-- operation btn -->
            <div class="operation_btn">
              <!-- <img src="@/assets/workbenchConfiguration/config_edit.png" alt="" class="edit" /> -->
              <img src="@/assets/workbenchConfiguration/config_delete.png" alt="" class="delete ml8" />
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="layoutCompont_footer fle-box">
      <!-- 4个模块 相等 -->
      <div class="footerBox flex-box">
        <div
          :class="`location${headJ + 5}`"
          class="location"
          v-for="(headI, headJ) in defaultComponent!.slice(4,8)"
          :key="headJ + 5 + 'hedaerLeft'"
        >
          <component :is="(LayoutComponents as any)[headI?.code]" v-if="headI?.code" class="component" />
          <!-- default Btn -->
          <div v-else class="flex-box flex-ver">
            <el-button round class="default_btn"
              ><el-icon color="#2E65DF"><Plus /></el-icon>添加组件</el-button
            >
          </div>
          <!-- operation btn -->
          <div class="operation_btn">
            <!-- <img src="@/assets/workbenchConfiguration/config_edit.png" alt="" class="edit" /> -->
            <img src="@/assets/workbenchConfiguration/config_delete.png" alt="" class="delete ml8" />
          </div>
        </div>
      </div>
    </div>
    <!-- dialog -->
    <applicationDialog class="applicationDialog" ref="applicationRef" :apps="apps" @change-apps="changeApps"></applicationDialog>
    <configurationDialog
      class="configurationDialog"
      ref="configurationRef"
      :moduleList="moduleList"
      :moduleALlList="moduleALlList"
      @choose-component="chooseComponent"
    ></configurationDialog>
  </div>
</template>

<script setup lang="ts">
import applicationDialog from "./dialog/applicationDialog.vue";
import configurationDialog from "./dialog/configurationDialog.vue";

import { defalutColumnsOne } from "../type";
import { cloneDeep } from "lodash";
import { componentList } from "@/api/System/moduleStyle";
import type { Component } from "vue";
import mittBus from "@/utils/mittBus";
import { portalEdit } from "@/api/index";
import module from "@/languages/modules/zh";
const props = withDefaults(defineProps<defalutColumnsOne.layoutData>(), {
  components: () => [],
  layoutData: () => ({
    layout: {
      components: []
    }
  })
});
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const applicationRef = ref<InstanceType<typeof applicationDialog> | null>(null);
const configurationRef = ref<InstanceType<typeof configurationDialog> | null>(null);

const componentsIndex = ref(); //组件应用或流程对应的索引
const defaultComponent = ref();
const layoutData = ref(); // 门户详情数据
const moduleALlList = ref(); // 弹框左侧 所有模块列表
const moduleList = ref(); // // 弹框左侧 当前展示模块列表
// const moduleEnumCode = module.module;
// console.log(moduleEnumCode, "moduleEnumCode");
const apps = ref(); // 已选的应用
// const LayoutComponents: Record<numberCode, Component> = {
//   // "20010": defineAsyncComponent(() => import("@/components/configComponent/commission.vue")), // 待办
//   // "20011": defineAsyncComponent(() => import("@/components/configComponent/application.vue")), // 快捷应用
//   // "20012": defineAsyncComponent(() => import("@/views/workbench/commission/components/iconCenterTop.vue")), // 常用流程
//   // "20005": defineAsyncComponent(() => import("@/views/workbench/commission/components/schedule.vue")), //日历
//   // "20013": defineAsyncComponent(() => import("@/views/workbench/commission/components/documentCenter.vue")), //文档中心
//   // "20004": defineAsyncComponent(() => import("@/views/workbench/commission/components/policy.vue")), //管理制度
//   // "20001": defineAsyncComponent(() => import("@/components/configComponent/chairman.vue")), //董事长动态
//   // // "20003": defineAsyncComponent(() => import("@/views/workbench/commission/components/news.vue")) //新闻动态
// };
const LayoutComponents = {};
const openUseCode = (val: any, headJ: any) => {
  componentsIndex.value = headJ;
  apps.value = cloneDeep(val.apps || []);
  applicationRef.value?.openDialog();
};
const changeApps = (apps: any) => {
  //修改应用内 数据 但未保存
  let appIds: any = [];
  apps.map((item: any) => {
    appIds.push(item.id);
  });
  let layoutPostData = cloneDeep(layoutData.value);
  layoutPostData.layout.components[componentsIndex.value].appIds = appIds;
  layoutPostData.layout.components[componentsIndex.value].apps = apps;
  layoutData.value = layoutPostData;
  defaultComponent.value = layoutPostData.layout.components;
  applicationRef.value?.closeDialog();
};
const deleteComponent = (item: any, index: any) => {
  // console.log(item, index);
  defaultComponent.value[index] = { location: defaultComponent.value[index].location };
};
// 当前 对应展示的模块
const currentModule: Record<number, Component> = {
  0: module.largeModule,
  1: module.largeModule, //smallModule
  2: module.largeModule, ////smallModule
  3: module.largeModule,
  4: module.largeModule, //mediumModule
  5: module.largeModule, //mediumModule
  6: module.largeModule, //mediumModule
  7: module.largeModule //mediumModule
};
const chooseComponent = (item: any) => {
  // console.log(item, componentsIndex.value, defaultComponent.value[componentsIndex.value]);
  defaultComponent.value[componentsIndex.value] = { ...item[0], ...defaultComponent.value[componentsIndex.value] };
};
const getComponentList = async () => {
  let postData = {
    page: 1
  };
  let res = await componentList(postData);
  if (res.code === 20000) {
    moduleALlList.value = res.data.array;
  }
};
const addModule = async (val: any) => {
  componentsIndex.value = val;
  await getComponentList();
  // console.log(currentModule[val]);
  moduleList.value = currentModule[val];
  configurationRef.value?.openDialog();
};
const emits = defineEmits(["refresh"]);
const saveConfig = async () => {
  let newDefaultComponent = defaultComponent.value.filter((item: { code: any }) => item.code);
  // console.log(newDefaultComponent, "newDefaultComponent");
  let postData = {
    layoutType: layoutData.value.layoutType,
    portalType: layoutData.value.portalType,
    componentThemeType: layoutData.value.componentThemeType, //组件样式
    layout: {
      components: newDefaultComponent,
      layoutId: layoutData.value.layout.layoutId,
      layoutType: layoutData.value.layout.layoutType,
      orgnizeId: layoutData.value.layout.orgnizeId,
      portalType: layoutData.value.layout.portalType,
      staffId: layoutData.value.layout.staffId,
      template: layoutData.value.layout.template
    },
    layoutId: layoutData.value.layoutId,
    layoutThemeType: layoutData.value.layoutThemeType //布局主题类型
  };
  let res = await portalEdit(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "保存成功" });
    mittBus.emit("closeBtnLoading", false);
    emits("refresh");
  }
};
mittBus.on("saveWorkbenchConfig", (val: any) => {
  if (val) {
    saveConfig();
  }
});
watch(
  () => props.components,
  () => {
    defaultComponent.value = props.components;
  },
  { immediate: true }
);
watch(
  () => props.layoutData,
  () => {
    layoutData.value = props.layoutData;
  },
  { immediate: true }
);
onUnmounted(() => {
  mittBus.all.delete("saveWorkbenchConfig");
});
</script>

<style scoped lang="scss">
.defalutColumnsOne {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  .layoutCompont_header {
    height: 589px;
    width: 100%;
    margin-bottom: 10px;
    .headerBox {
      width: 100%;
      flex: 1;

      .location1 {
        height: 289px;
      }
      .location2,
      .location3 {
        margin-top: 10px;
        width: 884px;
        height: 140px;
      }
      .location4 {
        flex: 1;
        height: 589px;
      }

      .headerBox_left {
        width: 884px;
        margin-right: 10px;
        flex-direction: column;
      }
      .headerBox_right {
        width: 356px;
      }
    }
  }
  .layoutCompont_footer {
    height: 526px;
    flex-wrap: wrap;
    .footerBox {
      width: 100%;
      flex: 1;
      flex-wrap: wrap;
      .location5,
      .location6,
      .location7,
      .location8 {
        width: 620px;
        height: 258px;
      }
      .location5,
      .location7 {
        margin-right: 10px;
      }
      .location7,
      .location8 {
        margin-top: 10px;
      }
    }
  }
  .location {
    position: relative;
    overflow: hidden;
    border-radius: 6px;
    background: #fff;
    display: flex;
    align-items: center;
    justify-content: center;
    .component {
      pointer-events: none;
    }
  }
  .location4 {
    min-width: 390px;
  }
  .default_btn {
    width: 205px;
    height: 44px;
    background: #ffffff;
    box-shadow: 0px 2px 10px 0px rgba(0, 0, 0, 0.08);
    border-radius: 22px;
    border: 1px solid #dcdcdc;
    color: #2e65df;
    font-size: 14px;
    cursor: pointer;
  }
  .operation_btn {
    position: absolute;
    right: 4px;
    top: 4px;
    .edit,
    .delete {
      cursor: pointer;
      width: 28px;
      height: 28px;
    }
  }
}
:deep(.applicationDialog) {
  .el-dialog__body {
    padding: 0;
  }
}
</style>
