<template>
  <div class="mettingDevice">
    <breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <div class="clearfix mt20">
      <el-button type="primary" round @click="addAddress">
        <el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
      >
    </div>
    <t-layout-page class="flex-table pd020">
      <t-layout-page-item>
        <t-table
          :table="post.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="post.table.columns"
        >
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <dialogCom
      v-bind="DialogProps"
      :title="DialogPropsTitle"
      ref="Dialog"
      :width="'600px'"
      :top="'38vh'"
      @submit="submitForm"
      @cancel="resetForm"
      :customClass="'mettingDeviceDialog'"
    >
      <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1"> </t-form>
    </dialogCom>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除该设备？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
import dialogCom from "@/components/dialog/index.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { meetingEquipmentlist, meetingEquipmentAdd, meetingEquipmentEdit, meetingEquipmentDelete } from "@/api/workbench/metting";
import { reactive, ref } from "vue";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import breadcrumb from "@/components/breadcrumb/index.vue";
import { deepClone } from "@/utils";
// parseTime
const companyId = ref();
companyId.value = userInfo.value.companyId;
//
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: `/${routePath.value[1]}/metting` },
  { name: "会议室管理", path: `/${routePath.value[1]}/metting/mettingManage` },
  { name: "设备维护", path: "" }
]);
const tabBack = () => {
  router.push(`/${routePath.value[1]}/metting/mettingManage`);
};

const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getmeetingEquipmentlist();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getmeetingEquipmentlist();
};
const addAddress = () => {
  formOpts.formData = {};
  DialogPropsTitle.value = "新增设备";
  Dialog.value?.openDialog();
};
// 编辑
const DialogPropsTitle = ref("");
const editEqu = (data: any) => {
  formOpts.formData = deepClone(data);
  DialogPropsTitle.value = "编辑设备";
  Dialog.value?.openDialog();
};
const delEqu = (data: any) => {
  if (data.meetingEquipmentId) {
    meetingEquipmentId.value = data.meetingEquipmentId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const meetingEquipmentId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    meetingEquipmentId: meetingEquipmentId.value
  };
  let res = await meetingEquipmentDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    meetingEquipmentId.value = null;
    delDialog.value.dialogVisible = false;
    getmeetingEquipmentlist();
  }
};

const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [{ prop: "name", label: "设备名称" }],
    // 操作
    operator: [
      {
        text: "编辑",
        fun: editEqu
      },
      {
        text: "删除",
        type: "danger",
        fun: delEqu
      }
    ],
    operatorConfig: {
      label: "操作"
    }
  }
});
const getmeetingEquipmentlist = () => {
  let params = {
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  meetingEquipmentlist(params).then((res: any) => {
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
  });
};
getmeetingEquipmentlist();
//
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { footer: true };
const TFormDemo: any = ref<HTMLElement | null>(null);
const submitForm = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.companyId = companyId.value;
    if (params.meetingEquipmentId) {
      meetingEquipmentEdit(params).then(() => {
        $ElMessage.success({ message: "编辑成功" });
        TFormDemo.value.clearValidate();
        Dialog.value!.dialogVisible = false;
        getmeetingEquipmentlist();
      });
    } else {
      meetingEquipmentAdd(params).then(() => {
        $ElMessage.success({ message: "新增成功" });
        TFormDemo.value.clearValidate();
        Dialog.value!.dialogVisible = false;
        getmeetingEquipmentlist();
      });
    }
    console.log("最终数据", formOpts.formData);
  });
};
const resetForm = () => {
  formOpts.formData = {};
  // 清空校验
  TFormDemo.value?.clearValidate();
  Dialog.value!.dialogVisible = false;
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    name: null // *用户账号
  },
  fieldList: [
    {
      label: "设备名称",
      value: "name",
      type: "input",
      comp: "el-input"
    }
  ],
  rules: {
    name: [{ required: true, message: "请输入设备名称", trigger: "blur" }]
  }
});
</script>
<style scoped lang="scss">
.mettingDevice {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  :deep(.t_layout_page) {
    flex: 1;
  }

  .clearfix {
    text-align: right;
    padding-right: 30px;
  }
}
.tForm {
  background: #fff;
  padding: 10px;
  border-radius: 6px;
}
</style>
