<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-07-15 16:38:55
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-22 17:01:54
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\metting\components\signMeeting.vue
 * 
-->
<template>
  <div class="signMeeting">
    <mettingRecordInfo v-if="isShow"></mettingRecordInfo>
  </div>
</template>

<script setup lang="ts">
import mettingRecordInfo from "@/views/h5/metting/mettingRecordInfo.vue";
import { getH5Token } from "@/utils/cookies";
import { showToast } from "vant";
const isShow = ref(false);
//是否跳转登录
const ifJumpLogin = () => {
  if (!getH5Token()) {
    showToast("请登录中天控股App扫码签到");
  } else {
    isShow.value = true;
  }
};
onMounted(() => {
  console.log("onMounted signMeeting");
  ifJumpLogin();
});
</script>

<style scoped lang="scss"></style>
