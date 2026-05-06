<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-26 18:46:35
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-10 10:19:23
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\addFrameWork.vue
 * 
-->
<template>
  <div class="addFrameWork">
    <breadcrumb
      class="ml20"
      value="framework"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    >
    </breadcrumb>
    <t-layout-page class="layoutPage">
      <t-layout-page-item>
        <div class="title pb10">基本信息</div>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="widthSize">
          <template #slotTree>
            <el-input
              @click="changeParentIdDialog"
              readonly
              :disabled="parentIdDisabled"
              v-model="parentIdName"
              class="w-50 m-2 pointer"
              placeholder="请选择"
              :suffix-icon="ArrowDown"
            ></el-input>
          </template>
          <template #personChargeId>
            <el-input
              @click="changePersonChargeIdDialog"
              readonly
              :disabled="organizeDataInfo?.source === 102"
              v-model="staffIdName"
              class="w-50 m-2 cur pointer"
              placeholder="请选择"
              :suffix-icon="ArrowDown"
            ></el-input>
          </template>
          <template #portal>
            <el-radio-group v-model="formOpts.formData.portal" class="ml-4" :disabled="true">
              <el-radio :value="1" size="large">是</el-radio>
              <el-radio :value="0" size="large">否</el-radio>
            </el-radio-group>
          </template>
          <template #projectDept>
            <el-radio-group v-model="formOpts.formData.projectDept" class="ml-4" @change="changeDept">
              <el-radio :value="1" size="large">是</el-radio>
              <el-radio :value="0" size="large">否</el-radio>
            </el-radio-group>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <parentIdAddDialog
      @parent-name="parentName"
      ref="organizationRef"
      :type="Number(routrType) === 101 ? 101 : ''"
      @refresh="refresh"
    ></parentIdAddDialog>
    <personAddDialog ref="personAddRef" @refresh="refresh" :accessCode="334898"></personAddDialog>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import breadcrumb from "@/components/breadcrumb/index.vue";
import { ArrowDown } from "@element-plus/icons-vue";
import parentIdAddDialog from "./organizationDialog.vue";
import personAddDialog from "./personAddDialog.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useTabsStore } from "@/store/modules/tabs";
import { organizeAdd, organizeInfo, organizeEdit, organizeDelete } from "@/api/System/organize/index";
import { useRouter, useRoute } from "vue-router";
import { cloneDeep } from "lodash";
import { stringOperator } from "@/utils";
// import selectTree from "@/components/selectTree/index.vue";
// import { defineComponent ,reactive,ref} from "vue";
const breadcrumbList = reactive([
  { name: "组织架构", path: "/organizationFrame" },
  { name: "添加单位", path: "" }
]);
const tabsStore = useTabsStore();
const parentIdDisabled = ref(false);
const parentIdName = ref(); //组织
const staffIdName = ref(); //负责人
const organizationRef = ref();
const personAddRef = ref();
let organizeDataInfo: any = ref({});
const widthSize: any = ref(2);
const breadcrumbTitle = ref("返回");
const refresh = (val: any) => {
  formOpts.formData.personChargeId = val.staffId;
  staffIdName.value = val.name;
  //刷新
};
const router = useRouter();
const route = useRoute();
const routrType = route.query.type;
// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
const parentName = (obj: { id: number; shortName: string }) => {
  formOpts.formData.parentId = obj.id;
  parentIdName.value = obj.shortName;
};
// console.log(route.query, "params");
const tabBack = (val: any) => {
  tabsStore.setSystemState("organizationValue", "framework");
  router.push(val.path);
};
const changeDept = (val: any) => {
  if (!val) {
    // 不是项目部  清空
    formOpts.formData.projectManager = null;
    formOpts.formData.projectAddress = null;
  }
  formOpts.fieldList.map((item: any) => {
    if (val === 1 && (item.value === "projectManager" || item.value === "projectAddress")) {
      item.isHideItem = false;
    } else {
      if (item.value === "projectManager" || item.value === "projectAddress") {
        item.isHideItem = true;
      }
    }
  });
};
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    // console.log(breadcrumbList[1].name === "编辑单位" || breadcrumbList[1].name === "编辑部门");
    if (breadcrumbList[1].name === "编辑单位" || breadcrumbList[1].name === "编辑部门") {
      formOpts.formData.organizeId = route.query.organizeId;
      let res = await organizeEdit(formOpts.formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "修改成功" });
        tabBack(breadcrumbList[0]);
      }
    } else {
      // 新增
      let res = await organizeAdd(formOpts.formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        tabBack(breadcrumbList[0]);
      }
    }
  });
};
const delectForm = async () => {
  if (route.query.organizeId) {
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    organizeId: route.query.organizeId
  };
  let res = await organizeDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    delDialog.value.dialogVisible = false;
    tabBack(breadcrumbList[0]);
  }
};

// 数字校验
const validatorNumber = (rule: { message: string | undefined }, value: string, callback: () => void) => {
  if (value) {
    formOpts.formData.sortNumber = value.replace(/[^0-9]/g, "");
    callback();
  } else {
    callback();
  }
};
const unitFormData = {
  parentId: null, // *上级组织
  hrCode: null,
  shortName: "", //简称
  name: null,
  personChargeId: null,
  sortNumber: null,
  portal: 0,
  type: 101
};
const departmentFormData = {
  parentId: null, // *上级组织
  sortNumber: "", // 排序码
  hrCode: null,
  name: null,
  personChargeId: null,
  projectDept: 0,
  projectManager: null,
  projectAddress: null,
  type: 102
};
// 单位 fieldList
const unitFileld = [
  {
    label: "上级组织",
    value: "parentId",
    slotName: "slotTree"
  },
  {
    label: "编号",
    value: "hrCode",
    type: "input",
    comp: "el-input",
    bind: () => {
      return {
        disabled: organizeDataInfo.value?.source === 102,
        maxlength: 30
      };
    }
  },
  {
    label: "简称",
    value: "shortName",
    type: "input",
    comp: "el-input",
    bind: () => {
      return {
        disabled: organizeDataInfo.value?.source === 102,
        maxlength: 30
      };
    }
  },
  {
    label: "全称",
    value: "name",
    type: "input",
    comp: "el-input",
    bind: () => {
      return {
        disabled: organizeDataInfo.value?.source === 102,
        maxlength: 50
      };
    }
  },
  {
    label: "组织负责人",
    value: "personChargeId",
    slotName: "personChargeId"
    // bind: () => {
    //   return {
    //     disabled: organizeDataInfo.value?.source === 102
    //   };
    // }
  },
  {
    label: "排序码",
    value: "sortNumber",
    type: "input",
    comp: "el-input",
    bind: () => {
      return {
        disabled: organizeDataInfo.value?.source === 102,
        maxlength: 4
      };
    }
  }
  // {
  //   label: "是否门户",
  //   value: "portal",
  //   slotName: "portal",
  //   bind: () => {
  //     return {
  //       disabled: true
  //     };
  //   }
  // }
];
//部门 fieldList
let departmentFileld = [
  {
    label: "上级组织",
    value: "parentId",
    slotName: "slotTree"
  },
  {
    label: "编号",
    value: "hrCode",
    type: "input",
    comp: "el-input",
    bind: () => {
      return {
        disabled: organizeDataInfo.value?.source === 102,
        maxlength: 30
      };
    }
  },
  {
    label: "部门名称",
    value: "name",
    type: "input",
    comp: "el-input",
    bind: () => {
      return {
        disabled: organizeDataInfo.value?.source === 102,
        maxlength: 30
      };
    }
  },
  {
    label: "排序码",
    value: "sortNumber",
    type: "input",
    comp: "el-input",
    bind: { maxlength: 4 }
  },
  {
    label: "组织负责人",
    widthSize: 2,
    value: "personChargeId",
    slotName: "personChargeId"
  },
  {
    label: "是否是项目部",
    widthSize: 1,
    value: "projectDept",
    slotName: "projectDept"
  },
  {
    label: "项目经理",
    value: "projectManager",
    type: "input",
    comp: "el-input",
    bind: { maxlength: 30 },
    isHideItem: true
  },
  {
    label: "项目地址",
    value: "projectAddress",
    type: "input",
    comp: "el-input",
    bind: { maxlength: 50 },
    isHideItem: true
  }
];
let unitRules = {
  parentId: [{ required: true, message: "请选择上级组织", trigger: "change" }],
  hrCode: [{ required: true, message: "请输入编号", trigger: "blur" }],
  name: [{ required: true, message: "请输入全称", trigger: "blur" }],
  personChargeId: [{ required: false, message: "请选择组织负责人", trigger: "blur" }],
  portal: [{ required: true, message: "请选择 ", trigger: "change" }],
  sortNumber: [{ message: "请输入排序码", trigger: "blur", validator: validatorNumber }]
};
let departmentRules = {
  parentId: [{ required: true, message: "请选择上级组织", trigger: "change" }],
  hrCode: [{ required: true, message: "请输入编号", trigger: "blur" }],
  name: [{ required: true, message: "请输入部门名称", trigger: "blur" }],
  personChargeId: [{ required: false, message: "请选择组织负责人", trigger: "blur" }],
  projectDept: [{ required: true, message: "请选择 ", trigger: "change" }],
  sortNumber: [{ message: "请输入排序码", trigger: "blur", validator: validatorNumber }]
};
// 重置form表单
const resetForm = async () => {
  parentIdName.value = "";
  staffIdName.value = "";
  if (route.path.includes("editFrameWork")) {
    getOrganizeInfo();
  }
  TFormDemo.value.clearValidate();
  // 清空校验
  // TFormDemo.value.clearValidate();
};
const formOpts: any = reactive({
  ref: null,
  formData: {},
  fieldList: [],
  rules: unitRules,
  operatorList: [
    {
      label: "保存",
      fun: submitForm,
      size: "large",
      bind: {
        type: "primary"
      }
    },
    {
      label: "重置",
      fun: resetForm,
      size: "large",
      bind: {
        type: "default"
      }
    }
  ]
});
const changeParentIdDialog = () => {
  organizationRef.value?.openDialog();
};

const changePersonChargeIdDialog = () => {
  personAddRef.value?.openDialog();
};
const getOrganizeInfo = async () => {
  let postData = {
    organizeId: route.query.organizeId
  };
  let res = await organizeInfo(postData);
  if (res.code === 20000) {
    organizeDataInfo.value = res.data;
    if (Number(route.query.type) === 101) {
      formOpts.formData = {
        parentId: res.data.parentId,
        hrCode: res.data.hrCode,
        shortName: res.data.shortName, //简称
        name: res.data.name,
        personChargeId: res.data.personChargeId,
        sortNumber: res.data.sortNumber,
        portal: res.data.portal,
        type: 101
      };
    } else if (Number(route.query.type) === 102) {
      formOpts.formData = {
        parentId: res.data.parentId,
        hrCode: res.data.hrCode,
        name: res.data.name,
        personChargeId: res.data.personChargeId,
        sortNumber: res.data.sortNumber,
        projectDept: res.data.projectDept,
        type: 102,
        projectManager: res.data.projectManager,
        projectAddress: res.data.projectAddress
      };
      changeDept(res.data.projectDept);
    }

    parentIdDisabled.value = true;
    parentIdName.value = res.data.parentName;
    staffIdName.value = res.data.personChargeName;
    formOpts.operatorList.length === 2
      ? stringOperator("943832") && res.data.source !== 102
        ? formOpts.operatorList.push({
            label: "删除组织",
            bind: {
              type: "default"
            },
            fun: delectForm,
            size: "large"
          })
        : ""
      : "";
  }
};
const resetFormData = (newPath: string | string[]) => {
  if (Number(route.query.type) === 101) {
    // 单位
    formOpts.fieldList = !formOpts.fieldList.length ? unitFileld : formOpts.fieldList;
    formOpts.formData = cloneDeep(unitFormData);
    formOpts.rules = !formOpts.rules.length ? { ...unitRules } : formOpts.rules;
    if (newPath.includes("editFrameWork")) {
      breadcrumbList[1].name = "编辑单位";
      getOrganizeInfo();
    } else {
      breadcrumbList[1].name = "新增单位";
    }
  } else {
    formOpts.fieldList = !formOpts.fieldList.length ? departmentFileld : formOpts.fieldList;
    formOpts.formData = cloneDeep(departmentFormData);
    formOpts.rules = !formOpts.rules.length ? departmentRules : formOpts.rules;
    if (newPath.includes("editFrameWork")) {
      breadcrumbList[1].name = "编辑部门";
      getOrganizeInfo();
    } else {
      breadcrumbList[1].name = "新增部门";
    }
  }
};
watch(
  () => route.path,
  newPath => {
    resetFormData(newPath);
  },
  { immediate: true }
);
</script>

<style scoped lang="scss">
.addFrameWork {
  // height: 100%;
  width: 100%;
  padding-bottom: 20px;
  border-radius: 6px;
  background: var(--el-color-white);

  .layoutPage {
    width: 100%;
    min-width: 680px;
    max-width: 680px;
    padding: 30px 0 0 30px;

    .title {
      color: #333;
      font-size: 14px;
    }
  }
}

.t-form .slot_label .el-form-item__content label {
  min-width: 90px;
  margin-right: 0;
}
</style>
