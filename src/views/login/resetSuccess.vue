<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-22 15:04:04
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-08-22 16:11:04
 * @Description: 
 * @FilePath: \ztportal-web\src\views\login\resetSuccess.vue
 * 
-->
<template>
  <div class="resetSuccess input-format">
    <div class="resetImg flex-box flex-ver">
      <img src="@/assets/login/resetSuccess.png" alt="" class="resetSuccess" />
    </div>
    <div class="succcess_text">您的密码已重置成功！</div>
    <div class="succcess_btn">
      <el-button type="primary" size="default" class="nextBtn" @click="bakeHome">返回登录</el-button>
    </div>
    <div class="footer_text">
      <span class="countDown">{{ countDown }}</span
      >秒后系统自动返回首页
    </div>
  </div>
</template>

<script setup lang="ts">
import { useGlobalStore } from "@/store/modules/global";
let countDown = ref(6);
const globalStore = useGlobalStore();
let timer: any = null;
const rollback = () => {
  timer = setInterval(() => {
    countDown.value--;
    if (!countDown.value) {
      clearInterval(timer);
      timer = null;
      bakeHome();
    }
  }, 1000);
};
const bakeHome = () => {
  globalStore.setGlobalState("loginOption", "account");
};
onMounted(() => {
  rollback();
});
</script>

<style scoped lang="scss">
.resetSuccess {
  .resetImg {
    margin-top: 59px;
    margin-bottom: 24px;
    height: 146px;
    width: 100%;

    .resetSuccess {
      height: 146px;
      width: 146px;
    }
  }

  .succcess_text {
    font-weight: 600;
    color: $font-wold-color;
    line-height: 25px;
    margin-bottom: 61px;
    font-size: 28px;
  }

  .nextBtn {
    width: 340px;
    height: 48px;
    background: var(--el-color-primary);
    border-radius: 6px;
    font-size: 18px;
  }

  .footer_text {
    margin-top: 16px;
    font-weight: 400;
    color: val(--el-menu-hover-text-color);
    font-size: 12px;

    .countDown {
      margin-right: 2px;
      color: var(--el-color-primary);
    }
  }
}
</style>
