<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-17 11:31:48
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2024-03-21 10:29:59
 * @Description: 
 * @FilePath: /ztportal-web/src/views/login/qrCode.vue
 * 
-->
<template>
  <!-- 扫描登录 -->
  <div class="input-format">
    <div class="qrcodeBox" @click="switchLogin('account')">
      <img src="@/assets/login/login_scanQrcode.png" class="qrcode" />
    </div>
    <div class="login_qrText">
      <div class="text_theme">扫码登录</div>
      <div class="text_headline">请使用中天控股App扫码二维码</div>
      <qrcode-vue :value="codeValue" size:400 class="qrcodeImg mt42"></qrcode-vue>
    </div>
  </div>
</template>

<script lang="ts" setup>
// import { defineComponent, reactive, ref } from "vue";
import { useGlobalStore } from "@/store/modules/global";
import QrcodeVue from "qrcode.vue";
import { temporaryCode, codeLogin } from "@/api/login";
import { useUserStore } from "@/store/modules/user";
import { setToken } from "@/utils/cookies";
import { useRouter } from "vue-router";
import { ElNotification } from "element-plus";
import { getTimeState } from "@/utils";

const globalStore = useGlobalStore();
const userStore = useUserStore();
const reload: Function = inject("reload") as Function;
const switchLogin = (value: string) => {
  globalStore.setGlobalState("loginOption", value);
  reload();
};
let timer: any = null;
let threeTimer: any = null;
const codeValue = ref("");
const router = useRouter();
//获取临时二维码
const getTemporaryCode = async () => {
  let res = await temporaryCode();
  if (res.code === 20000) {
    codeValue.value = res.data.value;
    setTimeout(() => {
      judgeCodeLogin();
      if (!threeTimer) {
        threeTimer = setInterval(() => {
          getTemporaryCode();
        }, 180000);
      }
    }, 500);
  }
};
const judgeCodeLogin = () => {
  //每三秒执行一次 判断是否登录
  getCodeLogin();
};
//判断是否二维码登录
const getCodeLogin = async () => {
  let postData = {
    code: codeValue.value
  };
  let data = await codeLogin(postData);
  // .catch((res: any) => {
  //   // 50003 未登录 关闭定时器 重新请求二维码
  //   if (res.code === 50003) {
  //     timer = null;
  //     timer = setTimeout(() => {
  //       getCodeLogin();
  //     }, 3000);
  //   }
  // });
  if (data?.code === 20000) {
    clearInterval(timer);
    clearInterval(threeTimer);
    timer = null;
    threeTimer = null;
    setToken(data.data.token);
    userStore.setUserState("token", data.data.token);
    userStore.setUserState("userInfo", data.data);
    setTimeout(() => {
      router.push({ path: "/workbench" });
      ElNotification({
        title: getTimeState(),
        message: "欢迎登录",
        type: "success",
        duration: 2000
      });
    }, 500);
  } else if (data?.code === 50003) {
    timer = setTimeout(() => {
      getCodeLogin();
    }, 3000);
  }
};
onMounted(() => {
  getTemporaryCode();
});
onUnmounted(() => {
  clearInterval(timer);
  clearInterval(threeTimer);
});
</script>

<style scoped lang="scss">
.qrcodeImg {
  width: 203px !important;
  height: 205px !important;
}
</style>
