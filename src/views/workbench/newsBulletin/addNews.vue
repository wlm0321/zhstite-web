<template>
  <div class="home flex-box flex-direction-c" style="padding: 0px 20px 20px 20px">
    <!-- 返回 -->
    <breadcrumb class="breadcrumb" :breadcrumbList="breadcrumbList" @tab-back="toBack"></breadcrumb>
    <div class="noPass" v-if="formOpts.formData.newsNoticeApproval && formOpts.formData.newsNoticeApproval.operatorName !== ''">
      <div class="no-title flex-box flex-ver-v">
        <el-icon :size="18"><WarningFilled /></el-icon>
        <div class="ml6">审核不通过</div>
      </div>
      <div class="mt5 font14 color-333">{{ formOpts.formData.newsNoticeApproval.reason }}</div>
      <div class="mt5 font14 color-666">
        <span>审批人：{{ formOpts.formData.newsNoticeApproval.operatorName }}</span>
        <span class="ml10">
          审批时间：{{ parseTime(formOpts.formData.newsNoticeApproval.updateTime, "{y}-{m}-{d} {h}:{i}") }}
        </span>
      </div>
    </div>
    <t-layout-page class="newForm">
      <t-layout-page-item>
        <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="widthSize">
          <template #submitType>
            <div
              class="flex-box flex-ver"
              style="background-color: #edf3f9; width: 80px; border: 1px #004a9a solid; border-radius: 5px; color: #004a9a"
            >
              <span v-show="types === '101'">新闻中心</span>
              <span v-show="types === '102'">直击一线</span>
              <span v-show="types === '103'">转型评述</span>
              <span v-show="types === '104'">公告公示</span>
            </div>
          </template>
          <template #publishOrganizeIds>
            <!-- 发布对象 -->
            <el-select
              multiple
              :disabled="appType === '1'"
              v-model="formOpts.formData.publishOrganizeIds"
              class="m-2"
              placeholder="请选择"
            >
              <el-option v-for="item in publishOrganizeIOptions" :key="item.id" :label="item.shortName" :value="item.id">
              </el-option>
            </el-select>
          </template>
          <template #editor>
            <t-editor t-editor ref="editor" :value="formOpts.formData.content" :disabled="disabled" @get-content="getContent" />
          </template>
          <template #bloc>
            <el-radio-group v-model="formOpts.formData.bloc" class="ml-4">
              <el-radio :value="1" size="large">是</el-radio>
              <el-radio :value="0" size="large">否</el-radio>
            </el-radio-group>
          </template>
          <template #cover>
            <uploadOne v-model:imgUrl="formOpts.formData.cover" :class="'news-uploader'"></uploadOne>
          </template>
          <template #fileUpload>
            <UploadFileMul
              :text="'文件上传'"
              v-model:list="formOpts.formData.newsNoticeAttachList"
              :limit="5"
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
            <el-radio-group v-model="formOpts.formData.top" class="ml-4">
              <el-radio :value="1" size="large">是</el-radio>
              <el-radio :value="0" size="large">否</el-radio>
            </el-radio-group>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <!-- 不通过弹框 -->
    <dialogCom v-bind="DialogProps" title="请输入原因" ref="Dialog" :width="'400px'" @submit="noThrough">
      <div class="tForm">
        <el-input v-model="reason" placeholder="请输入原因" maxlength="50" />
      </div>
    </dialogCom>
    <parentIdAddDialog @parent-name="parentName" ref="organizationRef" @refresh="refresh"></parentIdAddDialog>
  </div>
</template>

<script setup lang="ts">
import TEditor from "@/components/TEditor/index.vue";
import { deepClone } from "@/utils";
import UploadFileMul from "@/components/uploadOne/UploadFileMul.vue";
import uploadOne from "@/components/uploadOne/index.vue";
import { parseTime } from "@/utils";
import { myScopePortalOrganizes } from "@/api/index";
import { useRouter, useRoute } from "vue-router";
import dialogCom from "@/components/dialog/index.vue";
import breadcrumb from "@/components/breadcrumb/index.vue";
import parentIdAddDialog from "./components/organizationDialog.vue";
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
import { newsNoticeInfo, newsNoticeAdd, newsNoticeEdit, approvalDeal, pendingApprovalInfo } from "@/api/workbench/news";
const store = useUserStore();
const { userInfo } = storeToRefs(store);
import { useUserStore } from "@/store/modules/user";
import { ref, reactive } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const router = useRouter();
const widthSize: any = ref(1);
const tabsMenuValue = useRoute();
// 发布类型
const types = ref();
types.value = tabsMenuValue.query.tabsMenuValue;
const appType = ref();
appType.value = tabsMenuValue.query.appType;

const breadcrumbList: any = ref([]);
if (route.query.newsNoticeId) {
  breadcrumbList.value = reactive([
    { name: "新闻公告", path: `/${routePath.value[1]}/newsBulletin` },
    { name: "后台管理", path: `/${routePath.value[1]}/newsBulletin/manageBackend?newsBulletinType=101` },
    { name: "编辑", path: "" }
  ]);
} else {
  breadcrumbList.value = reactive([
    { name: "新闻公告", path: `/${routePath.value[1]}/newsBulletin` },
    { name: "后台管理", path: `/${routePath.value[1]}/newsBulletin/manageBackend?newsBulletinType=101` },
    { name: "新增", path: "" }
  ]);
}
// 返回
const toBack = () => {
  router.push({
    path: `/${routePath.value[1]}/newsBulletin/manageBackend`,
    query: { newsBulletinType: route.query.tabsMenuValue }
  });
};
const disabled = ref(false);
const getContent = (v: any) => {
  formOpts.formData.introduction = v.value?.length && !v.text?.length ? formOpts.formData.introduction : v.text;
  formOpts.formData.content = v.value;
};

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

const publishOrganizeIOptions = ref();
// 弹框
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { footer: true };

// 立即发布
const TFormDemo: any = ref<HTMLElement | null>(null);
const submitForm = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.publishTime = new Date(params.publishTime).getTime();
    params.status = 100;
    params.organizeId = userInfo.value.portalId;
    if (params.top === 1) {
      if (params.topEndTime === 0) {
        params.topEndTime = "";
      } else {
        params.topEndTime = new Date(params.topEndTime).getTime();
      }
    } else {
      params.topEndTime = "";
    }
    if (tabsMenuValue.query.newsNoticeId) {
      newsNoticeEdit(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "发布成功" });
          toBack();
        }
      });
    } else {
      newsNoticeAdd(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "发布成功" });
          toBack();
        }
      });
    }
  });
};
// 草稿
const resetForm = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.publishTime = new Date(params.publishTime).getTime();
    params.status = 105;
    params.organizeId = userInfo.value.portalId;
    if (params.top === 1) {
      if (params.topEndTime === 0) {
        params.topEndTime = "";
      } else {
        params.topEndTime = new Date(params.topEndTime).getTime();
      }
    } else {
      params.topEndTime = "";
    }
    console.log("最终数据", params);
    if (tabsMenuValue.query.newsNoticeId) {
      newsNoticeEdit(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          toBack();
        }
      });
    } else {
      newsNoticeAdd(params).then((res: any) => {
        if (res.code === 20000) {
          $ElMessage.success({ message: "保存成功" });
          toBack();
        }
      });
    }
  });
};
// 通过
const through = () => {
  formOpts.ref.validate((valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    params.publishTime = new Date(params.publishTime).getTime();
    params.status = 100;
    params.approvalStatus = 102;
    params.newsNoticeApprovalId = params.newsNoticeApproval.newsNoticeApprovalId;
    if (params.top === 1) {
      if (params.topEndTime === 0) {
        params.topEndTime = "";
      } else {
        params.topEndTime = new Date(params.topEndTime).getTime();
      }
    } else {
      params.topEndTime = "";
    }
    approvalDeal(params).then((res: any) => {
      if (res.code === 20000) {
        $ElMessage.success({ message: "通过成功" });
        toBack();
      }
    });
  });
};

const reason = ref();
const noThroughDialog = () => {
  reason.value = "";
  Dialog.value?.openDialog();
};
// 不通过
const noThrough = () => {
  let params = deepClone(formOpts.formData);
  params.publishTime = new Date(params.publishTime).getTime();
  params.approvalStatus = 103;
  params.reason = reason.value;
  params.newsNoticeApprovalId = params.newsNoticeApproval.newsNoticeApprovalId;
  if (params.top === 1) {
    if (params.topEndTime === 0) {
      params.topEndTime = "";
    } else {
      params.topEndTime = new Date(params.topEndTime).getTime();
    }
  } else {
    params.topEndTime = "";
  }
  if (params.reason === "") {
    $ElMessage.error({ message: "请输入原因" });
    return;
  }
  approvalDeal(params).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "操作成功" });
      toBack();
    }
  });
};

// 获取详情
const getNewsNoticeInfo = () => {
  newsNoticeInfo({ newsNoticeId: tabsMenuValue.query.newsNoticeId }).then((res: any) => {
    formOpts.formData = { ...res.data, portalName: res.data.organizeName, newsNoticeAttachList: res.data.newsNoticeAttachList };
  });
};

// 获取审批详情
const getpendingApprovalInfo = () => {
  pendingApprovalInfo({ newsNoticeId: tabsMenuValue.query.newsNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      formOpts.formData = res.data;
      formOpts.formData.publishOrganizeName = res.data.publishOrganizeName;
      formOpts.formData.newsNoticeAttachList = res.data.newsNoticeAttachList;
      formOpts.formData.publishOrganizeId = res.data.publishOrganizeId;
    }
  });
};

let infoOperator = [
  { label: "立即发布", type: "primary", fun: submitForm, size: "large" },
  { label: "存草稿", type: "default", fun: resetForm, size: "large" }
];
let approvalOperator = [
  { label: "通过", type: "primary", fun: through, size: "large" },
  { label: "不通过", type: "default", fun: noThroughDialog, size: "large" }
];

const formOpts: any = reactive({
  ref: null,
  formData: {
    title: null, // 标题
    type: types, // 发布类型
    publishOrganizeIds: [], // 发布对象
    newsNoticeAttachList: [], //上传文件
    bloc: null, // 集团发文
    cover: "",
    content: "", // 发布内容
    introduction: "", //发布纯文字
    publishTime: new Date(), // 发布时间
    portalName: null, // 发布主体
    publishOrganizeId: null, // 发布单位id
    status: null, // *状态: 0：停用，1：启用(默认为1)',s
    top: null, // 置顶
    topEndTime: "" // 置顶截止时间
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
    { label: "发布类型", value: "type", widthSize: 1, slotName: "submitType" },
    {
      label: "发布对象",
      value: "publishOrganizeIds",
      slotName: "publishOrganizeIds",
      widthSize: 2
    },
    {
      label: "集团发文",
      type: "bloc",
      value: "bloc",
      slotName: "bloc"
    },
    {
      label: "新闻封面",
      type: "cover",
      value: "cover",
      slotName: "cover"
    },
    {
      label: "发布内容",
      value: "content",
      type: "textarea",
      comp: "el-input",
      slotName: "editor"
    },
    {
      label: "附件上传",
      slotName: "fileUpload"
    },
    {
      label: "发布时间",
      value: "publishTime",
      type: "datetime",
      comp: "el-date-picker",
      widthSize: 2,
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
    //   value: "portalName",
    //   type: "input",
    //   comp: "el-input",
    //   slotName: "mainBody",
    //   widthSize: 2
    // },
    {
      label: "是否置顶",
      type: "up",
      value: "top",
      widthSize: 1,
      slotName: "isUp"
    },
    {
      label: "置顶截止时间",
      value: "topEndTime",
      type: "date",
      comp: "el-date-picker",
      widthSize: 2
    }
  ],
  rules: {
    title: [{ required: true, message: "请输入标题", trigger: "blur" }],
    publishOrganizeIds: [{ required: true, message: "请选择发布对象", trigger: "change" }],
    bloc: [{ required: true, message: "请选择集团发文", trigger: "change" }],
    content: [{ required: true, message: "请输入发布内容", trigger: "change" }],
    publishTime: [{ required: true, message: "请选择发布时间", trigger: "change" }],
    top: [{ required: true, message: "请选择是否置顶", trigger: "change" }],
    publishOrganizeName: [{ required: true, message: "请选择发布单位", trigger: "change" }]
  },
  operatorList: []
});
formOpts.formData.portalName = userInfo.value.portalName;

const getmyScopePortalOrganizes = async () => {
  let res = await myScopePortalOrganizes({ accessCode: "609983" });
  if (res.code === 20000) {
    res.data.array.forEach((item: { check: boolean }) => {
      item.check = false;
    });
    publishOrganizeIOptions.value = res.data.array;
  }
};

onMounted(() => {
  getmyScopePortalOrganizes();
  if (tabsMenuValue.query.appType === "1") {
    formOpts.operatorList = approvalOperator;
    getpendingApprovalInfo();
  } else if (tabsMenuValue.query.newsNoticeId) {
    formOpts.operatorList = infoOperator;
    getNewsNoticeInfo();
  } else {
    formOpts.operatorList = infoOperator;
  }
});
</script>
<style>
.newForm .el-form-item__content {
  display: block;
}
</style>

<style scope lang="scss">
.home {
  width: 100%;
  border-radius: 6px;
  background-color: #fff;

  .breadcrumb {
    padding: 20px 0px 0px 20px;
    background: #fff;
    height: 48px;
  }
  .noPass {
    background: #f2f4f7;
    margin-left: 20px;
    margin-top: 20px;
    padding: 10px 14px;
    border-radius: 4px;
    .no-title {
      font-size: 14px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 500;
      color: #ff7b1b;
    }
  }

  .back-box {
    width: 26px;
    height: 26px;
    background: #ffffff;
    border-radius: 4px;
    border: 1px solid #e9e9e9;
    cursor: pointer;
  }
  .newForm {
    width: 80%;
    .uploadFile {
      display: flex;
      align-items: center;
      border-radius: 10px;
      border: 1px dashed var(--el-border-color);
      padding: 2px 4px;
    }
  }
  .tForm {
    background: #fff;
    padding: 10px;
    border-radius: 6px;
  }
}
.news-uploader {
  .el-upload {
    width: 120px;
    height: 120px;
    border: 1px dashed var(--el-border-color);
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    // overflow: hidden;
    -webkit-transition: var(--el-transition-duration-fast);
    transition: var(--el-transition-duration-fast);
  }
  img {
    width: 120px;
    height: 120px;
    border-radius: 6px;
  }
}
</style>
