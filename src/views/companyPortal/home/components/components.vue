<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-11 15:30:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-18 10:14:07
 * @Description: 
 * @FilePath: \ztportal-web\src\views\companyPortal\home\components\components.vue
 * 
-->
<template>
  <div class="compontent" v-bind="$attrs">
    <template v-for="(item, name) in slots" :key="name">
      <slot :name="name" class="div" />
    </template>
  </div>
</template>

<script setup lang="ts">
import { useSlots } from "vue";
const slots = useSlots();
</script>

<style scoped lang="scss">
.compontent {
  width: 100%;
}
</style>
