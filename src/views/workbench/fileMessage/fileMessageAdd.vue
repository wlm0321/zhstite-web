<template>
  <div class="home flex-box flex-direction-c">
    <!-- 返回 -->
    <breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <t-layout-page class="mt10 newForm flex-box flex1">
      <t-layout-page-item class="flex-box flex1">
        <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts">
          <template #submitType>
            <el-radio-group v-model="formOpts.formData.fileNoticeType">
              <el-radio :value="101">文件</el-radio>
              <el-radio :value="102">通知</el-radio>
              <el-radio :value="103">党群</el-radio>
            </el-radio-group>
          </template>
          <template #subObject>
            <el-select multiple v-model="formOpts.formData.organizeIds" class="m-2" placeholder="请选择">
              <el-option v-for="item in subObjectOptions" :key="item.id" :label="item.shortName" :value="item.id"> </el-option>
            </el-select>
          </template>
          <template #editor>
            <t-editor ref="editor" :value="formOpts.formData.content" :disabled="disabled" @get-content="getContent" />
          </template>
          <template #fileUpload>
            <UploadFileMul
              :text="'文件上传'"
              v-model:list="formOpts.formData.file"
              :limit="50"
              :accept="'.rar,.zip,.doc,.docx,.pdf,.jpg,.png,.exl,.xls,.xlsx'"
              :size="100"
            ></UploadFileMul>
          </template>
          <template #mainBody>
            <el-input
              v-model="formOpts.formData.publishOrganizeName"
              placeholder="请选择"
              readonly
              @click="changeParentIdDialog"
            />
          </template>
          <template #isUp>
            <el-switch v-model="formOpts.formData.top" :active-value="1" :inactive-value="0" />
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <parentIdAddDialog @parent-name="parentName" ref="organizationRef" @refresh="refresh"></parentIdAddDialog>
  </div>
</template>

<script setup lang="ts">
import TEditor from "@/components/TEditor/index.vue";
import { useUserStore } from "@/store/modules/user";
const store = useUserStore();
const { userInfo } = storeToRefs(store);
import UploadFileMul from "@/components/uploadOne/UploadFileMul.vue";
import breadcrumb from "@/components/breadcrumb/index.vue";
import parentIdAddDialog from "./components/organizationDialog.vue";
import { addFileMessage, fileMessageInfo, myScopePortalOrganizes, editFileMessage } from "@/api/workbench/file";
import { ref, reactive } from "vue";
// import { cloneDeep } from "lodash";
import { parseTime, deepClone } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useRouter } from "vue-router";
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const router = useRouter();
// 返回
const tabBack = () => {
  router.push({ path: `/${routePath.value[1]}/fileMessage/fileMessageEdit` });
};
const breadcrumbTitle = ref("返回");
const breadcrumbList: any = ref([]);
if (route.query.fileNoticeId) {
  breadcrumbList.value = reactive([
    { name: "文件通知", path: `/${routePath.value[1]}/fileMessage` },
    { name: "后台管理", path: `/${routePath.value[1]}/fileMessage/fileMessageEdit` },
    { name: "编辑", path: "" }
  ]);
} else {
  breadcrumbList.value = reactive([
    { name: "文件通知", path: `/${routePath.value[1]}/fileMessage` },
    { name: "后台管理", path: `/${routePath.value[1]}/fileMessage/fileMessageEdit` },
    { name: "新增", path: "" }
  ]);
}
const disabled = ref(false);
const fileNoticeId = useRoute();
const subObjectOptions = ref();

const organizationRef = ref();
const changeParentIdDialog = () => {
  organizationRef.value?.openDialog();
};
const parentName = (obj: { id: number; shortName: string }) => {
  formOpts.formData.publishOrganizeId = obj.id;
  formOpts.formData.publishOrganizeName = obj.shortName;
};
const refresh = () => {
  //刷新
};

// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
// 提交formOpts.ref 方式form表单
const getFileMessageInfo = () => {
  fileMessageInfo(fileNoticeId.query).then((res: any) => {
    formOpts.formData = res.data;
    if (formOpts.formData.top == 0) {
      // 如果不是置顶获取当前时间
      formOpts.formData.topExpirationTime = new Date().getTime();
    } else {
      formOpts.formData.topExpirationTime = parseTime(formOpts.formData.topExpirationTime, "{y}-{m}-{d}");
    }
    if (!formOpts.formData.publishTime) {
      // 如果 topExpirationTime 为空，获取当前时间并设置为 topExpirationTime
      formOpts.formData.publishTime = new Date().getTime();
    } else {
      formOpts.formData.publishTime = parseTime(formOpts.formData.publishTime, "{y}-{m}-{d} {h}:{i}");
    }
    // 如果附件返回为null 添加数组
    if (res.data.file == null) {
      res.data.file = [];
    } else {
      formOpts.formData.file = res.data.file;
    }
  });
};
if (fileNoticeId.query.fileNoticeId) {
  getFileMessageInfo();
}
const getContent = (v: any) => {
  formOpts.formData.introduction = v.text;
  formOpts.formData.content = v.value;
};
// 草稿
const draftForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.publishTime = new Date(params.publishTime).getTime();
    params.topExpirationTime = new Date(params.topExpirationTime).getTime();
    params.fileNoticeStatus = 101;
    console.log("最终数据", params);
    if (fileNoticeId.query.fileNoticeId) {
      editFileMessage(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          tabBack();
        }
      });
    } else {
      addFileMessage(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          tabBack();
        }
      });
    }
  });
};
//  发布
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.publishTime = new Date(params.publishTime).getTime();
    params.topExpirationTime = new Date(params.topExpirationTime).getTime();
    params.fileNoticeStatus = "103";
    console.log("最终数据", params);
    if (fileNoticeId.query.fileNoticeId) {
      editFileMessage(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          tabBack();
        }
      });
    } else {
      addFileMessage(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          tabBack();
        }
      });
    }
  });
};
const formOpts: any = reactive({
  ref: null,
  formData: {
    title: null, // 标题
    fileNoticeType: null, // 发布类型
    organizeIds: [], // 发布对象
    file: [], //附件
    content: null, // 发布内容
    introduction: "",
    publishTime: new Date().getTime(), // el日期选择范围
    publishOrganizeId: null, // 发布单位id
    // publishOrganizeName: userInfo.value.portalName, // 发布主体
    top: null, // 置顶
    topExpirationTime: new Date().getTime() // 置顶截止时间
  },
  fieldList: [
    {
      label: "发布标题",
      value: "title",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: { maxlength: 200 }
    },
    { label: "发布类型", value: "fileNoticeType", slotName: "submitType", widthSize: 1 },
    {
      label: "发布对象",
      value: "organizeIds",
      slotName: "subObject",
      widthSize: 2
    },
    {
      label: "发布内容",
      value: "content",
      type: "textarea",
      comp: "el-input",
      slotName: "editor",
      widthSize: 1
    },
    {
      label: "附件上传",
      slotName: "fileUpload",
      widthSize: 1
    },
    {
      label: "发布时间",
      value: "publishTime",
      type: "datetime",
      widthSize: 2,
      width: "240px",
      comp: "el-date-picker",
      bind: {
        format: "YYYY-MM-DD HH:mm",
        timeFormat: "HH:mm"
      }
    },
    {
      label: "发布单位",
      value: "publishOrganizeName",
      type: "input",
      comp: "el-input",
      slotName: "mainBody",
      widthSize: 2
    },
    // {
    //   label: "发布主体",
    //   value: "publishOrganizeName",
    //   type: "input",
    //   width: "240px",
    //   widthSize: 2,
    //   comp: "el-input",
    //   bind: () => {
    //     return {
    //       disabled: true
    //     };
    //   }
    // },
    {
      label: "是否置顶",
      type: "top",
      widthSize: 2,
      slotName: "isUp"
    },
    {
      label: "置顶截止时间",
      value: "topExpirationTime",
      width: "240px",
      type: "date",
      widthSize: 2,
      comp: "el-date-picker"
      //   bind: {
      //     rangeSeparator: "-",
      //     startPlaceholder: "开始日期",
      //     endPlaceholder: "结束日期",
      //     valueFormat: "YYYY-MM-DD"
      //   }
    }
  ],
  operatorList: [
    { label: "立即发布", type: "primary", fun: submitForm, size: "large" },
    { label: "存草稿", type: "default", fun: draftForm, size: "large" }
  ],
  rules: {
    title: [{ required: true, message: "请输入发布标题", trigger: "blur" }],
    // publishOrganizeName: [{ required: true, message: "请输入发布单位", trigger: "blur" }],
    content: [{ required: true, message: "请输入内容", trigger: "blur" }],
    fileNoticeType: [{ required: true, message: "请选择发布类型", trigger: "change" }],
    publishTime: [{ required: true, message: "请选择发布时间", trigger: "change" }],
    organizeIds: [{ required: true, message: "请选择发布对象", trigger: "change" }]
  }
});
const getMyPortalOrganizes = async () => {
  let res = await myScopePortalOrganizes({ accessCode: 156695 });
  if (res.code === 20000) {
    subObjectOptions.value = res.data.array;
    console.log(userInfo.value, 55);
  }
};
onMounted(() => {
  getMyPortalOrganizes();
});
</script>

<style scope lang="scss">
.home {
  overflow: hidden;
  width: 100%;
  height: 100%;
  background-color: #fff;
  padding-bottom: 60px;
  .noPass {
    background: #dedede;
    padding: 30px 75px;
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

  .newForm {
    // width: 80%;
    .uploadFile {
      display: flex;
      align-items: center;
      border-radius: 10px;
      border: 1px dashed var(--el-border-color);
      padding: 2px 4px;
    }
  }
  .tForm {
    width: 80%;
  }
}
</style>
