<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-28 10:32:56
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-10 10:21:26
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\addStation.vue
 * 
-->
<template>
  <div class="addStation">
    <breadcrumb
      class="ml20"
      value="stationManage"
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
              class="w-50 m-2"
              placeholder="请选择"
              :suffix-icon="Search"
            ></el-input>
          </template>

          <template #financial>
            <el-radio-group v-model="formOpts.formData.financial" class="ml-4" :disabled="stationDataInfo?.source === 102">
              <el-radio :value="1" size="large">是</el-radio>
              <el-radio :value="0" size="large">否</el-radio>
            </el-radio-group>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <parentIdAddDialog @parent-name="parentName" :type="102" ref="organizationRef" @refresh="refresh"></parentIdAddDialog>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
// import { defineComponent ,reactive,ref} from "vue";
import { Search } from "@element-plus/icons-vue";
import parentIdAddDialog from "./organizationDialog.vue";
import { useTabsStore } from "@/store/modules/tabs";
import breadcrumb from "@/components/breadcrumb/index.vue";
import { postAdd, postEdit, postInfo, postDelete } from "@/api/System/station/index";
import { stringOperator } from "@/utils";

const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useRouter, useRoute } from "vue-router";

const breadcrumbList = reactive([
  { name: "岗位管理", path: "/organizationFrame" },
  { name: "添加岗位", path: "" }
]);
const tabsStore = useTabsStore();
const parentIdDisabled = ref(false);
const parentIdName = ref(); //组织
const router = useRouter();
const route = useRoute();
const widthSize: any = ref(2);
const organizationRef = ref();
const breadcrumbTitle = ref("返回");
//删除
const delectForm = async () => {
  if (route.query.postId) {
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    postId: route.query.postId
  };
  let res = await postDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    delDialog.value.dialogVisible = false;
    tabBack(breadcrumbList[0]);
  }
};

// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    if (breadcrumbList[1].name === "编辑岗位") {
      let res = await postEdit(formOpts.formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "修改成功" });
        tabBack(breadcrumbList[0]);
      }
    } else {
      // 新增
      let res = await postAdd(formOpts.formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        tabBack(breadcrumbList[0]);
      }
    }
  });
};
const stationDataInfo: any = ref({});
const getPostInfo = async () => {
  let postData = {
    postId: route.query.postId
  };
  let res = await postInfo(postData);
  if (res.code === 20000) {
    parentIdDisabled.value = true;
    stationDataInfo.value = res.data;
    formOpts.formData = {
      postId: res.data.postId,
      name: res.data.name,
      financial: res.data.financial,
      organizeId: res.data.organizeId,
      sortNumber: res.data.sortNumber
    };
    parentIdName.value = res.data.organizeName;
    stringOperator("039152") && res.data.source !== 102
      ? formOpts.operatorList.push({
          label: "删除该岗位",
          bind: {
            type: "default"
          },
          fun: delectForm,
          size: "large"
        })
      : "";
  }
};
// 重置form表单
const resetForm = () => {
  formOpts.formData = {
    name: null, // *岗位名称
    financial: 0, // 是否财务
    organizeId: null,
    sortNumber: null //排序码
  };
  parentIdName.value = "";
  // 清空校验
  TFormDemo.value?.clearValidate();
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
const formOpts: any = reactive({
  ref: null,
  formData: {
    name: null, // *岗位名称
    financial: 0, // 是否财务
    organizeId: null,
    sortNumber: null //排序码
  },
  fieldList: [
    {
      label: "岗位名称",
      value: "name",
      type: "input",
      comp: "el-input",
      bind: () => {
        return {
          disabled: stationDataInfo.value?.source === 102,
          maxlength: 30
        };
      }
    },
    {
      label: "是否财务",
      value: "financial",
      slotName: "financial"
    },
    {
      label: "上级组织",
      value: "organizeId",
      slotName: "slotTree"
    },
    {
      label: "排序码",
      value: "sortNumber",
      type: "input",
      comp: "el-input",
      bind: () => {
        return {
          disabled: stationDataInfo.value?.source === 102,
          maxlength: 4
        };
      }
    }
  ],
  rules: {
    organizeId: [{ required: true, message: "请选择上级组织", trigger: "blur" }],
    name: [{ required: true, message: "请输入岗位名称", trigger: "blur" }],
    financial: [{ required: true, message: "请选择 ", trigger: "change" }],
    sortNumber: [{ message: "请输入排序码", trigger: "blur", validator: validatorNumber }]
  },
  operatorList: [
    {
      label: "保存",
      fun: submitForm,
      size: "default",
      bind: {
        type: "primary"
      }
    },
    {
      label: "重置",
      fun: resetForm,
      size: "default",
      bind: {
        type: "default"
      }
    }
  ]
});
const refresh = () => {
  //刷新
};
const changeParentIdDialog = () => {
  organizationRef.value?.openDialog();
};
const parentName = (obj: { id: number; shortName: string }) => {
  console.log(obj, "obj");
  formOpts.formData.organizeId = obj.id;
  parentIdName.value = obj.shortName;
};
const tabBack = (val: any) => {
  tabsStore.setSystemState("organizationValue", "stationManage");
  router.push(val.path);
};
watch(
  () => route.path,
  newPath => {
    if (newPath.includes("editStation")) {
      breadcrumbList[1].name = "编辑岗位";
      getPostInfo();
    }
  },
  { immediate: true }
);
</script>

<style scoped lang="scss">
.addStation {
  width: 100%;
  padding-bottom: 20px;
  background: var(--el-color-white);
  border-radius: 6px;

  .layoutPage {
    width: 100%;
    min-width: 730px;
    max-width: 730px;
    padding: 30px 0 0 30px;

    .title {
      color: #333;
      font-size: 14px;
    }
    .el-radio {
      min-width: 90px;
    }
  }
}
</style>
