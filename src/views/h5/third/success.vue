<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-06-07 10:31:56
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-07 10:39:56
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\third\success.vue
 * 
-->
<template>
  <div class="thiredSuccess flex-box">
    <img src="https://test-bucket.zhihanyun.com/portal/1717727688664_thiredSuccess.png" class="thirdSuccImg" alt="" />
    <div class="text">您已登录成功</div>
  </div>
</template>

<script setup lang="ts">
// import { defineComponent, reactive, ref } from "vue";
</script>

<style scoped lang="scss">
.thiredSuccess {
  width: 100%;
  height: 100%;
  flex-direction: column;
  align-items: center;
  .thirdSuccImg {
    width: 300px;
    height: 300px;
    margin-top: 274px;
  }
  .text {
    height: 43px;
    color: #333333;
    line-height: 43px;
    font-size: 43px;
    margin-top: 67px;
  }
}
</style>
