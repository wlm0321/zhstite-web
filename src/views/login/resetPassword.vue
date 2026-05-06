<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-21 10:34:52
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-11 14:23:22
 * @Description: 
 * @FilePath: \ztportal-web\src\views\login\resetPassword.vue
 * 
-->
<template>
  <div class="resetPassword input-format">
    <div class="getBack flex-box flex-ver-left flex-ver-v">
      <el-icon @click="backtrack('forgetPassword')" :size="20" color="#333333" style="margin-left: 31px">
        <ArrowLeftBold />
      </el-icon>
      <div class="getBack_text">重置密码</div>
      <div></div>
    </div>
    <!-- 发送文案 -->
    <div class="reset_head">
      <div>
        验证码已发送至<span class="phone">{{ userPhone }}</span>
      </div>
      <div>请输入收到的验证码进行密码重置</div>
    </div>
    <!-- 密码 -->
    <t-layout-page>
      <t-layout-page-item>
        <t-form
          ref="forgetPassword"
          v-model="formResetOpts.ref"
          :formOpts="formResetOpts"
          :widthSize="1"
          @handle-event="handleEvent"
        >
          <template #captcha>
            <div class="flex-box flex-between flex-ver-v widthAll">
              <el-input
                v-model="formResetOpts.formData.captcha"
                placeholder="请输入验证码"
                autocomplete="new-password"
              ></el-input>
              <el-button :disabled="codedisObj.codeDisabled" type="primary" class="sendBtn" size="default" @click="sendVerCode">{{
                sendText
              }}</el-button>
            </div>
          </template>
          <template #btnNext>
            <div class="widthAll resetBtnText">密码6-20位，必须带大小写字母</div>
            <div class="flex-box flex-ver widthAll">
              <el-button type="primary" class="nextBtn" size="default" :loading="loading" @click="nextStep">下一步</el-button>
            </div>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>
<script setup lang="ts" name="resetPassword">
import { ref } from "vue";
import { useGlobalStore } from "@/store/modules/global";
import { useUserStore } from "@/store/modules/user";
import { isvalidatePassword } from "@/utils/validate";
import { forgetPasswordApi, captcha } from "@/api/login";
import md5 from "js-md5";

const globalStore = useGlobalStore();
const userStore = useUserStore();
const userPhone = computed(() => userStore.userPhone || "");
const loading = ref(false);
let sendText = ref("60s后获取");
let sendNum: number = 60;
let timer: any = null;
const codedisObj = reactive({
  codeDisabled: true,
  codeMsg: "重新发送"
});
//校验规则
const validatorPassword = (rule: any, value: string, callback: any) => {
  if ((value && !isvalidatePassword(value)) || !value) {
    callback(new Error("请输入正确密码"));
  } else if (
    formResetOpts.formData.password &&
    formResetOpts.formData.newPassword &&
    formResetOpts.formData.password !== formResetOpts.formData.newPassword
  ) {
    //两次密码校验
    callback(new Error("密码不一致"));
  } else {
    callback();
  }
};
// 下一步
const nextStep = () => {
  formResetOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    loading.value = true;
    let postData = {
      captcha: formResetOpts.formData.captcha,
      password: md5(formResetOpts.formData.newPassword).toUpperCase(),
      phone: userPhone.value
    };
    console.log(postData);
    let data = await forgetPasswordApi(postData).catch(() => {
      loading.value = false;
    });
    if (data.code === 20000) {
      loading.value = false;
      backtrack("resetSuccess");
    } else {
      loading.value = false;
    }
    // console.log(postData, "postData");
  });
};
//密码表单
const formResetOpts: any = reactive({
  labelPosition: "left",
  ref: null,
  formData: {
    captcha: null,
    password: null,
    newPassword: null
  },
  fieldList: [
    {
      value: "captcha",
      event: "captcha",
      slotName: "captcha",
      bind: { maxlength: 6 }
    },
    {
      label: "新密码",
      value: "password",
      type: "password",
      event: "password",
      comp: "el-input"
    },
    {
      label: "确认密码",
      value: "newPassword",
      type: "password",
      event: "newPassword",
      comp: "el-input"
    }
  ],
  rules: {
    verificationCode: [{ required: true, message: "请输入验证码", trigger: "blur" }],
    password: [
      {
        required: true,
        // message: "请输入正确密码",
        trigger: "blur",
        validator: validatorPassword,
        bind: { maxlength: 20, minlength: 6 }
      }
    ],
    newPassword: [
      {
        required: true,
        // message: "请输入正确密码",
        validator: validatorPassword,
        trigger: "blur",
        bind: { maxlength: 20, minlength: 6 }
      }
    ]
  },
  btnSlotName: "btnNext"
});
// 触发事件
const handleEvent = (type: any, val: any) => {
  switch (type) {
    case "phone":
      console.log("checkbox", val, type);
      break;
  }
};
// 返回
const backtrack = (value: string) => {
  globalStore.setGlobalState("loginOption", value);
};

// 发送验证码
const sendVerCode = async () => {
  let postData = {
    phone: userPhone.value,
    type: 102
  };
  let data = await captcha(postData);
  if (data.code === 20000) {
    countDown();
  }
};
//验证码倒计时
const countDown = () => {
  const Countdown = 60;
  // console.log(!timer);
  if (!timer) {
    sendNum = Countdown;
    timer = setInterval(() => {
      if (sendNum > 0 && sendNum <= 60) {
        sendNum--;
        sendText.value = sendNum + "S后获取";
      } else {
        clearInterval(timer);
        timer = null;
        sendText.value = codedisObj.codeMsg;
        codedisObj.codeDisabled = false;
      }
    }, 1000);
  }
};
onMounted(() => {
  countDown();
});
</script>

<style scoped lang="scss">
.resetPassword {
  .reset_head {
    margin-top: 33px;
    text-align: left;
    margin-left: 31px;
    font-size: 18px;
    color: $font-wold-color;
    font-weight: 600;
    line-height: 27px;

    .phone {
      margin-left: 5px;
      color: #2e65df;
    }
  }

  :deep(.t_layout_page) {
    margin-top: -2px;
    padding: 0 7px 7px 7px;

    .el-form-item__label {
      display: none;
      margin: 0;
      padding: 0;
    }

    .el-form-item__content {
      margin: 0 !important;
    }

    .sendBtn {
      width: 89px;
      height: 40px;
      background: #6c94ec;
      border-radius: 2px;
      margin-left: 8px;
    }
    .footer_btn {
      flex-wrap: wrap;
      .resetBtnText {
        margin-top: -11px;
        text-align: left;
        font-weight: 400;
        color: rgba(0, 0, 0, 0.25);
        font-size: 12px;
        margin-bottom: 26px;
      }
      .nextBtn {
        width: 340px;
        height: 48px;

        background: $primary-color;
        border-radius: 6px;
      }
    }
  }
}
:deep(.t_layout_page .footer_btn) {
  margin-left: 0;
}
</style>
