<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-28 11:41:15
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-08-29 15:33:39
 * @Description: 
 * @FilePath: \ztportal-web\src\views\home\components\groupIntro.vue
 * 
-->
<template>
  <div class="groupIntro mt10 flex-box flex-between">
    <!-- 集团简介 -->
    <div class="IntroLeft">
      <introLeft></introLeft>
    </div>
    <!-- 党群 -->
    <div class="IntroRight">
      <IntroRight></IntroRight>
    </div>
  </div>
</template>

<script setup lang="ts" name="groupIntro">
// import { defineComponent ,reactive,ref} from "vue";
import introLeft from "./introLeft.vue";
import IntroRight from "./IntroRight.vue";
</script>

<style scoped lang="scss">
.groupIntro {
  width: 100%;
  .IntroLeft {
    width: 997px;
    height: 331px;
    background: var(--el-color-white);
    border-radius: 6px;
  }
  .IntroRight {
    width: 413px;
    height: 331px;
    background: var(--el-color-white);
    border-radius: 6px;
  }
}
</style>
