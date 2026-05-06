<template>
  <div class="versionAdd">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack(breadcrumbList[1])"
    ></breadcrumb>
    <el-scrollbar>
      <t-layout-page class="mt20 pb60" style="width: 80%">
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts">
            <template #content>
              <t-editor ref="editor" :value="formOpts.formData.content" :disabled="disabled" @get-content="getContent" />
              <!-- <el-input type="textarea" v-model="formOpts.formData.content" :rows="8" placeholder=""></el-input> -->
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </el-scrollbar>
  </div>
</template>

<script setup lang="ts">
import breadcrumb from "@/components/breadcrumb/index.vue";
import { ref, reactive } from "vue";
import { deepClone } from "@/utils";
// import TEditor from "@/components/TEditor/index.vue";
import { useRouter, useRoute } from "vue-router";
import { versionUpdateAdd, versionUpdateEdit, versionUpdateInfo } from "@/api/update/index";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
// import moment from "moment";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const router = useRouter();
const breadcrumbTitle = ref("返回");
const breadcrumbList: any = ref([]);
breadcrumbList.value = reactive([
  { name: "门户首页", path: "/workbench" },
  { name: "版本更新", path: `/help/versionUpdate` },
  { name: "新增动态", path: "" }
]);
const getInfo = async () => {
  let params = {
    versionUpdateId: route.query.versionUpdateId
  };
  let res = await versionUpdateInfo(params);
  if (res.code === 20000) {
    console.log(res.data);
    formOpts.formData = res.data;
  }
  // versionUpdateInfo(trendsOfChairmanId.query).then((res: any) => {
  //   formOpts.formData = res.data;

  //   formOpts.formData.topExpirationTime = parseTime(formOpts.formData.topExpirationTime, "{y}-{m}-{d}");
  //   if (formOpts.formData.portalType === 101) {
  //     formOpts.formData.publishStaffName = "集团公开";
  //   } else if (formOpts.formData.portalType === 102) {
  //     formOpts.formData.publishStaffName = res.data.organizeNames.toString();
  //   } else {
  //     formOpts.formData.publishStaffName = res.data.staffNames.toString();
  //     let arr: any = [];
  //     res.data.staffIds.map((v: any, index: number) => {
  //       arr.push({
  //         name: res.data.staffNames[index],
  //         staffId: v
  //       });
  //     });
  //     personList.value = arr;
  //   }
  // });
};
const TFormDemo: any = ref<HTMLElement | null>(null);
// 取消
const cancel = () => {
  tabBack(breadcrumbList.value[1]);
};

// 发布
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let formData = deepClone(formOpts.formData);
    formData.releaseTime = new Date(formData.releaseTime).getTime();
    if (route.query.versionUpdateId) {
      // 编辑
      let res = await versionUpdateEdit(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "发布成功" });
        tabBack(breadcrumbList.value[1]);
      }
    } else {
      // 新增
      formData.publishStaffId = userInfo.value.userId;
      let res = await versionUpdateAdd(formData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "发布成功" });
        tabBack(breadcrumbList.value[1]);
      }
    }
  });
};
const tabBack = (val: any) => {
  router.push(val.path);
};
// const refresh = () => {
//   //刷新
// };

const formOpts: any = reactive({
  ref: null,
  formData: {
    title: null, // *标题
    content: "", // 内容
    // introduction: "",
    // releaseTime: Date.now() // 发布时间;
    releaseTime: new Date().getTime() // 发布时间
  },
  fieldList: [
    { label: "发布标题", value: "title", type: "input", comp: "el-input", bind: { maxlength: 200 }, widthSize: 1 },
    { label: "发布内容", value: "content", slotName: "content", widthSize: 1 },
    {
      label: "发布时间",
      value: "releaseTime",
      type: "date",
      comp: "el-date-picker",
      widthSize: 2
    }
  ],
  operatorList: [
    { label: "立即发布", type: "primary", fun: submitForm, size: "large" },
    { label: "取消", type: "default", fun: cancel, size: "large" }
  ],
  rules: {
    title: [{ required: true, message: "请输入发布标题", trigger: "blur" }],
    content: [{ required: true, message: "请输入内容", trigger: "blur" }],
    releaseTime: [{ required: true, message: "请选择发布时间", trigger: "change" }]
  }
});

const disabled = ref(false);

const getContent = (v: any) => {
  // formOpts.formData.introduction = v.text;
  formOpts.formData.content = v.value;
};
onMounted(() => {
  if (route.query.versionUpdateId) {
    breadcrumbList.value = reactive([
      { name: "门户首页", path: "/workbench" },
      { name: "版本更新", path: `/help/versionUpdate` },
      { name: "编辑动态", path: "" }
    ]);
    getInfo();
  }
});
</script>
<style scoped lang="scss">
:deep(.el-textarea) {
  ::-webkit-scrollbar {
    width: 0; /* 隐藏滚动条 */
    height: 0;
  }
}
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}

.versionAdd {
  width: 100%;
  height: 100%;
  border-radius: 6px;
  overflow: hidden;
  background-color: #fff;
}
</style>

<style scoped lang="scss">
.breadcrumb {
  padding: 20px 0px 10px 0px;
}
.versionAdd {
  overflow: hidden;
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 0px 0px 20px 20px;
  border-radius: 6px;
  .back {
    width: 18px;
    height: 18px;
    margin-right: 5px;
  }
  .header-t {
    margin-top: 30px;
    margin-left: 20px;
    margin-bottom: 30px;
  }
}
.t_layout_page_item {
  padding: 0 !important;
}
</style>
