<template>
  <dialogCom v-bind="DialogProps" ref="addFormDialog" class="addForm" @submit="submitForm" @cancel="cancel" @close="closeForm">
    <t-layout-page>
      <t-layout-page-item>
        <t-form ref="addForm" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'" :widthSize="2">
          <template #slotPhone>
            <el-input v-model="formOpts.formData.phone" placeholder="请输入手机号" show-password type="password">
              <!-- <template #append>
                <el-button
                  class="phone_btn"
                  :class="{ phone_active: formOpts.formData.hidePhone === 1 }"
                  @click="formOpts.formData.hidePhone = formOpts.formData.hidePhone ? 0 : 1"
                  >隐藏</el-button
                >
              </template> -->
            </el-input>
          </template>
          <template #postInformation>
            <el-input
              @click="changeParentIdDialog()"
              readonly
              v-model="formOpts.formData.postName"
              class="w-50 m-2"
              placeholder="请选择"
              :suffix-icon="Search"
            ></el-input>
          </template>
          <template #typeCom>
            <el-input disabled readonly v-model="formOpts.formData.typeName"></el-input>
          </template>
          <template #companyIdCom>
            <el-input disabled readonly v-model="formOpts.formData.companyName" placeholder="请选择"></el-input>
          </template>
          <template #organizeIdCom>
            <el-input disabled readonly v-model="formOpts.formData.organizeName" placeholder="请选择"></el-input>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <postIdAddDialog
      v-if="dialogVisible"
      @refresh="refresh"
      @close-dialog-visible="closeDialogVisible"
      ref="postIdAddRef"
      :type="102"
    ></postIdAddDialog>
  </dialogCom>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { isvalidatePhone, isvalidateIdCard } from "@/utils/validate";
import postIdAddDialog from "@/views/system/organizationFrame/components/postIdAddDialog.vue";
import { ref } from "vue";
import { Search } from "@element-plus/icons-vue";

const addFormDialog = ref();
const addForm = ref();
const DialogProps = { title: "添加人员", footer: true, width: "800px", footerBtnText: "保存" };
//手机号校验
const validatorPhone = (rule: any, value: string, callback: any) => {
  if ((value && !isvalidatePhone(value)) || !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
// 身份证校验
const validatorIdCard = (rule: any, value: string, callback: any) => {
  if ((value && !isvalidateIdCard(value)) || !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const dialogVisible = ref(true);
const postIdAddRef = ref();
const changeParentIdDialog = async () => {
  await (dialogVisible.value = true);
  postIdAddRef.value?.openDialog();
};
const closeDialogVisible = () => {
  dialogVisible.value = false;
};
const refresh = (val: any) => {
  //刷新
  console.log(val);
  formOpts.formData.postId = val.postId;
  formOpts.formData.postName = val.name;
  formOpts.formData.companyName = val.companyName;
  formOpts.formData.companyId = val.companyId;
  formOpts.formData.organizeName = val.organizeName;
  formOpts.formData.organizeId = val.organizeId;
  dialogVisible.value = false;
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    hidePhone: 0,
    name: "", //姓名
    phone: "", // 手机号
    idCardNumber: "", // 身份证号
    gender: null, // *性别: 101:男 102:女
    postId: "",
    postName: "",
    type: 105,
    typeName: "临时人员",
    companyId: null,
    companyName: "",
    organizeId: null,
    organizeName: ""
  },
  fieldList: [
    {
      label: "姓名",
      value: "name",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 10 }
    },
    {
      label: "手机号",
      value: "phone",
      type: "input",
      comp: "el-input",
      slotName: "slotPhone",
      bind: { maxlength: 11 }
    },
    {
      label: "性别",
      value: "gender",
      type: "select-arr",
      comp: "el-select",
      list: "sexList",
      arrLabel: "key",
      arrKey: "value"
    },
    {
      label: "身份证号码",
      value: "idCardNumber",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 18 }
    },
    {
      label: "岗位",
      value: "postId",
      slotName: "postInformation"
    },
    {
      label: "用户类型",
      value: "type",
      slotName: "typeCom"
    },
    {
      label: "公司",
      value: "companyId",
      slotName: "companyIdCom"
    },
    {
      label: "部门",
      value: "organizeId",
      slotName: "organizeIdCom"
    }
  ],
  operatorList: [],
  rules: {
    name: [{ required: true, message: "请输入姓名", trigger: "blur" }],
    phone: [{ required: true, message: "请输入手机号", trigger: "blur", validator: validatorPhone }],
    gender: [{ required: true, message: "请选择性别", trigger: "change" }],
    idCardNumber: [{ required: true, message: "请输入身份证号码", trigger: "blur", validator: validatorIdCard }],
    postId: { required: true, message: "请选择岗位", trigger: "change" },
    type: { required: true, message: "请选择", trigger: "change" },
    companyId: { required: true, message: "请选择", trigger: "change" },
    organizeId: { required: true, message: "请选择", trigger: "change" }
  },
  // 相关列表
  listTypeInfo: {
    sexList: [
      { key: "男", value: 101 },
      { key: "女", value: 102 }
    ],
    typeList: []
  }
});
const openDialog = () => {
  addFormDialog.value?.openDialog();
};
const submitForm = () => {
  addForm.value?.validate(async (valid: any) => {
    console.log(valid);
    if (valid) {
      // let postData ={...formOpts.formData}
    } else {
      return false;
    }
  });
};
const cancel = () => {};
const closeForm = async () => {};
defineExpose({ openDialog });
</script>

<style scoped lang="scss"></style>
