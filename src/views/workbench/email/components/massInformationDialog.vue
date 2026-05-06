<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-10 15:38:06
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-11 14:38:20
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\email\components\massInformationDialog.vue
 * 
-->
<template>
  <!-- @submit="submitForm" @cancel="cancel" -->
  <dialogCom v-bind="DialogProps" :title="props.title" ref="massInformationRef" @submit="submitForm">
    <div class="massInformation">
      <t-layout-page class="massFrom">
        <t-layout-page-item>
          <t-form ref="massFrom" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1">
            <template #download>
              <div class="flex-box flex-direction-c">
                <div>第一步: 请先下载导入模版，并按模版要求录入数据。</div>
                <el-button class="flex-box w50Per" @click="downloadTemplate">个性群发模版下载</el-button>
              </div>
            </template>
            <template #url>
              <div class="flex-box flex-direction-c">
                <div>第二步: 数据录入完成后，请上传模版。</div>
                <!-- <el-button type="primary" class="flex-box w50Per">个性群发模版下载</el-button> -->
                <uploadOne
                  :slotName="'trigger'"
                  v-model:imgUrl="formOpts.formData.url"
                  :validFormat="['xlsx', 'xls']"
                  :imit="1"
                  @change-img-list="changeUpload"
                >
                  <el-button type="primary">上传文件</el-button>
                </uploadOne>
                <div>{{ formOpts.formData.name }}</div>
              </div>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
//0915
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { downloadRes } from "@/utils/index";
import uploadOne from "@/components/uploadOne/index.vue";
import { emailRecordUpload } from "@/api/workbench/email";
const props = withDefaults(defineProps<{ title?: string }>(), {
  title: "个性群发"
});
const DialogProps = { footer: true, width: "480px", footerBtnText: "提交" };
const massFrom: any = ref<HTMLElement | null>(null);
const massInformationRef = ref();
const formOpts: any = reactive({
  ref: null,
  formData: {
    url: "",
    name: "",
    size: ""
  },
  fieldList: [
    { value: "download", labelWidth: "0px", slotName: "download" },
    { value: "url", labelWidth: "0px", slotName: "url" }
  ],
  rules: {
    url: [{ required: true, message: "请上传模版", trigger: ["change", "blur"] }]
  }
});
const downloadTemplate = () => {
  downloadRes("https://oss.zhihanyun.com/1725956017394_站内信群发模版.xlsx", "个性群发模版.xlsx");
};
// 回调上传
const changeUpload = (row: any) => {
  // console.log(row);
  formOpts.formData = { ...row };
};
const emits = defineEmits<{
  /**
   * 模板回调
   */
  (e: "onChangeMass", obj: any): void;
}>();

// 提交
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let postData = {
      url: formOpts.formData.url
    };
    let res = await emailRecordUpload(postData);
    if (res.code === 20000) {
      emits("onChangeMass", { data: res.data.array, ...formOpts.formData });
      cancel();
    }
  });
};
const openDialog = () => {
  massInformationRef.value?.openDialog();
};
const cancel = () => {
  massInformationRef.value?.cancel();
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.massInformation {
  width: 100%;
  padding: 15px;
  background: #fff;
  color: #000;
  :deep(.el-form-item__content) {
    margin-left: 0 !important;
  }
}
</style>
