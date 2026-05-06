<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-09 11:20:22
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-09 17:15:08
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\metting\components\exportRecordDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="exportRecordDialogRef" :customClass="'exportRecordDialog'">
    <div class="exportRecordBox flex-box">
      <!-- 表单 -->
      <t-layout-page class="exportRecorFrom">
        <t-layout-page-item>
          <t-form ref="addRecordForm" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
            <template #roomOrganizeId>
              <el-select class="" v-model="formOpts.formData.roomOrganizeId" placeholder="请选择">
                <el-option
                  v-for="(item, index) in organizeList"
                  :key="index + 'meetingRoomList'"
                  :label="item.shortName"
                  :value="item.organizeId"
                />
              </el-select>
            </template>
            <template #time>
              <div class="flex-box">
                <el-date-picker
                  v-model="formOpts.formData.fromTime"
                  type="date"
                  placeholder="选择开始日期"
                  format="YYYY-MM-DD"
                  value-format="x"
                />
                <div class="ml10 mr10">至</div>
                <el-date-picker
                  v-model="formOpts.formData.toTime"
                  type="date"
                  placeholder="选择结束日期"
                  format="YYYY-MM-DD"
                  value-format="x"
                />
              </div>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
      <div class="dialog-footer flex-box mt20 flex-ver">
        <el-button @click="save" type="primary" :loading="exportLoading">确认</el-button>
        <el-button @click="closeDialog">取消</el-button>
      </div>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { myScopePortalAndRootOrganizes, meetingRecordExport } from "@/api/workbench/metting";
import { exportStatement, downloadRes } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const DialogProps = { title: "导出记录", footer: false, width: "480px" };
const exportRecordDialogRef = ref();
//校验时间段
const validatorTime = (rule: { message: string | undefined }, value: string, callback: any) => {
  if (!formOpts.formData.fromTime || !formOpts.formData.toTime) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
// 获取ref
const addRecordForm: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    roomOrganizeId: "",
    fromTime: "",
    toTime: ""
  },
  fieldList: [
    { label: "选择组织:", value: "roomOrganizeId", labelWidth: "90px", slotName: "roomOrganizeId" },
    { label: "选择时间段:", value: "time", labelWidth: "90px", slotName: "time" }
  ],
  rules: {
    roomOrganizeId: [{ required: true, message: "请选择组织", trigger: "blur" }],
    time: [{ required: true, message: "请选择导出时间", trigger: "change", validator: validatorTime }]
  }
});
// 我有权限的门户单位列表+集团
const organizeList: any = ref([]);
const getMyScopePortalAndRootOrganizes = async () => {
  let postData = {
    accessCode: 705694
  };
  let res = await myScopePortalAndRootOrganizes(postData);
  if (res.code === 20000) {
    organizeList.value = res.data.array;
    if (organizeList.value.length > 0) {
      formOpts.formData.roomOrganizeId = organizeList.value[0].organizeId;
    }
  }
};
const exportNotify = ref(); // Notification 通知
let addClickEvent = ref(); // 取消导出 fn
let exportTimer = ref(); //定时开关
let exportLoading = ref(false); // 按钮开关

const save = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    exportLoading.value = true;
    exportNotify.value = exportStatement("提示", "warning", true, 2000, closeExport);
    if (addClickEvent.value) {
      document.getElementById("exportBtn")?.removeEventListener("click", addClickEvent.value);
    }
    exportTimer.value = setTimeout(async () => {
      await meetingRecordExportApi();
    }, 500);
    addClickEvent.value = closeExport;
    nextTick(() => {
      document.getElementById("exportBtn")?.addEventListener("click", addClickEvent.value);
    });
  });
};
// 导出会议日程记录
const meetingRecordExportApi = async () => {
  let postData = {
    ...formOpts.formData
  };
  let res = await meetingRecordExport(postData);
  if (res.code === 901060) {
    exportLoading.value = false;
    exportNotify.value.close();
    clearInterval(exportTimer.value);
    $ElMessage.error({ message: "数据导出失败，请稍后重试或联系系统管理员" });
  } else {
    if (res.code !== 20000) {
      exportLoading.value = false;
      clearInterval(exportTimer.value);
      $ElMessage.error({ message: "数据导出失败，请稍后重试或联系系统管理员" });
    } else if (res.code === 20000) {
      $ElMessage.success({ message: "数据导出成功" });
    }
    if (res.data.value) {
      let valueList = res.data.value.split("/");
      downloadRes(res.data.value, valueList[valueList.length - 1]);
      exportLoading.value = false;
      clearInterval(exportTimer.value);
      closeDialog();
    }
  }
};
const closeExport = () => {
  exportLoading.value = false;
  exportNotify.value.close();
  clearInterval(exportTimer.value);
};
const openDialog = () => {
  exportRecordDialogRef.value?.openDialog();
};
const closeDialog = () => {
  exportRecordDialogRef.value?.cancel();
};
onMounted(async () => {
  await getMyScopePortalAndRootOrganizes();
});
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.exportRecorFrom) {
  width: 100%;
}
.exportRecordBox {
  flex-direction: column;
}
</style>
