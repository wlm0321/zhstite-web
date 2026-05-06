<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-24 09:37:53
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-08-25 09:08:57
 * @Description: 
 * @FilePath: \ztportal-web\src\views\home\components\newsBulletin.vue
 * 
-->
<template>
  <div class="newsBulletin flex-box flex-between">
    <!-- 新闻公告 -->
    <div class="bulletinLeft">
      <bulletinLeft></bulletinLeft>
    </div>
    <div class="bulletinRight">
      <bulletinRight></bulletinRight>
    </div>
  </div>
</template>

<script setup lang="ts" name="newsBulletin">
// import { defineComponent, reactive, ref } from "vue";
import bulletinLeft from "./bulletinLeft.vue";
import bulletinRight from "./bulletinRight.vue";
</script>

<style scoped lang="scss">
.newsBulletin {
  width: 100%;
  .bulletinLeft,
  .bulletinRight {
    height: 333px;
    background: var(--el-color-white);
    border-radius: 6px;
  }
  .bulletinLeft {
    width: 997px;
  }
  .bulletinRight {
    width: 413px;
  }
}
</style>
