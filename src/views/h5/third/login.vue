<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-06-05 16:12:06
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-16 09:32:31
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\third\login.vue
 * 
-->
<template>
  <div class="third flex-box" ref="thirdRef">
    <div class="thirdLoginBox">
      <img src="https://test-bucket.zhihanyun.com/portal/1717576962810_thirdLogin.png" alt="" class="thirdLogin" />
    </div>
    <div class="login_text">欢迎登录</div>
    <div class="login_phone">
      <van-form ref="loginForm">
        <!-- 输入手机号，调起手机号键盘 -->
        <van-field
          v-model="phone"
          type="tel"
          label=""
          placeholder="请输入手机号"
          maxlength="11"
          :rules="[{ required: true, validator: validatorPhone, message: '请输入正确的手机号' }]"
        />
        <!-- 输入手机号，调起手机号键盘 -->
        <van-field
          v-model="verification"
          label=""
          placeholder="请输入短信验证码"
          :rules="[{ required: true, message: '请输入验证码' }]"
        >
          <template #button>
            <van-button :disabled="sms.disabled" size="small" type="primary" hairline plain @click="sendVerification">{{
              sms.text
            }}</van-button>
          </template>
        </van-field>
      </van-form>
    </div>
    <!-- login_btn -->
    <div class="login_btn">
      <van-button
        :disabled="loginDisabled"
        :loading="loginDisabled"
        loading-text="登录中..."
        type="primary"
        @click="register"
        class="btn"
        >登录</van-button
      >
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { showToast } from "vant";
import { unifiedLoginCaptcha, unifiedLoginLogin } from "@/api/H5/unifiedLogin";
import { useRoute, useRouter } from "vue-router";
import { isvalidatePhone } from "@/utils/validate";
const route = useRoute();
const router = useRouter();
const thirdRef = ref();
const loginForm = ref();
const phone = ref();
const verification = ref();
const loginDisabled = ref(false);
const getLogin = async () => {
  let appKey = route.query.appKey;
  let dataId = route.query.dataId;
  if (appKey && dataId) {
    let postData = {
      appKey: appKey,
      dataId: dataId,
      phone: phone.value
    };
    let res = await unifiedLoginCaptcha(postData);
    if (res.code === 20000) {
      showToast({
        message: "发送成功",
        position: "top"
      });
      sms.count = sms.total;
      sms.disabled = true;
      let timer = setInterval(() => {
        if (sms.count > 1 && sms.count <= sms.total) {
          sms.count--;
          sms.text = `${sms.count}秒后重新发送`;
        } else {
          sms.text = "发送验证码";
          sms.disabled = false;
          clearInterval(timer);
        }
      }, 1000);
    }
  } else {
    showToast("请刷新重试");
  }
};
const validatorPhone = (val: any) => {
  if ((val && !isvalidatePhone(val)) || !val) {
    return false;
  } else {
    return true;
  }
};
const sms = reactive({
  disabled: false,
  total: 60,
  count: 0,
  text: "发送验证码"
});
const sendVerification = () => {
  console.log(phone.value);

  if (!phone.value) {
    showToast({ message: "请输入手机号码！", teleport: thirdRef.value });
  } else {
    getLogin();
  }
};
const register = async () => {
  loginForm.value.submit();
  if (phone.value && verification.value) {
    loginDisabled.value = true;
    let appKey = route.query.appKey;
    let dataId = route.query.dataId;
    if (appKey && dataId) {
      let postData = {
        appKey: appKey,
        dataId: dataId,
        phone: phone.value,
        captcha: verification.value
      };
      let res = await unifiedLoginLogin(postData);
      if (res.code === 20000) {
        showToast("登录成功");
        loginDisabled.value = false;
        // 区分 会议二维码登录siginId
        if (route.query.siginId) {
          nextTick(() => {
            router.push({
              //签到详情
              path: "/h5/signMeeting",
              query: {
                id: route.query.siginId
              }
            });
          });
        } else {
          nextTick(() => {
            router.push({
              path: "/h5/third/success"
            });
          });
        }
      } else {
        loginDisabled.value = false;
      }
    }
  }
};
onMounted(() => {});
</script>

<style scoped lang="scss">
.third {
  width: 100%;
  height: 100vh;
  flex-direction: column;
  padding: 0 80px;
  .thirdLoginBox {
    margin: 139px auto 0 auto;
    width: 250px;
    height: 250px;
    .thirdLogin {
      width: 100%;
      height: 100%;
    }
  }
  .login_text {
    margin-top: 117px;
    margin-bottom: 70px;
    height: 43px;
    color: #333333;
    line-height: 43px;
    font-size: 43px;
  }
  :deep(.login_phone) {
    .van-cell {
      padding-left: 0;
      padding-right: 0;
    }
  }
  .login_btn {
    width: 100%;
    height: 106px;
    display: flex;
    flex: 1;
    justify-content: flex-start;
    align-items: flex-end;
    margin-bottom: 169px;
    .btn {
      width: 100%;
      background: #004a9a;
      border-radius: 100px;
    }
  }
  :deep(.van-popup.van-toast) {
    width: max-content !important;
  }
}
</style>
