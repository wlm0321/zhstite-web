<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-23 11:54:38
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-08-26 16:02:54
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Tabs\components\Maximize.vue
 * 
-->
<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-08-29 14:50:34
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Tabs\components\Maximize.vue
 * 
-->
<template>
  <el-divider direction="vertical" />
  <div @click="maximize" class="tabs_icon">
    <el-tooltip effect="dark" :content="$t('tabs.maximize')" placement="bottom">
      <el-icon><FullScreen /></el-icon>
    </el-tooltip>
  </div>
</template>

<script setup lang="ts">
import { useGlobalStore } from "@/store/modules/global";
const globalStore = useGlobalStore();
import { useI18n } from "vue-i18n";
const { t } = useI18n();
let $t = t;
// maximize current page
const maximize = () => {
  globalStore.setGlobalState("maximize", !globalStore.maximize);
};
</script>
