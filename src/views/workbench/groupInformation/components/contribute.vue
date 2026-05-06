<template>
  <!-- <div class="home"> -->
  <!-- 返回 -->
  <dialogCom v-bind="DialogProps" ref="Dialog" :customClass="'organizationDialog'" @submit="submitForm" @cancel="close">
    <div class="flex-box flex-direction-c" style="height: 600px">
      <div class="noPass" v-if="formOpts.formData.check && formOpts.formData.check.checkStatus == 103">
        <div class="reason">
          <div class="reason-header">审核不通过</div>
          <div class="reason-txt mt5">{{ formOpts.formData.check.reason }}</div>
          <div class="mt5">
            <span style="font-weight: 500">审批人：{{ formOpts.formData.check.checkName }}</span>
            <span class="ml10" style="font-weight: 500"
              >审批时间：{{ parseTime(formOpts.formData.check.checkTime, "{y}.{m}.{d} {h}:{i}") }}</span
            >
          </div>
        </div>
      </div>
      <t-layout-page class="pd10">
        <t-layout-page-item>
          <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="widthSize">
            <template #subObject>
              <el-select v-model="formOpts.formData.organizeId" class="m-2" placeholder="请选择" style="width: 600px">
                <el-option v-for="item in subObjectOptions" :key="item.id" :label="item.name" :value="item.id">
                  <!-- <el-checkbox v-model="item.check" :label="item.name" size="large" /> -->
                </el-option>
              </el-select>
            </template>
            <template #editor>
              <t-editor ref="editor" :disabled="disabled" :value="formOpts.formData.content" @get-content="getContent" />
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </div>
  </dialogCom>
  <!-- </div> -->
</template>

<script setup lang="ts">
import TEditor from "@/components/TEditor/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { contribute, infoGroupInformation, organizeList } from "@/api/workbench/groupInformation";
import { ref, reactive } from "vue";
import { parseTime, deepClone } from "@/utils";
import { storeToRefs } from "pinia";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const widthSize: any = ref(1);
const groupId = ref();
const DialogProps = { title: "投稿", footer: true, width: "754px", height: "400px", top: "auto" };
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
// 返回
const openDialog = (groupInfoId?: any) => {
  (formOpts.formData = {
    title: null, // 标题
    type: null, // 发布类型
    organizeId: null, // 发布对象
    groupInformationStatus: null, // 发布状态
    content: null, // 发布内容
    introduction: null,
    publishStaffId: userInfo.value.userId,
    check: {
      checkStatus: null,
      reason: null,
      checkTime: null
    }
  }),
    TFormDemo.value?.clearValidate();
  Dialog.value?.openDialog();
  if (groupInfoId) {
    groupId.value = groupInfoId;
    getInfoGroupInformation(groupInfoId);
  }
};
defineExpose({ openDialog });
const disabled = ref(false);
const getContent = (v: any) => {
  formOpts.formData.introduction = v.value?.length && !v.text.length ? formOpts.formData.introduction : v.text;
  formOpts.formData.content = v.value;
};
const subObjectOptions = ref();

// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
// 提交formOpts.ref 方式form表单
const getInfoGroupInformation = (groupInfoId: any) => {
  infoGroupInformation({ groupInformationId: groupInfoId }).then((res: any) => {
    formOpts.formData = res.data;
  });
};
// 发布
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let formData = deepClone(formOpts.formData);
    formData.groupInformationStatus = 102;
    let res = await contribute(formData);
    if (res.code === 20000) {
      $ElMessage.success({ message: "发布成功" });
      Dialog.value!.dialogVisible = false;
    }
  });
};
// 关闭
const close = () => {
  Dialog.value!.dialogVisible = false;
};

const formOpts: any = reactive({
  ref: null,
  formData: {
    title: null, // 标题
    type: null, // 发布类型
    organizeId: null, // 发布对象
    groupInformationStatus: null, // 发布状态
    content: null, // 发布内容
    publishStaffId: userInfo.value.userId,
    check: {
      checkStatus: null,
      reason: null,
      checkTime: null
    }
  },
  fieldList: [
    {
      label: "投稿标题",
      value: "title",
      type: "input",
      comp: "el-input",
      width: "600px",
      labelWidth: "10px",
      bind: { maxlength: 50 }
    },
    {
      label: "投稿部门",
      width: "600px",
      value: "organizeId",
      labelWidth: "0px",
      slotName: "subObject"
    },
    {
      label: "信息类型",
      value: "type",
      type: "input",
      comp: "el-input",
      labelWidth: "0px",
      width: "600px",
      bind: { maxlength: 10 }
    },
    {
      label: "发布内容",
      value: "content",
      type: "textarea",
      comp: "el-input",
      slotName: "editor"
    }
  ],
  operatorList: [],
  rules: {
    title: [{ required: true, message: "请输入发布标题", trigger: "blur" }],
    content: [{ required: true, message: "请输入内容", trigger: "blur" }],
    type: [{ required: true, message: "请输入信息类型", trigger: "blur" }],
    organizeId: [{ required: true, message: "请选择投稿部门", trigger: "change" }]
  }
});
const getMyPortalOrganizes = async () => {
  let res = await organizeList();
  if (res.code === 20000) {
    subObjectOptions.value = res.data.array;
  }
};
onMounted(() => {
  getMyPortalOrganizes();
});
</script>

<style scope lang="scss">
.noPass {
  background: #f2f2f2;
  width: 734px;
  height: 120px;
  margin-left: 10px;
  .reason {
    margin-left: 80px;
    padding-top: 20px;
    .mt20 {
      margin-top: 20px;
    }
    .reason-header {
      font-size: 20px;
      color: #ff5851;
      font-weight: 700;
    }
  }
}

.back-box {
  width: 55px;
  cursor: pointer;

  .back {
    width: 18px;
    height: 18px;
    margin-right: 5px;
  }
}
.pd10 {
  border-radius: 6px;
  padding: 10px !important;
}
::-webkit-scrollbar {
  display: none;
}
</style>
