<template>
  <dialogCom v-bind="DialogProps" ref="categoryAddDialog" :customClass="'categoryAddDialog'" @submit="submit">
    <div v-if="props.addTitle === '删除位置'" class="delText flx-center">是否删除该位置</div>
    <t-layout-page v-else class="categoryForm">
      <t-layout-page-item>
        <t-form ref="locationForm" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1" />
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { sealPositionAdd, sealPositionEdit, sealPositionDelete } from "@/api/workbench/sealManagment";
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

const locationForm: any = ref<HTMLElement | null>(null);
const categoryAddDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const emits = defineEmits(["refresh"]);
const submit = async () => {
  if (DialogProps.title === "删除位置") {
    let postData = {
      sealPositionId: props.sealInfo.sealPositionId
    };
    let res = await sealPositionDelete(postData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "删除成功" });
      categoryAddDialog.value!.dialogVisible = false;
      emits("refresh");
    }
  } else {
    formOpts.ref.validate(async (valid: any) => {
      if (!valid) return;
      if (props.addTitle === "新增位置") {
        let postData = {
          ...formOpts.formData,
          organizeId: userInfo.value.organizeId
        };
        let res = await sealPositionAdd(postData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "添加成功" });
          categoryAddDialog.value!.dialogVisible = false;
          emits("refresh");
        }
      }
      if (props.addTitle === "编辑位置") {
        let postData = {
          ...formOpts.formData,
          sealPositionId: props.sealInfo.sealPositionId,
          organizeId: userInfo.value.organizeId,
          location: formOpts.formData.location || "\u00A0"
        };
        let res = await sealPositionEdit(postData);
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
    name: null, // *名称
    location: null
  },
  labelWidth: "90px",
  fieldList: [
    { label: "位置名称", value: "name", type: "input", comp: "el-input" },
    { label: "地点", value: "location", type: "input", comp: "el-input" }
  ],
  rules: {
    name: [{ required: true, message: "请输入位置名称", trigger: "blur" }],
    location: [{ message: "请输入楼层数字用逗号,分割", trigger: "blur" }]
  },
  operatorList: [],
  // 相关列表
  listTypeInfo: {}
});
const openDialog = () => {
  if (props.addTitle === "新增位置") {
    DialogProps.title = props.addTitle;
    formOpts.formData = {
      name: null, // *名称
      location: null
    };
  }
  categoryAddDialog.value?.openDialog();
};
watch(
  () => props.sealInfo,
  newVal => {
    DialogProps.title = props.addTitle;
    if (props.addTitle === "编辑位置") {
      formOpts.formData.name = newVal.name;
      formOpts.formData.location = newVal.location;
    }
    if (props.addTitle === "删除位置") {
      DialogProps.footerBtnText = "确定";
    } else {
      DialogProps.footerBtnText = "提交";
    }
  },
  { immediate: true }
);
watch(
  () => props.addTitle,
  newVal => {
    DialogProps.title = newVal;
    if (props.addTitle === "新增位置") {
      formOpts.formData.name = null;
      formOpts.formData.location = null;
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
