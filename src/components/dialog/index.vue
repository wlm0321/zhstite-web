<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-21 14:54:32
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-09 15:37:50
 * @Description: 
 * @FilePath: \ztportal-web\src\components\dialog\index.vue
 * 
-->
<template>
  <div>
    <el-dialog
      v-model="dialogVisible"
      :title="props.title"
      :width="props.width"
      :height="props.height"
      :draggable="props.draggable"
      :class="customClass"
      top="0"
      :destroy-on-close="true"
      :close-on-click-modal="false"
      :appendToBody="props.appendToBody"
      @close="cancel"
    >
      <slot name="header"></slot>
      <slot></slot>
      <template #footer v-if="props.footer">
        <span class="dialog-footer">
          <el-button type="primary" size="large" @click="submit" :loading="false">{{ props.footerBtnText || "确认" }}</el-button>
          <el-button v-if="props.cancelBtn === '申请退回'" @click="nopass" size="large">{{ props.cancelBtn }}</el-button>
          <el-button v-else @click="cancel" size="large">取消</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";

interface dialog {
  title: string;
  width?: string;
  draggable?: boolean;
  footer?: boolean;
  customClass?: string;
  footerBtnText?: string;
  cancelBtn?: any;
  height?: string;
  top?: string;
  appendToBody?: boolean;
}
const props = withDefaults(defineProps<dialog>(), {
  title: "安全设置",
  width: "500px",
  height: "100%",
  footerBtnText: "确认",
  cancelBtn: null,
  draggable: false,
  footer: true,
  customClass: "",
  top: "15vh",
  appendToBody: false
});
const dialogVisible = ref(false);
const openDialog = () => {
  dialogVisible.value = true;
};
//注册emit
const emits = defineEmits(["submit", "cancel", "nopass"]);
const submit = () => {
  emits("submit");
};
const cancel = () => {
  emits("cancel");
  dialogVisible.value = false;
};
const nopass = () => {
  emits("nopass");
};
defineExpose({ openDialog, dialogVisible, cancel, nopass });
</script>
<style lang="scss" scoped>
:deep(.organizationDialog .el-dialog__body) {
  padding: 10px;
}

:deep(.el-dialog__body) {
  background: #eff2f9;
}
:deep(.el-dialog__headerbtn) {
  top: 0;
}
:deep(.el-dialog__title) {
  font-size: 14px;
  font-family: PingFangHK, PingFangHK;
  font-weight: 500;
  color: #000000;
}
:deep(.el-dialog__footer) {
  padding: 0;
  .dialog-footer {
    width: 100%;
    height: 62px;
    display: flex;
    align-items: center;
    justify-content: center;
    background: #f2f4f7;
  }

  .el-button {
    width: 100px;
    height: 32px;
    border-radius: 4px;
  }
}
</style>
<style lang="scss">
.personelDialog {
  .el-dialog__footer {
    padding: 0;
  }
  .dialog-footer {
    width: 100%;
    height: 62px;
    display: flex;
    align-items: center;
    justify-content: center;
    background: #f2f4f7;
  }
}
</style>
