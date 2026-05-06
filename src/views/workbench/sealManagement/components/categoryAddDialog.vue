<template>
  <dialogCom v-bind="DialogProps" ref="categoryAddDialog" :customClass="'categoryAddDialog'" @submit="submit">
    <div v-if="props.addTitle === '删除类别'" class="delText flx-center">是否删除该类别</div>
    <t-layout-page v-else class="categoryForm">
      <t-layout-page-item>
        <t-form ref="categoryForm" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1" />
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { sealTypeAdd, sealTypeEdit, sealTypeDelete } from "@/api/workbench/sealManagment";
import { useUserStore } from "@/store/modules/user";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const props = withDefaults(defineProps<{ addTitle: string; sealInfo: any }>(), {
  addTitle: "",
  sealInfo: () => ({})
});
const DialogProps = reactive({ title: "", footer: true, width: "400px", top: "15%", footerBtnText: "提交" });

const categoryForm: any = ref<HTMLElement | null>(null);
const categoryAddDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const emits = defineEmits(["refresh"]);
const submit = async () => {
  if (DialogProps.title === "删除类别") {
    let postData = {
      sealTypeId: props.sealInfo.sealTypeId
    };
    let res = await sealTypeDelete(postData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "删除成功" });
      categoryAddDialog.value!.dialogVisible = false;
      emits("refresh");
    }
  } else {
    formOpts.ref.validate(async (valid: any) => {
      if (!valid) return;
      if (props.addTitle === "新增类别") {
        let postData = {
          ...formOpts.formData,
          organizeId: userInfo.value.organizeId
        };
        let res = await sealTypeAdd(postData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "添加成功" });
          categoryAddDialog.value!.dialogVisible = false;
          emits("refresh");
        }
      }
      if (props.addTitle === "编辑类别") {
        let postData = {
          ...formOpts.formData,
          sealTypeId: props.sealInfo.sealTypeId,
          organizeId: userInfo.value.organizeId
        };
        let res = await sealTypeEdit(postData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "编辑成功" });
          categoryAddDialog.value!.dialogVisible = false;
          emits("refresh");
        }
      }
    });
  }
};
const formOpts: any = reactive({
  // labelPosition: 'top',
  ref: null,
  formData: {
    name: null // *类别名称
  },
  labelWidth: "90px",
  fieldList: [{ label: "类别名称", value: "name", type: "input", comp: "el-input" }],
  rules: {
    name: [{ required: true, message: "请输入类别名称", trigger: "blur" }]
  },
  operatorList: [],
  // 相关列表
  listTypeInfo: {}
});
const openDialog = () => {
  formOpts.formData.name = "";
  categoryAddDialog.value?.openDialog();
};
watch(
  () => props.addTitle,
  newVal => {
    DialogProps.title = newVal;
    if (props.addTitle === "编辑类别") {
      formOpts.formData.name = props.sealInfo.name;
    }
    if (props.addTitle === "删除类别") {
      DialogProps.footerBtnText = "确定";
    } else {
      DialogProps.footerBtnText = "提交";
    }
  },
  { immediate: true }
);

defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.delText {
  margin: 20px;
  font-size: 16px;
}
:deep(.categoryForm) {
  padding-top: 20px !important;
  border-radius: 6px;
  background: #fff;
}
</style>
