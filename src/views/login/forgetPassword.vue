<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-17 14:58:40
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-03 11:58:49
 * @Description: 
 * @FilePath: \ztportal-web\src\views\login\forgetPassword.vue
 * 
-->
<template>
  <div class="input-format">
    <div class="getBack flex-box flex-ver-left flex-ver-v">
      <el-icon @click="backtrack('account')" :size="20" color="#333333" style="margin-left: 31px">
        <ArrowLeftBold />
      </el-icon>
      <div class="getBack_text">找回密码</div>
      <div></div>
    </div>
    <t-layout-page>
      <t-layout-page-item>
        <t-form ref="forgetPassword" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1" @handle-event="handleEvent">
          <template #btnNext>
            <div>
              <el-button type="primary" class="nextBtn" size="default" :loading="loading" @click="nextStep">下一步</el-button>
            </div>
            <!-- <div class="flex-ver-h-left flex-box widthAll">
              <el-button type="primary" class="nextText" size="default" text @click="forgetAccountHint">忘记登录账号</el-button>
            </div> -->
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts" name="forgetPassword">
// import { ElMessage } from "element-plus";
// import { showMessage } from "@/utils/element";
import { reactive, ref } from "vue";
import { isvalidatePhone } from "@/utils/validate";
import { useUserStore } from "@/store/modules/user";
import { useGlobalStore } from "@/store/modules/global";
import { captcha } from "@/api/login";
const userStore = useUserStore();
const globalStore = useGlobalStore();

//手机号校验
const validatorPhone = (rule: { message: string | undefined }, value: string, callback: any) => {
  console.log(isvalidatePhone(value), 123);
  if ((value && !isvalidatePhone(value)) || !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const loading = ref(false);
// 下一步
const nextStep = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    loading.value = true;
    let postData = {
      phone: formOpts.formData.phone,
      type: 102
    };
    let data = await captcha(postData).catch(() => {
      loading.value = false;
    });

    if (data.code === 20000) {
      // console.log(data);
      loading.value = false;
      userStore.setUserState("userPhone", formOpts.formData.phone);
      backtrack("resetPassword");
    } else {
      loading.value = false;
    }
  });
};
// 忘记账号提示
// const forgetAccountHint = () => {
//   // this.$message.closeAll();
//   showMessage({ showClose: true, type: "info", message: "请联系系统管理员找回" });
//   // ElMessage({ type: "message", message: "请联系系统管理员找回" });
// };
const formOpts: any = reactive({
  labelPosition: "top",
  ref: null,
  formData: {
    phone: null
  },
  fieldList: [
    {
      labelRender: () => {
        return h("div", { class: "phone_label" }, { default: () => "请输入您的登录手机号码" });
      },
      label: "手机号码",
      value: "phone",
      type: "input",
      comp: "el-input",
      event: "phone",
      bind: { maxlength: 11 }
    }
  ],
  rules: {
    phone: [{ message: "请输入正确的手机号码", trigger: "blur", validator: validatorPhone }]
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
const reload: Function = inject("reload") as Function;
const backtrack = (value: string) => {
  globalStore.setGlobalState("loginOption", value);
  reload();
};
</script>

<style scoped lang="scss">
:deep(.t_layout_page) {
  padding: 7px;
  margin-top: 70px;

  .phone_label {
    font-size: 18px;
    font-weight: 600;
    color: $font-wold-color;
  }

  .el-form--default.el-form--label-top .el-form-item .el-form-item__label {
    margin-bottom: 22px;
  }

  .nextBtn {
    width: 340px;
    height: 48px;
    background: $primary-color;
    border-radius: 6px;
    margin-top: 36px;
  }

  .nextText {
    margin-top: 9px;
    font-size: 12px;
  }

  .flex-box {
    flex-wrap: wrap;
  }
}

:deep(.t_layout_page .footer_btn) {
  margin-left: 0;
}
</style>
