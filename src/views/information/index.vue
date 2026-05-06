<template>
  <div class="information mt10 flex-box flex-direction-c">
    <div class="flex-box flx-just-start pointer" @click="toBack">
      <el-icon color="#999" class="back mr10"><ArrowLeft /></el-icon>返回
    </div>
    <div class="main flex-box">
      <div v-if="changePass === 0">
        <div class="flex-box">
          <div class="avater">
            <uploadOne v-model:imgUrl="formInline.img" :class="'avatar-uploader'"></uploadOne>
            <img v-if="formInline.img" src="@/assets/home/userEdit.png" alt="" class="userEdit" />
          </div>
          <div>
            <div class="color-333 font16">{{ userInfo.name }}</div>
            <div class="color-666 font12 mt5">{{ userInfo.organizeName }}</div>
            <div class="color-999 font12 mt5">{{ userInfo.companyName }} - {{ userInfo.organizeName }}</div>
          </div>
        </div>
        <div class="title">个人信息</div>
        <el-form :model="formInline" label-width="100px" ref="formInlineRef">
          <el-form-item label="手机号">
            <el-input class="w400" v-model="formInline.phone" disabled />
          </el-form-item>
          <el-form-item label="上次登录时间">
            <el-input class="w400" v-model="lastLoginTime" disabled />
          </el-form-item>
          <el-form-item label="座机" prop="areaCode" :rules="[{ trigger: 'blur' }]">
            <div class="flex-box flex-ver-v">
              <div class="flex-box flex-ver-v w150">
                <el-input v-model="formInline.areaCode" placeholder="请输入区号" maxlength="10" />
                <span class="spaceCharacter">-</span>
              </div>

              <el-input class="w250" v-model="formInline.landLine" placeholder="请输入座机号" maxlength="20" />
            </div>
          </el-form-item>
        </el-form>
        <div class="title">登录设置</div>
        <el-form :model="formInline" label-width="100px">
          <el-form-item label="登录密码">
            <el-input class="w400" type="password" disabled v-model="formInline.password" />
            <span class="change" @click="passChange">修改</span>
          </el-form-item>
          <el-form-item label="默认打开门户">
            <el-select class="w400" v-model="organizeId" @change="setUserConfigEdit()">
              <el-option v-for="(item, index) in optionList" :key="index" :label="item.name" :value="item.organizeId" />
            </el-select>
            <!-- <span class="change" @click="setUserConfigEdit">修改</span> -->
          </el-form-item>
        </el-form>
        <el-button class="save" type="primary" :loading="loading" @click="submitSave(formInlineRef)">保存</el-button>
      </div>
      <!-- <div class="change-one" v-if="changePass === 1">
        <div class="change-title">密码设置</div>
        <el-form ref="changeFormRef" :model="changeForm" :rules="rules" label-width="100px">
          <el-form-item label="输入手机号" prop="phone">
            <el-input class="w400" maxlength="11" v-model="changeForm.phone" @input="e => filterNum('phone', e)" />
            <el-button class="ml10" :disabled="sms.disabled" link @click="sendCode" type="primary">{{ sms.text }}</el-button>
          </el-form-item>
          <el-form-item label="输入验证码" prop="code">
            <el-input class="w400" v-model="changeForm.code" @input="e => filterNum('code', e)" />
          </el-form-item>
        </el-form>
        <el-button class="save" type="primary" :loading="loading" @click="nextSave(changeFormRef, 2)">下一步</el-button>
      </div> -->
      <!--  -->
      <div class="change-one" v-if="changePass === 1">
        <div class="change-title">密码设置</div>
        <el-form ref="changePassRef" :model="changeForm" :rules="rules" label-width="100px">
          <el-form-item label="输入旧密码" prop="oldPassword">
            <el-input class="w400" type="password" show-password v-model="changeForm.oldPassword" />
          </el-form-item>
          <el-form-item label="输入新密码" prop="password">
            <el-input class="w400" type="password" show-password v-model="changeForm.password" />
          </el-form-item>
          <el-form-item label="确认新密码" prop="confirmPassword">
            <el-input class="w400" type="password" show-password v-model="changeForm.confirmPassword" />
          </el-form-item>
        </el-form>
        <el-button class="save" type="primary" :loading="loading" @click="saveFinally(changePassRef)">保存</el-button>
      </div>
      <!-- <div>
        <tMap></tMap>
      </div> -->
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from "vue";
import { FormInstance, FormRules } from "element-plus";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { ArrowLeft } from "@element-plus/icons-vue";
import { isvalidatePhone, isvalidatePassword } from "@/utils/validate";
import { useUserStore } from "@/store/modules/user";
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
import { resetPassword, authEdit, userConfigInfo, userConfigEdit } from "@/api/login";
import { myPortalList } from "@/api/home";
import md5 from "js-md5";
import uploadOne from "@/components/uploadOne/index.vue";
// import tMap from "@/components/TMap/index.vue";
const router = useRouter();
const store = useUserStore();
const { userInfo } = storeToRefs(store);
const formInline = reactive({
  img: userInfo.value.avatar,
  phone: userInfo.value.phone,
  areaCode: userInfo.value.areaCode,
  landLine: userInfo.value.landLine,
  // email: userInfo.value.email,
  // time: "",
  password: "***********"
});
const lastTime = ref();
// const areaCode = ref();
// const landLine = ref();
const formInlineRef = ref<FormInstance>();
const userStore = useUserStore();
lastTime.value = userInfo.value.lastLoginTime;
const lastLoginTime = ref();
lastLoginTime.value = parseTime(lastTime.value, "{y}-{m}-{d} {h}:{i}:{s}");
const loading = ref(false);
const organizeId = ref();
const portalType = ref();
const userConfigId = ref();
const optionList = ref();
// 获取用户配置详情
const getUserConfigInfo = () => {
  userConfigInfo().then((res: any) => {
    portalType.value = res.data.portalType;
    // portalType101 103 取列表里organizeId  负责直接取organizeId
    if (res.data.portalType === 101 || res.data.portalType === 103) {
      let organizeIdList = optionList.value.filter((item: any) => item.portalType === res.data.portalType);
      organizeId.value = organizeIdList[0]?.organizeId;
    } else {
      organizeId.value = res.data.organizeId;
    }
    userConfigId.value = res.data.userConfigId;
  });
};
// 获取门户列表
const getMyPortalList = () => {
  myPortalList().then((res: any) => {
    optionList.value = res.data.array;
    getUserConfigInfo();
  });
};

// 用户配置表编辑
const setUserConfigEdit = () => {
  let postData;
  portalType.value = optionList.value.filter((item: any) => item.organizeId === organizeId.value)[0]?.portalType;
  console.log(portalType.value, organizeId.value);
  if (portalType.value === 102) {
    postData = { userConfigId: userConfigId.value, portalType: portalType.value, organizeId: organizeId.value };
  } else {
    postData = { userConfigId: userConfigId.value, portalType: portalType.value };
  }

  userConfigEdit(postData).then(() => {
    getUserConfigInfo();
    $ElMessage.success({
      message: "修改成功"
    });
  });
};
const passChange = () => {
  changePass.value = 1;
  // store.setUserState("name", "https://oss.zhihanyun.com/1595388363923_default_avatar.png");
};
const submitSave = async (formEl: FormInstance | undefined) => {
  if (!formEl) return;
  loading.value = true;
  await formEl.validate(async (valid: any) => {
    if (valid) {
      console.log("submit!");
      let postData = {
        avatar: formInline.img,
        areaCode: formInline.areaCode || "\u00A0",
        landLine: formInline.landLine || "\u00A0"
      };
      let res = await authEdit(postData);
      if (res.code === 20000) {
        await userStore.GetInfo();
        loading.value = false;
        $ElMessage.success({
          message: "修改成功"
        });
      }
    } else {
      loading.value = false;
      console.log("error submit!");
    }
  });
};

//手机号校验
const validatorPhone = (rule: any, value: string, callback: any) => {
  if ((value && !isvalidatePhone(value)) || !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
// 密码校验
const validatorPassword = (rule: any, value: string, callback: any) => {
  if ((value && !isvalidatePassword(value)) || !value) {
    callback(new Error("请输入正确密码"));
  } else {
    callback();
  }
};
// 再次输入新密码密码校验
const validatorConfirmPassword = (rule: any, value: string, callback: any) => {
  // 获取第一次输入的密码值
  const firstPassword = changeForm.password;
  // 检查再次输入的密码是否为空
  if (firstPassword.length === 0) {
    callback(new Error("请先输入新密码"));
  } else if (!value) {
    callback(new Error("请再次输入新密码"));
  }
  // 检查再次输入的密码与第一次输入的密码是否相同
  else if (value !== firstPassword) {
    callback(new Error("两次输入的密码不一致"));
  } else {
    callback();
  }
};
// 座机号校验 有区号 座机号必填
// const validateLandLine = (rule: any, value: string, callback: any) => {
//   if (formInline.areaCode && !validatNumber10(formInline.areaCode)) {
//     callback(new Error("请输入正确的区号"));
//   } else if (formInline.landLine && !validatNumber10(formInline.landLine, 19)) {
//     callback(new Error("请输入正确的座机号"));
//   } else if (formInline.areaCode && !formInline.landLine) {
//     callback(new Error("请输入座机号"));
//   } else if (!formInline.areaCode && formInline.landLine) {
//     callback(new Error("请输入区号"));
//   } else {
//     callback();
//   }
// };
const changePass = ref(0);
interface RuleForm {
  code: string;
  phone: string;
  password: string;
  confirmPassword: string;
  oldPassword: string;
}
const changeForm = reactive({
  code: "",
  phone: "",
  password: "",
  confirmPassword: "",
  oldPassword: ""
});

const toBack = () => {
  if (changePass.value === 0) {
    router.go(-1);
  } else {
    changePass.value--;
    changeForm.phone = "";
    changeForm.code = "";
  }
};
const rules = reactive<FormRules<RuleForm>>({
  phone: [{ required: true, message: "请输入正确的手机号码", trigger: "blur", validator: validatorPhone }],
  code: [{ required: true, message: "请输入验证码", trigger: "blur" }],
  password: [
    {
      required: true,
      message: "密码6-20位，必须数字、大小写字母以及特殊字符中至少三种",
      validator: validatorPassword,
      trigger: "blur"
    }
  ],
  confirmPassword: [{ required: true, validator: validatorConfirmPassword, trigger: "blur" }],
  oldPassword: [{ required: true, message: "请输入旧密码", trigger: "blur" }]
});
// const sms = reactive({
//   disabled: false,
//   total: 60,
//   count: 0,
//   text: "发送验证码"
// });
// const timerHandler = () => {
//   sms.count = sms.total;
//   sms.disabled = true;
//   let timer = setInterval(() => {
//     if (sms.count > 1 && sms.count <= sms.total) {
//       sms.count--;
//       sms.text = `${sms.count}秒后重新发送`;
//     } else {
//       sms.text = "发送验证码";
//       sms.disabled = false;
//       clearInterval(timer);
//     }
//   }, 1000);
// };
// const sendCode = () => {
//   if (changeForm.phone === "") {
//     $ElMessage.error({ message: "请输入手机号码！" });
//   } else {
//     captcha({ phone: changeForm.phone, type: 102 }).then(() => {
//       $ElMessage.success({
//         message: "发送成功"
//       });
//       timerHandler();
//     });
//   }
// };
// 第二步保存
// const changeFormRef = ref<FormInstance>();
// const nextSave = async (formEl: FormInstance | undefined, index: number) => {
//   if (!formEl) return;
//   loading.value = true;
//   await formEl.validate(valid => {
//     if (valid) {
//       loading.value = false;
//       changeForm.password = "";
//       changeForm.oldPassword = "";
//       changePass.value = index;
//     } else {
//       loading.value = false;
//     }
//   });
// };
// 最后保存
const changePassRef = ref<FormInstance>();
const saveFinally = async (formEl: FormInstance | undefined) => {
  if (!formEl) return;
  loading.value = true;
  await formEl.validate(valid => {
    if (valid) {
      if (changeForm.oldPassword === "" || changeForm.password === "") {
        $ElMessage.error({ message: "请输入密码" });
        loading.value = false;
        return;
      }
      let params = {
        oldPassword: md5(changeForm.oldPassword).toUpperCase(),
        password: md5(changeForm.password).toUpperCase()
      };
      resetPassword(params)
        .then((res: any) => {
          loading.value = false;
          if (res.code === 20000) {
            $ElMessage.success({
              message: "修改成功"
            });
            userStore.FedLogOut();
            window.location.href = import.meta.env.VITE_APP_ENV === "development" ? "/#/login" : "/#/login";
            toBack();
          } else {
            $ElMessage.error({
              message: "密码不正确"
            });
          }
        })
        .catch(() => {
          loading.value = false;
        });
    } else {
      loading.value = false;
    }
  });
};
onMounted(() => {
  getMyPortalList();
});
</script>

<style scoped lang="scss">
.information {
  width: 1430px;
  margin: auto;
  padding: 10px 0 20px 0;
  margin-top: 10px;
  background: var(--el-color-white);
  border-radius: 6px;
  .back {
    width: 26px;
    height: 26px;
    background: #ffffff;
    border-radius: 4px;
    border: 1px solid #e9e9e9;
    margin-left: 20px;
  }
  .main {
    margin-top: 36px;
    margin-left: 45px;
    .spaceCharacter {
      padding: 0 10px;
    }
  }
  .avater {
    width: 70px;
    height: 70px;
    border-radius: 50%;
    margin-right: 20px;
    position: relative;
    .userEdit {
      position: absolute;
      right: 0;
      bottom: 0px;
      width: 16px;
      height: 16px;
      cursor: pointer;
    }
  }
  .title {
    font-size: 16px;
    font-family: PingFangHK-Medium, PingFangHK;
    font-weight: 500;
    color: #333333;
    margin-top: 30px;
    margin-bottom: 20px;
  }
  .w400 {
    width: 400px;
  }
  .w250 {
    width: 250px;
  }
  .w150 {
    width: 150px;
  }
  .change {
    margin-left: 10px;
    color: #2e65df;
    cursor: pointer;
  }
  .save {
    width: 120px;
    background: var(--el-color-primary);
    margin-top: 70px;
  }
  .change-one {
    .back {
      font-weight: 600;
      cursor: pointer;
    }
    .change-title {
      font-size: 18px;
      font-family: PingFangHK-Medium, PingFangHK;
      font-weight: 500;
      color: #333333;
      margin-top: 40px;
      margin-left: 20px;
      margin-bottom: 20px;
    }
  }
  .img {
    width: 18px;
    height: 18px;
    margin-right: 10px;
  }
}
</style>
