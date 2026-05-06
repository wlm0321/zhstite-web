<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-29 16:57:34
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-24 15:21:26
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\loginSystem\index.vue
 * 
-->
<template>
  <div class="systemHome">
    <!-- tabs标签页 -->
    <Tabs v-model:tabsMenuValue="tabsMenuValue" :tabsMenuList="tabsMenuList" :tabComponents="tabComponents" :type="tabType" />
  </div>
</template>

<script setup lang="ts">
import Tabs from "@/components/Tabs/index.vue";
import { portalConfig } from "@/components/Tabs/type";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { reactive, ref, defineAsyncComponent, Component } from "vue";
const tabType: any = ref("");
const tabsMenuValue = ref("loginSystem");
const tabsMenuList = reactive(
  limitsOperator(
    cloneDeep([
      { title: "登录配置", name: "loginSystem", close: false, code: "084105" },
      { title: "页面管理", name: "pageManage", close: false, code: "641770" },
      { title: "组件样式", name: "moduleStyle", close: false, code: "746339" },
      { title: "门户主题", name: "portalTheme", close: false, code: "558701" }
      // { title: "菜单权限配置", name: "menuPermission ", close: false }
    ])
  )
);

const tabComponents: Record<portalConfig, Component> = {
  loginSystem: defineAsyncComponent(() => import("@/views/system/loginSystem/loginSystem.vue")),
  pageManage: defineAsyncComponent(() => import("@/views/system/loginSystem/pageManage.vue")),
  moduleStyle: defineAsyncComponent(() => import("@/views/system/loginSystem/moduleStyle.vue")),
  portalTheme: defineAsyncComponent(() => import("@/views/system/loginSystem/portalTheme.vue"))
  // menuPermission: defineAsyncComponent(() => import("@/views/system/loginSystem/menuPermission.vue"))
};
</script>

<style scoped lang="scss">
.systemHome {
  height: 100%;
}
</style>
