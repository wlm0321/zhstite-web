<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-05-07 16:57:22
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-08 10:36:26
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\useCarManage\components\carriage\otherDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" :title="props.title" ref="editForm" @cancel="cancel">
    <!-- table -->
    <div class="other_dialog">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="otherForm" v-model="formOpts.ref" :formOpts="formOpts">
            <template #expenses>
              <el-input disabled v-model="formOpts.formData.expenses" placeholder="">
                <template #suffix>
                  <span>元</span>
                </template></el-input
              >
            </template>
            <template #mileage>
              <el-input disabled v-model="formOpts.formData.mileage" placeholder="">
                <template #suffix>
                  <span>公里</span>
                </template></el-input
              >
            </template>
            <template #createTime>
              <el-input disabled v-model="parsedCreateTime" placeholder=""></el-input>
            </template>
            <template #attachment>
              <el-image
                class="att_image"
                v-for="(item, index) in formOpts.formData.attachment"
                :src="item.url"
                :key="index + 'attachment'"
                :max-scale="3"
                :min-scale="0.2"
                fit="cover"
                :initial-index="index"
                :preview-src-list="urlList"
                style="width: 80px; height: 80px"
              ></el-image>
            </template>
          </t-form>
          <div v-if="props.isView == false" class="flex-box flex-ver-h" style="margin-top: -15px">
            <el-button @click="pass" type="primary">审批通过</el-button>
            <el-button @click="nopass" type="default">退回申请</el-button>
          </div>
        </t-layout-page-item>
      </t-layout-page>
    </div>
  </dialogCom>
  <dialogCom v-bind="reasonProps" ref="reasonRef" @submit="reasonSubmitForm">
    <t-layout-page>
      <t-layout-page-item>
        <t-form ref="reasonTFormDemo" v-model="reasonFormOpts.ref" :formOpts="reasonFormOpts" :labelWidth="'110px'"> </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>
<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { carOtherItemInfo, carOtherItemApproval } from "@/api/workbench/useCarManage";
import { parseTime } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const props = withDefaults(defineProps<{ title?: string; currentRow: any; isView: any }>(), {
  title: "其他申请",
  currentRow: () => ({}),
  isView: false
});
const editForm = ref();
const emits = defineEmits(["updateData"]);
const DialogProps = { footer: false, width: "600px" };
const formOpts: any = reactive({
  ref: null,
  formData: {},
  fieldList: [
    {
      label: "申请人:",
      value: "staffName",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      textShow: true,
      bind: (): any => {
        return {
          disabled: true
        };
      }
    },
    {
      label: "车牌号:",
      value: "carNumber",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: (): any => {
        return {
          disabled: true
        };
      }
    },
    {
      label: "申请项目:",
      value: "CarOtherItemTypeIntro",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: (): any => {
        return {
          disabled: true
        };
      }
    },
    {
      label: "时间:",
      value: "createTime",
      // type: "input",
      // comp: "el-input",
      widthSize: 1,
      slotName: "createTime"
      // render: (createTime: any) => {
      //   return h("span", {}, { default: () => createTime / 2 });
      // },
      // bind: (): any => {
      //   return {
      //     disabled: true
      //   };
      // }
    },
    {
      label: "产生费用:",
      value: "expenses",
      type: "input",
      widthSize: 1,
      slotName: "expenses"
    },
    {
      label: "当前里程:",
      value: "mileage",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      slotName: "mileage"
    },
    {
      label: "备注:",
      value: "remark",
      type: "textarea",
      comp: "el-input",
      widthSize: 1,
      bind: (): any => {
        return {
          disabled: true
        };
      }
    },
    {
      label: "凭证:",
      value: "attachment",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      slotName: "attachment"
    }
  ]
});
const cancel = () => {
  editForm.value.dialogVisible = false;
};
const pass = async () => {
  let params = {
    approvalStatus: 101,
    carOtherItemId: props.currentRow.carOtherItemId
  };
  let res = await carOtherItemApproval(params);
  if (res.code === 20000) {
    $ElMessage.success({ message: "审批成功" });
    cancel();
    emits("updateData");
  }
};
const nopass = async () => {
  reasonTFormDemo.value?.clearValidate();
  reasonFormOpts.formData.notPassReason = null;
  reasonRef.value.dialogVisible = true;
};
// 提交退回原因表单
const reasonSubmitForm = async () => {
  reasonFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = {
      approvalStatus: 102,
      carOtherItemId: props.currentRow.carOtherItemId,
      notPassReason: reasonFormOpts.formData.notPassReason
    };
    let res = await carOtherItemApproval(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "提交成功" });
      reasonRef.value.dialogVisible = false;
      cancel();
      emits("updateData");
    }
  });
};
const reasonRef = ref();
const reasonProps = ref({ title: "退回原因", footer: true, width: "800px", footerBtnText: "提交" });
const reasonTFormDemo: any = ref<HTMLElement | null>(null);
const reasonFormOpts: any = reactive({
  ref: null,
  formData: {
    notPassReason: null // 原因
  },
  fieldList: [
    {
      label: "原因",
      value: "notPassReason",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: { maxlength: 100 }
    }
  ],
  rules: {
    notPassReason: [{ required: true, message: "请输入原因", trigger: "blur" }]
  }
});

const urlList: any = ref([]);
const parsedCreateTime = ref();
const getCarOtherItemInfo = async (row: any) => {
  let postData = {
    carOtherItemId: row.carOtherItemId
  };
  let res = await carOtherItemInfo(postData);
  if (res.code === 20000) {
    urlList.value = [];
    formOpts.formData = res.data;
    parsedCreateTime.value = parseTime(res.data.createTime, "{y}-{m}-{d} {h}:{i}");
    res.data.attachment?.map((item: any) => {
      urlList.value.push(item.url);
    });
  }
};
const openDialog = () => {
  editForm.value?.openDialog();
};
watch(
  () => props.currentRow.carOtherItemId,
  () => {
    getCarOtherItemInfo(props.currentRow);
  }
);
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.other_dialog) {
  max-height: 600px;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  .att_image {
    display: flex;
    flex-wrap: wrap;
    margin-right: 10px;
    margin-bottom: 10px;
  }
  .slot_label {
    align-items: flex-start;
  }
}
</style>
