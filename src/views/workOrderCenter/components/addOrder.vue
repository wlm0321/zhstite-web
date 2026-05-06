<template>
  <dialogCom v-bind="DialogProps" :title="props.title" ref="addForm" @submit="submitForm" @cancel="cancel">
    <t-layout-page>
      <t-layout-page-item>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'" :widthSize="2">
          <template #questionType>
            <el-select v-model="formOpts.formData.questionType" placeholder="请选择问题类型" clearable>
              <el-option v-for="item in typeOptions" :key="item.value" :label="item.text" :value="item.value"></el-option>
            </el-select>
          </template>
          <template #description>
            <el-input
              v-model="formOpts.formData.description"
              maxlength="200"
              placeholder="请输入问题描述"
              show-word-limit
              type="textarea"
            />
          </template>
          <template #uploadFile>
            <upLoad :text="'文件上传'" v-model:list="formOpts.formData.uploadFile"></upLoad>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import upLoad from "./upLoad.vue";
import { cloneDeep } from "lodash";
import { addOrder, myWorkOrderAdd, workOrderAdd } from "@/api/workOrderCenter/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const props = withDefaults(defineProps<{ title: string; currentRow: any; type: any }>(), {
  title: "提交工单",
  currentRow: () => ({}),
  type: null
});
const DialogProps = { footer: true, width: "800px", footerBtnText: "提交" };
const addForm = ref();

// 问题类型可用值
const typeOptions = [
  { text: "流程审批", value: 101 },
  { text: "董事长动态", value: 102 },
  { text: "新闻动态", value: 103 },
  { text: "管理制度", value: 104 },
  { text: "文件通知", value: 105 },
  { text: "通讯录", value: 106 },
  { text: "站内信", value: 107 },
  { text: "日程", value: 108 },
  { text: "员工考勤", value: 109 },
  { text: "文档管理", value: 110 },
  { text: "出差动态", value: 111 },
  { text: "会议管理", value: 112 },
  { text: "用车管理", value: 113 },
  { text: "物资管理", value: 114 },
  { text: "集团信息", value: 115 },
  { text: "其他", value: 116 }
];
const formOpts: any = reactive({
  ref: null,
  formData: {},
  fieldList: [
    {
      label: "问题类型",
      value: "questionType",
      widthSize: 1,
      slotName: "questionType"
    },
    {
      label: "问题描述",
      widthSize: 1,
      value: "description",
      slotName: "description"
    },
    {
      label: "图片/视频",
      widthSize: 1,
      slotName: "uploadFile"
    }
  ],
  rules: {
    questionType: [{ required: true, message: "请选择问题类型", trigger: "change" }],
    description: [{ required: true, message: "请输入问题描述", trigger: "blur" }]
  }
});

const emits = defineEmits(["updateData"]);

// 提交form表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let addData = cloneDeep(formOpts.formData);
    if (props.type === "workbench") {
      let res = await addOrder(addData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        addForm.value.dialogVisible = false;
        emits("updateData");
      }
    } else if (props.type === "myOrder") {
      let res = await myWorkOrderAdd(addData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        addForm.value.dialogVisible = false;
        emits("updateData");
      }
    } else if (props.type === "orderManage") {
      let res = await workOrderAdd(addData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        addForm.value.dialogVisible = false;
        emits("updateData");
      }
    }
    formOpts.formData.questionType = null;
    formOpts.formData.description = null;
    formOpts.formData.uploadFile = [];
  });
};
const TFormDemo = ref();
const openDialog = () => {
  formOpts.formData.questionType = null;
  formOpts.formData.description = null;
  formOpts.formData.uploadFile = [];
  nextTick(async () => {
    await addForm.value?.openDialog();
    TFormDemo.value?.clearValidate();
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
