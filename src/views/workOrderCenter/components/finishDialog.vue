<template>
  <dialogCom v-bind="DialogProps" :title="props.title" ref="addForm" @submit="submitForm" @cancel="cancel">
    <t-layout-page>
      <t-layout-page-item>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'" :widthSize="2">
          <template #workOrderNumber>
            <div>
              {{ props.finishParams.workOrderNumber }}
            </div>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { cloneDeep } from "lodash";
import { finishOrder } from "@/api/workOrderCenter/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const props = withDefaults(defineProps<{ title: string; currentRow: any; finishParams: any }>(), {
  title: "完结工单",
  currentRow: () => ({}),
  finishParams: null
});
const DialogProps = { footer: true, width: "800px", footerBtnText: "完结工单" };
const addForm = ref();
const formOpts: any = reactive({
  ref: null,
  formData: {},
  fieldList: [
    {
      label: "工单单号",
      widthSize: 1,
      slotName: "workOrderNumber"
    },
    {
      label: "完结描述",
      widthSize: 1,
      value: "finishReply",
      type: "textarea",
      comp: "el-input",
      bind: { maxlength: 200 }
    }
  ],
  rules: {
    finishReply: [{ required: true, message: "请输入完结描述", trigger: "blur" }]
  }
});

const emits = defineEmits(["updateData"]);

// 提交form表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let postData = cloneDeep(formOpts.formData);
    postData.workOrderId = props.finishParams.workOrderId;
    let res = await finishOrder(postData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "操作成功" });
      addForm.value.dialogVisible = false;
      emits("updateData");
    }
  });
};
const TFormDemo = ref();
const openDialog = () => {
  nextTick(async () => {
    await addForm.value?.openDialog();
    TFormDemo.value.clearValidate();
  });
};
const cancel = () => {
  addForm.value.dialogVisible = false;
};
onMounted(() => {});
defineExpose({ openDialog, cancel });
</script>

<style scoped lang="scss">
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}
</style>
