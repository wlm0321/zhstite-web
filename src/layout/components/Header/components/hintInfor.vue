<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-29 11:51:14
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-01 17:22:01
//  * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Header\components\hintInfor.vue
 * 
-->
<template>
  <div class="hintInfor mr40" @click="changeConfigurationSystem()">
    <svgIcon icon-class="icon-a-bianzu2" class="logo_help" v-if="defaultRouter === 'configurationSystem'"></svgIcon>
    <svgIcon icon-class="icon-a-bianzu2" class="logo_help fff" v-else></svgIcon>
  </div>
</template>

<script setup lang="ts" name="hintInfor">
// import { defineComponent, reactive, ref } from "vue";
import { useGlobalStore } from "@/store/modules/global";
import { useRouter } from "vue-router";
const router = useRouter();
const globalStore = useGlobalStore();
const { defaultRouter } = storeToRefs(globalStore);
const changeConfigurationSystem = async () => {
  router.push({
    path: "/help",
    query: {}
  });
};
</script>

<style scoped lang="scss">
.hintInfor {
  width: 26px;
  height: 26px;
  cursor: pointer;
  .logo_help {
    width: 100%;
    height: 26px;
  }
  .fff {
    color: #fff;
  }
}
</style>
