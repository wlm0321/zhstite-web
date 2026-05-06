<template>
  <div class="home flex-box flex-direction-c">
    <!-- 返回 -->
    <breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack">
    </breadcrumb>
    <t-layout-page class="mt10 newForm">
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
            <t-editor
              ref="editor"
              :value="formOpts.formData.content"
              :disabled="disabled"
              @get-content="getContent"
              style="width: 600px"
            />
          </template>
          <template #btnNext>
            <div>
              <el-button @click="submitForm" type="primary" v-if="formOpts.formData.groupInformationStatus !== 102"
                >立即发布</el-button
              >
              <el-button type="default" v-if="formOpts.formData.groupInformationStatus !== 102">重置</el-button>
              <el-button @click="pass" type="primary" v-if="formOpts.formData.groupInformationStatus == 102">通过</el-button>
              <el-button @click="open" type="default" v-if="formOpts.formData.groupInformationStatus == 102">不通过</el-button>
            </div>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <el-dialog title="请输入原因" v-model="visible">
      <el-input v-model="input" placeholder="请输入内容" maxlength="50"></el-input>
      <el-button class="mt10" type="primary" @click="noPass">保存</el-button>
      <el-button class="mt10" @click="off">返回</el-button>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import TEditor from "@/components/TEditor/index.vue";
// import UploadFileMul from "@/components/uploadOne/UploadFileMul.vue";
// import { myPortalOrganizes } from "@/api/index";
import breadcrumb from "@/components/breadcrumb/index.vue";
import {
  addGroupInformation,
  infoGroupInformation,
  organizeList,
  groupInformationCheck,
  editGroupInformation
} from "@/api/workbench/groupInformation";
// import { Search } from "@element-plus/icons-vue";
import { ref, reactive } from "vue";
const visible = ref(false);
import { deepClone } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useRouter } from "vue-router";
import { storeToRefs } from "pinia";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const router = useRouter();
const widthSize: any = ref(1);
const route = useRoute();
const input = ref();
const routePath = ref();
routePath.value = route.path.split("/");
// 返回
const tabBack = () => {
  router.push({ path: `/${routePath.value[1]}/groupInformation/groupInformationEdit` });
};
const breadcrumbTitle = ref("返回");
const breadcrumbList: any = ref([]);
if (route.query.groupInformationId) {
  breadcrumbList.value = reactive([
    { name: "集团信息", path: `/${routePath.value[1]}/groupInformation` },
    { name: "信息管理", path: `/${routePath.value[1]}/groupInformation/groupInformationEdit` },
    { name: "编辑", path: "" }
  ]);
} else {
  breadcrumbList.value = reactive([
    { name: "集团信息", path: `/${routePath.value[1]}/groupInformation` },
    { name: "信息管理", path: `/${routePath.value[1]}/groupInformation/groupInformationEdit` },
    { name: "新增", path: "" }
  ]);
}
const disabled = ref(false);
// const formState = reactive({ contents: "" });
const getContent = (v: any) => {
  formOpts.formData.introduction = v.value?.length && !v.text.length ? formOpts.formData.introduction : v.text;
  formOpts.formData.content = v.value;
};
const groupInformationId = useRoute();
const subObjectOptions = ref();

// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
// 信息详情
const getInfoGroupInformation = () => {
  infoGroupInformation(groupInformationId.query).then((res: any) => {
    formOpts.formData = res.data;
  });
};
if (groupInformationId.query.groupInformationId) {
  getInfoGroupInformation();
}
const open = () => {
  visible.value = true;
};
const off = () => {
  visible.value = false;
};
// 通过
const pass = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    const groupId = groupInformationId.query.groupInformationId;
    if (groupId === null || groupId === undefined) {
      // 处理 groupId 为 null 的情况
      console.error("groupId 为 null");
      // 可选地返回或执行其他针对此情况的操作
      return;
    }

    // 将 groupId 转换为数字
    const groupIdNumber = +groupId;
    let params = {
      checkStatus: 102,
      groupInformationId: groupIdNumber
    };
    let res = await groupInformationCheck(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "审批成功" });
      tabBack();
    }
  });
};
//不通过
const noPass = async () => {
  visible.value = true;
  const groupId = groupInformationId.query.groupInformationId;
  if (groupId === null || groupId === undefined) {
    // 处理 groupId 为 null 的情况
    console.error("groupId 为 null");
    // 可选地返回或执行其他针对此情况的操作
    return;
  }
  // 将 groupId 转换为数字
  const groupIdNumber = +groupId;
  let params = {
    checkStatus: 103,
    groupInformationId: groupIdNumber,
    checkTime: new Date().getTime(),
    reason: input.value,
    checkId: userInfo.value.userId
  };
  let res = await groupInformationCheck(params);
  if (res.code === 20000) {
    $ElMessage.success({ message: "审批成功" });
    tabBack();
  }
};
//发布
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let formData = deepClone(formOpts.formData);
    formData.groupInformationStatus = 101;
    if (groupInformationId.query.groupInformationId) {
      // 编辑
      let res = await editGroupInformation(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "发布成功" });
        tabBack();
      }
    } else {
      // 新增
      let res = await addGroupInformation(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "发布成功" });
        tabBack();
      }
    }
  });
};
// 重置form表单
// const resetForm = () => {
//   formOpts.formData = {};
//   // 清空校验
//   TFormDemo.value.clearValidate();
// };

const formOpts: any = reactive({
  ref: null,
  formData: {
    title: null, // 标题
    type: null, // 发布类型
    organizeId: null, // 发布对象
    groupInformationStatus: null, // 发布状态
    checkStatus: null, // 审核状态
    content: null // 发布内容
  },
  fieldList: [
    {
      label: "发布标题",
      value: "title",
      type: "input",
      comp: "el-input",
      width: "600px",
      bind: { maxlength: 50 }
    },
    {
      label: "发布部门",
      width: "600px",
      value: "organizeId",
      slotName: "subObject"
    },
    {
      label: "信息类型",
      value: "type",
      type: "input",
      comp: "el-input",
      width: "600px",
      bind: { maxlength: 10 }
    },
    {
      label: "发布内容",
      value: "content",
      type: "textarea",
      comp: "el-input",
      slotName: "editor",
      widthSize: 1
    }
  ],
  rules: {
    title: [{ required: true, message: "请输入发布标题", trigger: "blur" }],
    content: [{ required: true, message: "请输入内容", trigger: "blur" }],
    type: [{ required: true, message: "请输入信息类型", trigger: "blur" }],
    organizeId: [{ required: true, message: "请选择发布部门", trigger: "change" }]
  },
  btnSlotName: "btnNext"
});
const getMyPortalOrganizes = async () => {
  let res = await organizeList();
  if (res.code === 20000) {
    res.data.array.forEach((item: { check: boolean }) => {
      item.check = false;
    });
    subObjectOptions.value = res.data.array;
  }
};
onMounted(() => {
  getMyPortalOrganizes();
});
</script>

<style scope lang="scss">
.home {
  height: 100%;
  width: 100%;
  background-color: #fff;
  display: flex;
  border-radius: 6px;
  flex-direction: column;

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
    width: 80%;

    .uploadFile {
      display: flex;
      align-items: center;
      border-radius: 10px;
      border: 1px dashed var(--el-border-color);
      padding: 2px 4px;
    }
  }
}

:deep(.el-container) {
  .tox-tinymce {
    width: 600px;
  }
}
</style>
