<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-21 15:05:58
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-17 10:54:58
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\loginSystem\configDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="Dialog" @submit="submitForm">
    <t-layout-page>
      <t-layout-page-item>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
          <template v-if="props.type === 1" #multipleLogin>
            <el-select v-model="formOpts.formData.multipleLogin" class="m-2" placeholder="请选择" size="large">
              <el-option
                v-for="(item, index) in multipleLoginOptions"
                :key="item.label + index"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
          </template>
          <template v-if="props.type === 2" #loginNum>
            <el-input v-model="formOpts.formData.loginNum" placeholder="请输入" />
          </template>
          <template v-if="props.type === 3" #loginTime>
            <el-input v-model="formOpts.formData.loginTime" placeholder="请输入" />
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts" name="ConfigDialog">
import dialogCom from "@/components/dialog/index.vue";
import { loginConfigEdit } from "@/api/System/loginConfig";
import { cloneDeep } from "lodash";
// import { defineComponent, reactive, ref } from "vue";
interface configProps {
  type?: number;
  name?: string;
  row?: rowProps;
}
interface rowProps {
  multipleLogin: number | null;
  loginNum: number | null;
  loginTime: number | null;
  sysConfigId: number | null;
}
// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
let props = withDefaults(defineProps<configProps>(), {
  type: 0,
  name: "",
  row: () => ({
    multipleLogin: null,
    loginNum: null,
    loginTime: null,
    sysConfigId: null
  })
});
//注册emit
const emits = defineEmits(["refresh"]);
const refresh = () => {
  emits("refresh");
};
// 防重复点击
const btnDisabled = ref(false);
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "安全配置", footer: true, footerBtnText: "提交" };
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    // console.log(formOpts.formData, props.row);
    let newData = cloneDeep(formOpts.formData);
    if (props.type === 1) {
      newData.multipleLogin ? 1 : 0;
    }
    btnDisabled.value = true;
    let postData = {
      sysConfigId: props.row.sysConfigId,
      loginNum: props.row.loginNum,
      loginTime: props.row.loginTime,
      multipleLogin: props.row.multipleLogin,
      ...newData
    };
    let res = await loginConfigEdit(postData);
    if (res.code === 20000) {
      btnDisabled.value = false;
      resetForm();
      //刷新页面
      refresh();
    } else {
      btnDisabled.value = false;
    }
    // console.log(postData);
  });
};
// const validateMultipleLogin = (rule: any, value: any, callback: any) => {
//   console.log(value, "value");
//   if (!value) {
//     return callback(new Error("请选择"));
//   }
// };
const resetForm = () => {
  formOpts.formData = { multipleLogin: null, loginNum: null, loginTime: null };
  // 清空校验
  TFormDemo.value?.clearValidate();
  Dialog.value!.dialogVisible = false;
  // Dialog.value? = false;
};

const formOpts: any = reactive({
  labelPosition: "top",
  ref: null,
  formData: {
    multipleLogin: null,
    loginNum: null,
    loginTime: null
  },
  fieldList: [
    {
      labelRender: () => {
        return props.type === 1 ? "是否允许多段同时登录" : null;
      },
      value: "multipleLogin",
      slotName: "multipleLogin"
    },
    {
      labelRender: () => {
        return props.type === 2 ? "输错多次禁止登录数" : null;
      },
      value: "loginNum",
      slotName: "loginNum"
    },
    {
      labelRender: () => {
        return props.type === 3 ? "多次输入禁止登录数据（秒）" : null;
      },
      value: "loginTime",
      slotName: "loginTime"
    }
  ],
  operatorList: [
    // { label: "提交", type: "primary", size: "large", fun: submitForm, disabled: btnDisabled },
    // { label: "取消", size: "large", type: "default", fun: resetForm }
  ],
  rules: {
    multipleLogin: [{ required: true, message: "请选择", trigger: "blur" }],
    loginNum: [{ required: true, message: "请输入", trigger: "blur" }],
    loginTime: [{ required: true, message: "请输入", trigger: "blur" }]
  }
});
const multipleLoginOptions = [
  {
    value: true,
    label: "是"
  },
  {
    value: false,
    label: "否"
  }
];
const changeIsHideItem = () => {
  formOpts.fieldList.map((item: { isHideItem: boolean }, index: number) => {
    if (index + 1 !== props.type) {
      item.isHideItem = true;
    } else {
      item.isHideItem = false;
    }
  });
};
watch(
  () => props.type,
  newValue => {
    if (newValue) {
      getData();
      changeIsHideItem();
    }
  },
  { immediate: true }
);
const openDialog = () => {
  Dialog.value?.openDialog();
  // resetForm();
};
// 回显赋值
const getData = () => {
  let objShow = {};
  switch (props.type) {
    case 1:
      objShow = { multipleLogin: !!props.row.multipleLogin };
      break;
    case 2:
      objShow = { loginNum: props.row.loginNum };
      break;
    case 3:
      objShow = { loginTime: props.row.loginTime };
      break;
  }
  formOpts.formData = objShow;
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss"></style>
