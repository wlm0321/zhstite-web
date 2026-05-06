<template>
  <div class="addRoleManage">
    <breadcrumb
      class="ml20"
      value="roleManage"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <!-- 表单 -->
    <t-layout-page class="mt20 addRoleManageFrom">
      <t-layout-page-item>
        <t-form ref="addRoleForm" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1" />
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts">
import { useRouter, useRoute } from "vue-router";
import { roleAdd, roleInfo, roleEdit } from "@/api/System/roleManage/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useTabsStore } from "@/store/modules/tabs";

const router = useRouter();
const route = useRoute();

import breadcrumb from "@/components/breadcrumb/index.vue";
const tabsStore = useTabsStore();
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "角色管理", path: "/organizationFrame" },
  { name: "添加角色", path: "" }
]);
const tabBack = (val: any) => {
  tabsStore.setSystemState("organizationValue", "roleManage");
  router.push(val.path);
};
// 提交formOpts.ref 方式form表单
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let postData = {
      ...formOpts.formData
    };
    if (breadcrumbList[1].name === "编辑角色") {
      postData.roleId = route.query.roleId;
      let res = await roleEdit(postData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "修改成功" });
        tabBack(breadcrumbList[0]);
      }
    } else {
      let res = await roleAdd(postData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "新增成功" });
        tabBack(breadcrumbList[0]);
      }
    }
  });
};
// 重置form表单
const resetForm = () => {
  formOpts.formData = {
    name: null, // *角色名称
    status: 1,
    description: ""
  }; // 清空校验
  addRoleForm.value.clearValidate();
};

// 获取ref
const addRoleForm: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    name: null, // *角色名称
    status: 1,
    open: 0,
    description: ""
  },
  fieldList: [
    {
      label: "角色名称:",
      placeholder: "请输入角色名称",
      value: "name",
      type: "input",
      comp: "el-input"
    },
    {
      label: "状态:",
      value: "status",
      type: "radio",
      comp: "el-radio-group",
      list: "statusList"
    },
    {
      label: "开放配置:",
      value: "open",
      type: "radio",
      comp: "el-radio-group",
      list: "openList"
    },
    {
      label: "描述:",
      placeholder: "请输入描述",
      value: "description",
      type: "textarea",
      comp: "el-input",
      bind: { maxlength: 100 }
    }
  ],
  rules: {
    name: [{ required: true, message: "请输入角色名称", trigger: "blur" }],
    description: [{ message: "请输入", trigger: "blur" }]
  },
  operatorList: [
    { label: "提交", type: "primary", fun: submitForm, size: "default" },
    { label: "重置", type: "default", fun: resetForm, size: "default" }
  ],
  // 相关列表
  listTypeInfo: {
    statusList: [
      { label: "开启", value: 1 },
      { label: "关闭", value: 0 }
    ],
    openList: [
      { label: "开放", value: 1 },
      { label: "不开放", value: 0 }
    ]
  }
});
const getRoleManageInfo = async () => {
  let postData = {
    roleId: route.query.roleId
  };
  let res = await roleInfo(postData);
  if (res.code === 20000) {
    formOpts.formData = {
      name: res.data.name,
      status: res.data.status,
      description: res.data.description,
      open: res.data.open
    };
  }
};
watch(
  () => route.path,
  newPath => {
    if (newPath.includes("editRoleManage")) {
      breadcrumbList[1].name = "编辑角色";
      getRoleManageInfo();
    }
  },
  { immediate: true }
);
</script>

<style scoped lang="scss">
.addRoleManage {
  width: 100%;
  border-radius: 6px;
  background: #fff;
  .addRoleManageFrom {
    padding: 20px 0;
    border-radius: 6px;
    width: 100%;
    .t_layout_page_item {
      width: 100%;
      min-width: 650px;
      max-width: 650px;
    }
  }
}
</style>
