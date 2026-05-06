<template>
  <div class="orderDetail flex-box flex-direction-c">
    <breadcrumb class="mb10" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <t-layout-page class="flex1">
      <t-layout-page-item>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'" :widthSize="2">
          <template #workOrderNumber>
            <div>
              {{ formOpts.formData.workOrderNumber }}
            </div>
          </template>
          <template #questionType>
            <div>
              {{ getTypeText(formOpts.formData.questionType) }}
            </div>
          </template>
          <template #description>
            <div>
              {{ formOpts.formData.description }}
            </div>
          </template>
          <template #files>
            <div class="imgBox flex-box flex-wrap">
              <div v-for="(item, index) in formOpts.formData.uploadFile" :key="index + item">
                <img
                  v-if="item.suffix == '.jpg' || item.suffix == '.png' || item.suffix == '.jpeg'"
                  class="fileImg"
                  :src="item.url"
                  @click="onPreview(formOpts.formData.uploadFile, index)"
                />
                <div v-else class="fileVideo flex-box flex-ver">
                  <img @click="onPreview(formOpts.formData.uploadFile, index)" src="@/assets/workOrderCenter/playVideo.jpeg" />
                </div>
              </div>
            </div>
          </template>
          <template #submitStaffName>
            <div>
              {{ formOpts.formData.submitStaffName }}
            </div>
          </template>
          <template #submitOrganizeName>
            <div>
              {{ formOpts.formData.submitOrganizeName }}
            </div>
          </template>
          <template #submitTime>
            <div>
              {{ parseTime(formOpts.formData.submitTime, "{y}-{m}-{d} {h}:{i}") }}
            </div>
          </template>
          <template #dealStaffName>
            <div>
              {{ formOpts.formData.dealStaffName }}
            </div>
          </template>
          <template #dealOrganizeName>
            <div>
              {{ formOpts.formData.dealOrganizeName }}
            </div>
          </template>
          <template #dealTime>
            <div>
              {{ parseTime(formOpts.formData.dealTime, "{y}-{m}-{d} {h}:{i}") }}
            </div>
          </template>
          <template #finishStaffName>
            <div>
              {{ formOpts.formData.finishStaffName }}
            </div>
          </template>
          <template #finishOrganizeName>
            <div>
              {{ formOpts.formData.finishOrganizeName }}
            </div>
          </template>
          <template #finishTime>
            <div>
              {{ parseTime(formOpts.formData.finishTime, "{y}-{m}-{d} {h}:{i}") }}
            </div>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
    <div class="flex-box flex-ver-h mb10 ml20">
      <el-button v-if="formOpts.formData.workOrderStatus === 101" type="primary" size="large" @click="handel">处理</el-button>
      <el-button v-if="formOpts.formData.workOrderStatus === 102" type="primary" size="large" @click="finish">完结</el-button>
    </div>
    <el-image-viewer
      v-if="showViewer"
      style="width: 100px; height: 100px"
      :zoom-rate="1.2"
      :max-scale="7"
      :min-scale="0.2"
      :on-close="closeViewer"
      :url-list="srcList.value"
      :initial-index="imgIndex"
      @close="closeViewer"
    />
    <finishDialog ref="finishOrderDialogRef" :finishParams="finishParams" @update-data="tabBack"></finishDialog>
  </div>
</template>

<script setup lang="ts">
import finishDialog from "./components/finishDialog.vue";
import { ref, reactive } from "vue";
import { parseTime } from "@/utils";
import { orderInfo, handelOrder } from "@/api/workOrderCenter/index";

const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "工作台", path: "/workOrderCenter" },
  { name: "工单详情", path: "" }
]);
const tabBack = () => {
  router.push({
    path: "/workOrderCenter"
  });
};

const workOrderId = ref();
workOrderId.value = route.query.id;

const getTypeText = (item: any) => {
  const typeOptions = [
    { text: "流程审批", value: 101 },
    { text: "董事长动态", value: 102 },
    { text: "新闻动态", value: 103 },
    { text: "管理制度", value: 104 },
    { text: "文件通知", value: 105 },
    { text: "通讯录", value: 106 },
    { text: "站内信", value: 107 },
    { text: "日程", value: 108 },
    { text: "员工考勤", value: 109 },
    { text: "文档管理", value: 110 },
    { text: "出差动态", value: 111 },
    { text: "会议管理", value: 112 },
    { text: "用车管理", value: 113 },
    { text: "物资管理", value: 114 },
    { text: "集团信息", value: 115 },
    { text: "其他", value: 116 }
  ];

  const match = typeOptions.find(option => option.value === item);
  return match ? match.text : "";
};
// 获取ref
const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {},
  fieldList: [
    {
      label: "工单单号",
      widthSize: 1,
      slotName: "workOrderNumber"
    },
    {
      label: "问题类型",
      widthSize: 1,
      slotName: "questionType"
    },
    {
      label: "问题描述",
      widthSize: 1,
      slotName: "description"
    },
    {
      label: "照片/视频",
      widthSize: 1,
      slotName: "files"
    },
    {
      label: "提交人",
      widthSize: 1,
      slotName: "submitStaffName"
    },
    {
      label: "提交人所在组织",
      widthSize: 1,
      slotName: "submitOrganizeName"
    },
    {
      label: "提交时间",
      widthSize: 1,
      slotName: "submitTime"
    },
    {
      label: "处理人",
      widthSize: 1,
      slotName: "dealStaffName"
    },
    {
      label: "处理人所在组织",
      widthSize: 1,
      slotName: "dealOrganizeName"
    },
    {
      label: "处理时间",
      widthSize: 1,
      slotName: "dealTime"
    },
    {
      label: "完结人",
      widthSize: 1,
      slotName: "finishStaffName"
    },
    {
      label: "完结人所在组织",
      widthSize: 1,
      slotName: "finishOrganizeName"
    },
    {
      label: "完结时间",
      widthSize: 1,
      slotName: "finishTime"
    }
  ]
});
const getInfo = async () => {
  let params = {
    workOrderId: workOrderId.value
  };
  let res = await orderInfo(params);
  if (res.code === 20000) {
    formOpts.formData = res.data;
    switch (formOpts.formData.workOrderStatus) {
      case 101:
        formOpts.fieldList = [
          {
            label: "工单单号",
            widthSize: 1,
            slotName: "workOrderNumber"
          },
          {
            label: "问题类型",
            widthSize: 1,
            slotName: "questionType"
          },
          {
            label: "问题描述",
            widthSize: 1,
            slotName: "description"
          },
          {
            label: "照片/视频",
            widthSize: 1,
            slotName: "files"
          },
          {
            label: "提交人",
            widthSize: 1,
            slotName: "submitStaffName"
          },
          {
            label: "提交人所在组织",
            widthSize: 1,
            slotName: "submitOrganizeName"
          },
          {
            label: "提交时间",
            widthSize: 1,
            slotName: "submitTime"
          }
        ];
        break;
      case 102:
        formOpts.fieldList = [
          {
            label: "工单单号",
            widthSize: 1,
            slotName: "workOrderNumber"
          },
          {
            label: "问题类型",
            widthSize: 1,
            slotName: "questionType"
          },
          {
            label: "问题描述",
            widthSize: 1,
            slotName: "description"
          },
          {
            label: "照片/视频",
            widthSize: 1,
            slotName: "files"
          },
          {
            label: "提交人",
            widthSize: 1,
            slotName: "submitStaffName"
          },
          {
            label: "提交人所在组织",
            widthSize: 1,
            slotName: "submitOrganizeName"
          },
          {
            label: "提交时间",
            widthSize: 1,
            slotName: "submitTime"
          },
          {
            label: "处理人",
            widthSize: 1,
            slotName: "dealStaffName"
          },
          {
            label: "处理人所在组织",
            widthSize: 1,
            slotName: "dealOrganizeName"
          },
          {
            label: "处理时间",
            widthSize: 1,
            slotName: "dealTime"
          }
        ];
        break;
      case 103:
        formOpts.fieldList = [
          {
            label: "工单单号",
            widthSize: 1,
            slotName: "workOrderNumber"
          },
          {
            label: "问题类型",
            widthSize: 1,
            slotName: "questionType"
          },
          {
            label: "问题描述",
            widthSize: 1,
            slotName: "description"
          },
          {
            label: "照片/视频",
            widthSize: 1,
            slotName: "files"
          },
          {
            label: "提交人",
            widthSize: 1,
            slotName: "submitStaffName"
          },
          {
            label: "提交人所在组织",
            widthSize: 1,
            slotName: "submitOrganizeName"
          },
          {
            label: "提交时间",
            widthSize: 1,
            slotName: "submitTime"
          },
          {
            label: "处理人",
            widthSize: 1,
            slotName: "dealStaffName"
          },
          {
            label: "处理人所在组织",
            widthSize: 1,
            slotName: "dealOrganizeName"
          },
          {
            label: "处理时间",
            widthSize: 1,
            slotName: "dealTime"
          },
          {
            label: "完结人",
            widthSize: 1,
            slotName: "finishStaffName"
          },
          {
            label: "完结人所在组织",
            widthSize: 1,
            slotName: "finishOrganizeName"
          },
          {
            label: "完结时间",
            widthSize: 1,
            slotName: "finishTime"
          }
        ];
        break;
    }
  }
  return;
};
// 工单完结dialog
const finishOrderDialogRef = ref();
const finishParams = ref();

const finish = () => {
  finishParams.value = formOpts.formData;
  finishOrderDialogRef.value?.openDialog();
};
const handel = async () => {
  let postData = {
    workOrderId: formOpts.formData.workOrderId
  };
  let res = await handelOrder(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    tabBack();
  }
};

const imgIndex = ref();
const srcList: any = [];
const showViewer = ref(false);

const onPreview = (item: any, index: any) => {
  imgIndex.value = index;
  item.forEach((item2: any) => {
    if (
      item2.suffix.toString().includes(".png") ||
      item2.suffix.toString().includes(".jpeg") ||
      item2.suffix.toString().includes(".jpg")
    ) {
      srcList.value = item.map((item: any) => item.url);
      showViewer.value = true;
    } else if (item2.suffix.toString().includes(".MOV") || item2.suffix.toString().includes(".mov")) {
      const newWindow = window.open("", "_blank");
      if (newWindow) {
        newWindow.document.write(`
<html>
<head>
<title>${item2.name}</title>
<style>
body {
padding: 0;
margin: 0;
}
.videoView {
height: 100%;
width: 100%;
}  
</style>
</head>
<body>
<div class="videoView">
<video src="${item2.url}" controls height="100%" width="100%">
</video>
</div>
</body>
</html>
`);
        newWindow.document.close();
      }
    } else {
      const link = document.createElement("a");
      link.href = item2.url;
      link.download = item2.name;
      link.target = "_blank";
      link.click();
    }
  });
};
// 关闭查看器
const closeViewer = () => {
  showViewer.value = false;
};

onMounted(() => {
  getInfo();
});
</script>
<style scoped lang="scss">
.orderDetail {
  padding: 0 20px;
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  .imgBox {
    width: 270px;
  }
  .fileImg {
    margin-right: 10px;
    height: 80px;
    width: 80px;
    cursor: pointer;
  }
  .fileImg:nth-child(3n + 3) {
    margin-right: 0;
  }
  .fileVideo {
    background: rgb(245, 245, 245);
    height: 80px;
    width: 80px;
    cursor: pointer;
    img {
      height: 20px;
      width: 20px;
    }
  }
}
</style>
