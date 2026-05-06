<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-12 15:24:33
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-15 10:40:46
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\chairmanDynamic\components\copyDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="copyDialog" :customClass="'personAddDialog'" @submit="save">
    <div class="copyBox">
      <!-- 表单 -->
      <t-layout-page class="copyBoxFrom">
        <t-layout-page-item>
          <t-form ref="addRoleForm" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
            <template #staffNames>
              <el-input v-if="formOpts.formData.staffNames.length" v-model="formOpts.formData.staffNames" readonly></el-input>
              <span v-else>暂无选择</span>
            </template>
            <template #staffIds>
              <el-input
                style="width: 100%"
                readonly
                v-model="formOpts.formData.publishStaffName"
                placeholder="请选择人员"
                clearable
                @click="changeParentIdDialog()"
              ></el-input>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
      <personAddDialog
        :code="124489"
        @staffinfo="staffInfo"
        :personList="personList"
        ref="personAddRef"
        @refresh="refresh"
        tree-title="选择可复制人员"
      ></personAddDialog>
    </div>
  </dialogCom>
</template>
<script setup lang="ts">
import { configPrivilege } from "@/api/chairman";
import { newsNoticeConfigPrivilege } from "@/api/workbench/news";
import { fileNoticeConfigPrivilege } from "@/api/workbench/file";
import dialogCom from "@/components/dialog/index.vue";
import personAddDialog from "./personAddDialog.vue";
// import { cloneDeep } from "lodash";
// const tableTitle = ref("人员选择");
const copyDialog = ref();
const props = withDefaults(defineProps<{ title: string; dialogType: string; copyData: any }>(), {
  title: "复制权限配置",
  copyData: () => ({})
});
const DialogProps = { title: props.title, footer: true, width: "480px" };
const formOpts: any = reactive({
  ref: null,
  formData: {
    staffNames: [],
    staffIds: [],
    publishStaffName: [] //回显已选择人员
  },
  fieldList: [
    { label: "已选择人员:", value: "staffNames", labelWidth: "90px", slotName: "staffNames" },
    { label: "选择人员:", value: "staffIds", labelWidth: "90px", slotName: "staffIds" }
  ]
});
const personAddRef = ref();
const changeParentIdDialog = async () => {
  console.log(props.copyData?.staffs || [], "changeParentIdDialog");
  personList.value = props.copyData?.staffs || [];
  nextTick(async () => {
    //清空 重选  选择框
    // await personAddRef.value?.selectEmpty(props.CopyData.staffs);
    personAddRef.value?.openDialog();
  });
};
const staffInfo = (val: any) => {
  formOpts.formData.publishStaffName = val.value.map((v: any) => v.name);
  formOpts.formData.staffIds = val.value.map((v: any) => v.staffId);
};
const refresh = () => {
  //刷新
};
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const save = async () => {
  console.log(props.dialogType);
  let postData = {
    staffIds: formOpts.formData.staffIds
  };
  if (props.dialogType == "董事长动态") {
    let res = await configPrivilege(postData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "配置成功" });
      copyDialog.value?.cancel();
    }
  } else if (props.dialogType == "新闻公告") {
    let res = await newsNoticeConfigPrivilege(postData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "配置成功" });
      copyDialog.value?.cancel();
    }
  } else if (props.dialogType == "文件通知") {
    let res = await fileNoticeConfigPrivilege(postData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "配置成功" });
      copyDialog.value?.cancel();
    }
  }
};
const personList: any = ref([]);
const openDialog = () => {
  formOpts.formData.publishStaffName = [];
  formOpts.formData.staffNames = props.copyData?.staffNames || [];
  // personList.value = props.copyData?.staffs || [];
  nextTick(() => {
    copyDialog.value?.openDialog();
  });
};
defineExpose({ openDialog });
</script>
<style scoped lang="scss">
:deep(.copyBoxFrom) {
  width: 100%;
}
:deep(.t_layout_page) {
  .header_wrap {
    display: flex !important;
  }
}
</style>
