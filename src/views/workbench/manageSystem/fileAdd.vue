<template>
  <div class="fileAdd flex-box flex-direction-c">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <el-scrollbar>
      <t-layout-page class="mt20" style="width: 80%">
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts">
            <template #code>
              <div v-if="managementSystemId">{{ formOpts.formData.code }}</div>
              <div><input type="text" v-model="formOpts.formData.code" /></div>
            </template>
            <template #slotTree>
              <el-radio-group v-model="formOpts.formData.portalType">
                <el-radio :value="102" @click="changeParentIdDialog">指定组织查看</el-radio>
                <el-radio :value="103" @click="changePersonChargeIdDialog">指定人员查看</el-radio>
              </el-radio-group>
              <el-input readonly v-model="formOpts.formData.publishStaffName" placeholder="请选择"></el-input>
            </template>
            <template #file>
              <div class="flex-box flex-between w680">
                <UploadFileMul
                  v-model:list="formOpts.formData.file"
                  :text="'上传文件'"
                  :limit="1"
                  :accept="'.pdf,.doc,.ppt,.pptx,.docx'"
                  :download="formOpts.formData.fileDownload"
                ></UploadFileMul>
                <el-radio-group class="ml30" v-model="formOpts.formData.fileDownload">
                  <el-radio :value="1" @click.prevent="acceptFileDownload(1)">支持下载</el-radio>
                </el-radio-group>
              </div>
            </template>
            <template #annex>
              <div class="flex-box flex-between w680">
                <UploadFileMul
                  v-model:list="formOpts.formData.managementSystemFile.attachments"
                  :text="'上传文件'"
                  :limit="Infinity"
                  :accept="'.pdf,.doc,.ppt,.pptx,.docx'"
                  :download="formOpts.formData.annexDownload"
                ></UploadFileMul>
                <el-radio-group class="ml30" v-model="formOpts.formData.annexDownload">
                  <el-radio :value="1" @click.prevent="acceptAnnexDownload(1)">支持下载</el-radio>
                </el-radio-group>
              </div>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </el-scrollbar>
    <parentIdAddDialog
      :code="982853"
      @organize="organize"
      :defaultChecked="formOpts.formData.organizeIds"
      ref="organizationRef"
      @refresh="refresh"
    ></parentIdAddDialog>
    <personAddDialog
      :code="982853"
      :treeTitle="'组织负责人'"
      @staffinfo="staffInfo"
      :personList="personList"
      ref="personAddRef"
      @refresh="refresh"
    ></personAddDialog>
  </div>
</template>

<script setup lang="ts">
import breadcrumb from "@/components/breadcrumb/index.vue";
import UploadFileMul from "@/components/uploadOne/UploadFileMul.vue";
import parentIdAddDialog from "./components/organizationDialog.vue";
import personAddDialog from "./components/personAddDialog.vue";
import { deepClone } from "@/utils";
import { managementSystemAdd, managementSystemInfo, managementSystemEdit } from "@/api/workbench/manageSystem";
import { useRouter, useRoute } from "vue-router";

const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const router = useRouter();
const breadcrumbTitle = ref("返回");
const breadcrumbList: any = ref([]);
if (route.query.managementSystemId) {
  breadcrumbList.value = reactive([
    { name: "管理制度", path: `/${routePath.value[1]}/manageSystem` },
    { name: "制度管理", path: `/${routePath.value[1]}/manageSystem/fileBackend` },
    { name: "编辑", path: "" }
  ]);
} else {
  breadcrumbList.value = reactive([
    { name: "管理制度", path: `/${routePath.value[1]}/manageSystem` },
    { name: "制度管理", path: `/${routePath.value[1]}/manageSystem/fileBackend` },
    { name: "新增", path: "" }
  ]);
}
const tabBack = () => {
  router.push(breadcrumbList.value[1].path);
};
const managementSystemCatalogId = ref();
managementSystemCatalogId.value = route.query.managementSystemCatalogId;
const managementSystemId = route.query.managementSystemId;
const menuPath = route.query.menuPath;
const refresh = () => {
  //刷新
};
// 按组织查看
const organize = (obj: any) => {
  formOpts.formData.publishStaffName = obj.map((v: any) => v.name);
  formOpts.formData.organizeIds = obj.map((v: any) => v.id);
};
const organizationRef = ref();
const personList: any = ref([]);
const changeParentIdDialog = () => {
  organizationRef.value?.openDialog();
  if (formOpts.formData.portalType !== 102) {
    formOpts.formData.publishStaffName = "";
    formOpts.formData.staffIds = [];
    personList.value = [];
  }
};
// 指定人员查看
const staffInfo = (val: any) => {
  formOpts.formData.publishStaffName = val.value.map((v: any) => v.name);
  formOpts.formData.staffIds = val.value.map((v: any) => v.staffId);
};
const personAddRef = ref();
const changePersonChargeIdDialog = () => {
  personAddRef.value?.openDialog();
  if (formOpts.formData.portalType !== 103) {
    formOpts.formData.publishStaffName = "";
    formOpts.formData.organizeIds = [];
  }
};
const acceptFileDownload = (e: any) => {
  e === formOpts.formData.fileDownload ? (formOpts.formData.fileDownload = 0) : (formOpts.formData.fileDownload = e);
};
const acceptAnnexDownload = (e: any) => {
  e === formOpts.formData.annexDownload ? (formOpts.formData.annexDownload = 0) : (formOpts.formData.annexDownload = e);
};
// 发布
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!formOpts.formData.file.length) {
      $ElMessage.error({ message: "请上传制度文件" });
    }
    if (!valid) return;
    let formData = deepClone(formOpts.formData);
    if (managementSystemId) {
      formData.managementSystemId = managementSystemId;
    } else {
      formData.managementSystemCatalogId = managementSystemCatalogId.value;
    }
    formData.managementSystemFile.name = formData.file[0].name;
    formData.managementSystemFile.url = formData.file[0].url;
    formData.managementSystemFile.suffix = formData.file[0].suffix;
    formData.managementSystemFile.fileSize = formData.file[0].size;
    formData.managementSystemFile.download = formData.fileDownload;
    formData.managementSystemFile.attachDownload = formData.annexDownload;

    if (managementSystemId) {
      let res = await managementSystemEdit(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "编辑成功" });
        back();
      }
    } else {
      let res = await managementSystemAdd(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "发布成功" });
        back();
      }
    }
  });
};
// 返回
const back = () => {
  router.push(`/${routePath.value[1]}/manageSystem/fileBackend`);
  // 清空校验
  // TFormDemo.value.clearValidate()
};
const getManagementSystemInfo = async () => {
  let res = await managementSystemInfo({ managementSystemId: managementSystemId });

  formOpts.formData.code = res.data.code;
  formOpts.formData.title = res.data.title;
  formOpts.formData.portalType = res.data.portalType;
  formOpts.formData.managementSystemFile.managementSystemFileId = res.data.managementSystemFile.managementSystemFileId;
  formOpts.formData.managementSystemFile.download = res.data.managementSystemFile.download;
  formOpts.formData.managementSystemFile.attachDownload = res.data.managementSystemFile.attachDownload;
  formOpts.formData.fileDownload = res.data.managementSystemFile.download;
  formOpts.formData.annexDownload = res.data.managementSystemFile.attachDownload;
  if (res.data?.portalType === 102) {
    formOpts.formData.publishStaffName = res.data?.organizeNames;
    formOpts.formData.organizeIds = res.data?.organizeIds;
  }
  if (res.data?.portalType === 103) {
    formOpts.formData.publishStaffName = res.data?.staffNames;
    formOpts.formData.staffIds = res.data?.staffIds;
    // personAddRef.value?.getStaffList(res.data.staffIds);
  }
  // formOpts.formData.file = res.data.managementSystemFile;
  formOpts.formData.file = [
    {
      name: res.data.managementSystemFile?.name,
      url: res.data.managementSystemFile?.url,
      size: res.data.managementSystemFile?.size,
      suffix: res.data.managementSystemFile?.suffix
    }
  ];

  // console.log(formOpts.formData.file);

  // [
  //   {
  //     name: res.data.managementSystemFile?.name,
  //     url: res.data.managementSystemFile?.url,
  //     size: res.data.managementSystemFile?.size,
  //     suffix: res.data.managementSystemFile?.suffix
  //   }
  // ];

  if (res.data.managementSystemFile.attachments) {
    formOpts.formData.managementSystemFile.attachments = res.data.managementSystemFile.attachments;
  }
};
// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    managementSystemCatalogId: "",
    menuPath: "", // 保存目录
    code: "", // 制度编号
    title: "", // 发布标题
    file: [], // 制度文件
    annex: [], // 相关附件
    managementSystemFile: {
      managementSystemFileId: "",
      url: "",
      download: "",
      attachments: [],
      attachDownload: "",
      suffix: "",
      fileSize: ""
    },
    portalType: "",
    fileDownload: 0, //
    annexDownload: 0 //
  },
  fieldList: [
    {
      label: "保存目录",
      value: "menuPath",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: () => {
        return {
          disabled: true
        };
      }
    },
    {
      label: "制度编号",
      value: "code",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: () => {
        if (managementSystemId) {
          return {
            disabled: true,
            maxlength: 50
          };
        } else {
          return {
            maxlength: 50
          };
        }
      }
    },
    {
      label: "发布标题",
      value: "title",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: { maxlength: 50 }
    },
    {
      label: "发布对象",
      value: "publishStaffName",
      slotName: "slotTree",
      widthSize: 1
    },
    {
      label: "制度文件",
      value: "file",
      slotName: "file",
      widthSize: 1
    },
    {
      label: "相关附件",
      value: "formOpts.formData.attachments",
      slotName: "annex",
      widthSize: 1
    }
  ],
  rules: {
    code: [{ required: true, message: "请输入制度编号", trigger: "blur" }],
    title: [{ required: true, message: "请输入发布标题", trigger: "blur" }],
    publishStaffName: [{ required: true, message: "请选择发布对象", trigger: "change" }],
    file: [{ required: true, message: "", trigger: "change" }]
  },
  operatorList: [
    { label: "提交", type: "primary", fun: submitForm, size: "large" },
    { label: "返回", type: "default", fun: back, size: "large" }
  ]
});
onMounted(() => {
  if (menuPath) {
    formOpts.formData.menuPath = menuPath;
  }
  if (managementSystemId) {
    getManagementSystemInfo();
  }
});
</script>
<style scoped lang="scss">
:deep(.el-scrollbar) {
  .t-form .el-form-item {
    align-items: flex-start;
  }
}
// :deep(.post_table) {
//     width: 100%;
//     height: 100%;
//     .el-form-item__label {
//       padding-left: 0;
//     }
//     .header_title {
//       margin-left: 0;
//       flex: none;
//       width: 80%;

//       .el-form {
//         width: 100%;
//       }
//     }
//   }
.fileAdd {
  width: 100%;
  height: 100%;
  background-color: #fff;
  overflow: hidden;
  padding: 0px 20px 20px 20px;
  border-radius: 6px;
  .breadcrumb {
    padding: 20px 0px 10px 0px;
  }
}
.w680 {
  width: 680px;
}
</style>
