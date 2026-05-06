<template>
  <dialogCom v-bind="DialogProps" ref="categoryAddDialog" :customClass="'categoryAddDialog'" @submit="submit">
    <div v-if="props.title === '印章删除'" class="delText flx-center">是否删除该印章</div>
    <t-layout-page v-else class="sealAddDialog">
      <t-layout-page-item>
        <t-form ref="sealAddForm" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1" />
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts">
import { isRegNumber } from "@/utils/is/index";
import dialogCom from "@/components/dialog/index.vue";
import { sealManagementAdd, sealManagementEdit, sealManagementDelete } from "@/api/workbench/sealManagment";
import { officeSealTypeList, sealPositionList } from "@/api/workbench/sealManagment";
import { useUserStore } from "@/store/modules/user";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const props = withDefaults(defineProps<{ title: string; sealInfo: any }>(), {
  title: "",
  sealInfo: () => ({})
});
const DialogProps = reactive({ title: "", footer: true, width: "450px", top: "10%", footerBtnText: "提交" });

const sealAddForm: any = ref<HTMLElement | null>(null);
const categoryAddDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const emits = defineEmits(["refresh"]);
const submit = async () => {
  if (DialogProps.title === "印章删除") {
    let postData = {
      sealManagementId: props.sealInfo.sealManagementId
    };
    let res = await sealManagementDelete(postData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "删除成功" });
      categoryAddDialog.value!.dialogVisible = false;
      emits("refresh");
    }
  } else {
    formOpts.ref.validate(async (valid: any) => {
      if (!valid) return;
      if (props.title === "印章新增") {
        let postData = {
          ...formOpts.formData,
          organizeId: userInfo.value.organizeId
        };
        let res = await sealManagementAdd(postData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "添加成功" });
          categoryAddDialog.value!.dialogVisible = false;
          emits("refresh");
        }
      }
      if (props.title === "印章修改") {
        let postData = {
          amount: formOpts.formData.amount,
          name: formOpts.formData.name,
          administrator: formOpts.formData.administrator,
          sealManagementId: formOpts.formData.sealManagementId,
          sealPositionId: formOpts.formData.sealPositionId,
          sealTypeId: formOpts.formData.sealTypeId,
          organizeId: userInfo.value.organizeId
        };
        let res = await sealManagementEdit(postData);
        if (res.code === 20000) {
          $ElMessage.success({ message: "编辑成功" });
          categoryAddDialog.value!.dialogVisible = false;
          emits("refresh");
        }
      }
    });
  }
};
// 数字校验
const validatorNumber = (rule: { message: string | undefined }, value: string, callback: any) => {
  if (value) {
    if (!isRegNumber(value)) {
      formOpts.formData.amount = value!.replace(/[^0-9]/g, "");
      // callback(new Error(rule.message));
      callback();
    } else {
      //是数字
      callback();
    }
  } else if (!value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const formOpts: any = reactive({
  // labelPosition: 'top',
  ref: null,
  formData: {
    name: null, // *类别名称
    sealTypeId: null, //印章类别
    sealPositionId: null, //存放位置
    amount: null, //印章数量
    administrator: null //管理人员
  },
  labelWidth: "90px",
  fieldList: [
    { label: "印章名称", value: "name", type: "input", comp: "el-input", bind: { maxlength: 10 } },
    {
      label: "印章类别",
      value: "sealTypeId",
      type: "select-arr",
      comp: "el-select",
      list: "sealTypeList",
      arrLabel: "name",
      arrKey: "id"
    },
    {
      label: "存放位置",
      value: "sealPositionId",
      type: "select-arr",
      comp: "el-select",
      list: "positionTypeList",
      arrLabel: "name",
      arrKey: "id"
    },
    { label: "印章数量", value: "amount", type: "input", comp: "el-input" },
    { label: "管理人员", value: "administrator", type: "input", comp: "el-input", bind: { maxlength: 10 } }
  ],
  rules: {
    name: [{ required: true, message: "请输入印章名称", trigger: "blur" }],
    sealTypeId: [{ required: true, message: "请选择印章类别", trigger: "blur" }],
    sealPositionId: [{ required: true, message: "请选择存放位置", trigger: "blur" }],
    amount: [{ required: true, message: "请输入印章数量", trigger: "blur", validator: validatorNumber }],
    administrator: [{ message: "请输入管理人员", trigger: "blur" }]
  },
  operatorList: [],
  // 相关列表
  listTypeInfo: {
    sealTypeList: [],
    positionTypeList: []
  }
});
const openDialog = () => {
  formOpts.formData = {
    name: null, // *类别名称
    sealTypeId: null, //印章类别
    sealPositionId: null, //存放位置
    amount: null, //印章数量
    administrator: null //管理人员
  };
  categoryAddDialog.value?.openDialog();
  sealAddForm.value?.clearValidate();
};
const getOfficeSealTypeList = async () => {
  let postData = {
    organizeId: userInfo.value.organizeId
  };
  let res = await officeSealTypeList(postData);
  if (res.code === 20000) {
    formOpts.listTypeInfo.sealTypeList = res.data.array;
  }
};
const getSealPositionList = async () => {
  let postData = {
    organizeId: userInfo.value.organizeId
  };
  let res = await sealPositionList(postData);
  if (res.code === 20000) {
    formOpts.listTypeInfo.positionTypeList = res.data.array;
  }
};
watch(
  () => props.title,
  newVal => {
    DialogProps.title = newVal;
    if (props.title === "印章删除") {
      DialogProps.footerBtnText = "确定";
    } else {
      DialogProps.footerBtnText = "提交";
    }
  },
  { immediate: true }
);
watch(
  () => props.sealInfo,
  (newVal: any) => {
    if (props.title === "印章修改") {
      formOpts.formData = { ...newVal };
    }
  },
  { immediate: true }
);
onMounted(() => {
  getOfficeSealTypeList();
  getSealPositionList();
});
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.delText {
  margin: 20px;
  font-size: 16px;
}

:deep(.sealAddDialog) {
  padding-top: 20px !important;
  border-radius: 6px;
  background: #fff;
}
</style>
