<template>
  <div class="orderManage">
    <breadcrumb
      style="padding-left: 20px"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <el-form class="searchForm mt20" :inline="true" :model="post.form" label-width="80px">
      <el-form-item style="width: 160px">
        <el-input v-model="post.form.workOrderNumber" placeholder="请输入工单号" clearable />
      </el-form-item>
      <el-form-item style="width: 145px">
        <el-select v-model="post.form.questionType" placeholder="请选择问题类型" clearable>
          <el-option v-for="item in typeOptions" :key="item.value" :label="item.text" :value="item.value"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item style="width: 280px">
        <el-input v-model="post.form.description" placeholder="请输入问题描述" clearable />
      </el-form-item>

      <el-form-item style="width: 145px">
        <el-select v-model="post.form.organizeType" placeholder="请选择所在组织" clearable>
          <el-option label="提交人所在组织" :value="101" />
          <el-option label="处理人所在组织" :value="102" />
          <el-option label="完结人所在组织" :value="103" />
        </el-select>
      </el-form-item>
      <el-form-item class="ml0">
        <el-input v-model="post.form.organizeName" placeholder="请输入组织名称" clearable />
      </el-form-item>

      <el-form-item style="width: 145px">
        <el-select v-model="post.form.timeType" placeholder="请选择时间类型" clearable>
          <el-option label="提交时间" :value="101" />
          <el-option label="处理时间" :value="102" />
          <el-option label="完结时间" :value="103" />
        </el-select>
      </el-form-item>
      <el-form-item class="ml0" style="width: 280px">
        <!-- <el-date-picker v-model="post.form.time" type="date" placeholder="请选择开始时间" value-format="x" /> -->
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">查询</el-button>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
      <el-form-item v-if="stringOperator('052390')" class="addOrderButton">
        <el-button type="primary" @click="addOrderDialog">提工单</el-button>
      </el-form-item>
    </el-form>
    <div class="radioBox">
      <radio-button v-model:btnDefault="btnDefault" :radioGroupList="radioGroupList" @change-btn="changeBtn"></radio-button>
    </div>
    <t-layout-page class="flex-table" style="flex: 1">
      <t-layout-page-item>
        <t-table :table="post.table" @size-change="handlesSizeChange" @page-change="handlesCurrentChange" :columns="getColumns()">
          <template #questionType="{ scope }">
            {{ getTypeText(scope.row.questionType) }}
          </template>
          <template #submitTime="{ scope }">
            <div class="flex-box">
              {{ scope?.row?.submitTime ? parseTime(scope?.row.submitTime, "{y}-{m}-{d} {h}:{i}") : "" }}
            </div>
          </template>
          <template #dealTime="{ scope }">
            {{ parseTime(scope.row.dealTime, "{y}-{m}-{d} {h}:{i}") }}
          </template>
          <template #finishTime="{ scope }">
            {{ parseTime(scope.row.finishTime, "{y}-{m}-{d} {h}:{i}") }}
          </template>
          <template #files="{ scope }">
            <span v-if="scope.row?.uploadFile?.length > 0" @click="onPreview(scope.row)" class="uploadFile-text">查看</span>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <el-image-viewer
      v-if="showViewer"
      style="width: 100px; height: 100px"
      :zoom-rate="1.2"
      :max-scale="7"
      :min-scale="0.2"
      :on-close="closeViewer"
      :url-list="srcList.value"
      :initial-index="0"
      @close="closeViewer"
    />
    <addOrder ref="addOrderDialogRef" :type="addType" @update-data="getList"></addOrder>
    <orderInfo ref="orderInfoRef" :orderParams="orderParams" @update-list="getList"></orderInfo>
    <finishDialog ref="finishOrderDialogRef" :finishParams="finishParams" @update-data="getList"></finishDialog>
  </div>
</template>

<script setup lang="ts">
import radioButton from "@/components/radioButton/index.vue";
import addOrder from "./components/addOrder.vue";
import orderInfo from "./components/orderInfo.vue";
import finishDialog from "./components/finishDialog.vue";
import { stringOperator, limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { reactive } from "vue";
import { useRouter, useRoute } from "vue-router";
import { orderManageList, handelOrder } from "@/api/workOrderCenter/index";

const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import breadcrumb from "@/components/breadcrumb/index.vue";
import { parseTime } from "@/utils";

const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "工单中心", path: `/${routePath.value[1]}` },
  { name: "工单管理", path: "" }
]);

const workOrderStatus = ref(101);
const btnDefault = ref("待处理");
const radioGroupList = reactive([
  { label: "待处理", value: 101 },
  { label: "处理中", value: 102 },
  { label: "已完结", value: 103 }
]);
const changeBtn = (accept: any) => {
  post.table.currentPage = 1;
  switch (accept) {
    case "待处理":
      workOrderStatus.value = 101;
      break;
    case "处理中":
      workOrderStatus.value = 102;
      break;
    case "已完结":
      workOrderStatus.value = 103;
      break;
  }
  console.log(accept);
  console.log(workOrderStatus.value);
  getList();
};

// 问题类型可用值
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

const tabBack = (val: any) => {
  router.push(val.path);
};
const dateRange = ref();
const onSubmit = () => {
  post.table.currentPage = 1;
  switch (post.form.organizeType) {
    case 101:
      post.form.submitOrganizeName = post.form.organizeName ? post.form.organizeName : "";
      break;
    case 102:
      post.form.dealOrganizeName = post.form.organizeName ? post.form.organizeName : "";
      break;
    case 103:
      post.form.finishOrganizeName = post.form.organizeName ? post.form.organizeName : "";
      break;
  }
  if (dateRange.value) {
    switch (post.form.timeType) {
      case 101:
        post.form.submitFromTime = dateRange.value[0].getTime();
        post.form.submitToTime = dateRange.value[1].getTime();
        break;
      case 102:
        post.form.dealFromTime = dateRange.value[0].getTime();
        post.form.dealToTime = dateRange.value[1].getTime();
        break;
      case 103:
        post.form.finishFromTime = dateRange.value[0].getTime();
        post.form.finishToTime = dateRange.value[1].getTime();
        break;
    }
  }

  // if (post.form.startTime) {
  //   let start = parseTime(post.form.startTime, "{y}-{m}-{d}");
  //   post.form.endTime = new Date(`${start} 23:59:59`).getTime();
  // }
  getList();
};
const reset = () => {
  post.form = {};
  post.table.currentPage = 1;
  dateRange.value = null;
  getList();
};

const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getList();
};

const orderParams = ref();
const orderInfoRef = ref();
const toDetail = (item: any) => {
  orderParams.value = item;
  orderInfoRef.value?.openDialog();
};
// 工单处理
const handel = async (item: any) => {
  let postData = {
    workOrderId: item.workOrderId
  };
  let res = await handelOrder(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    getList();
  }
};
// 工单完结dialog
const finishOrderDialogRef = ref();
const finishParams = ref();
const finish = (item: any) => {
  finishParams.value = item;
  finishOrderDialogRef.value?.openDialog();
};
// const del = (row: any) => {
//   if (row.meetingRecordId) {
//     meetingRecordId.value = row.meetingRecordId;
//     delDialog.value?.openDialog();
//   }
// };
// const delDialog = ref();
// const meetingRecordId = ref();

const srcList: any = [];
const showViewer = ref(false);

const onPreview = (item: any) => {
  item.uploadFile.forEach((item2: any) => {
    if (
      item2.suffix.toString().includes(".png") ||
      item2.suffix.toString().includes(".jpeg") ||
      item2.suffix.toString().includes(".jpg")
    ) {
      srcList.value = item.uploadFile.map((item: any) => item.url);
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
// 动态表头
const getColumns = () => {
  let columns: any = [];

  if (workOrderStatus.value === 101) {
    columns = [
      { prop: "workOrderNumber", label: "工单号", minWidth: "140px" },
      { prop: "questionType", label: "问题类型", minWidth: "100px", slotName: "questionType" },
      { prop: "description", label: "问题描述", minWidth: "240px" },
      { prop: "uploadFile", label: "照片/视频", minWidth: "90px", slotName: "files" },
      { prop: "submitStaffName", label: "提交人", minWidth: "110px" },
      { prop: "submitOrganizeName", label: "提交人所在组织", minWidth: "165px" },
      { prop: "submitTime", label: "提交时间", minWidth: "180px", slotName: "submitTime" }
    ];
  } else if (workOrderStatus.value === 102) {
    columns = [
      { prop: "workOrderNumber", label: "工单号", minWidth: "140px" },
      { prop: "questionType", label: "问题类型", minWidth: "100px", slotName: "questionType" },
      { prop: "description", label: "问题描述", minWidth: "240px" },
      { prop: "uploadFile", label: "照片/视频", minWidth: "90px", slotName: "files" },
      { prop: "submitStaffName", label: "提交人", minWidth: "110px" },
      { prop: "submitOrganizeName", label: "提交人所在组织", minWidth: "165px" },
      { prop: "submitTime", label: "提交时间", minWidth: "180px", slotName: "submitTime" },
      { prop: "dealStaffName", label: "处理人", minWidth: "110px" },
      { prop: "dealOrganizeName", label: "处理人所在组织", minWidth: "165px" },
      { prop: "dealTime", label: "处理时间", minWidth: "180px", slotName: "dealTime" }
    ];
  } else if (workOrderStatus.value === 103) {
    columns = [
      { prop: "workOrderNumber", label: "工单号", minWidth: "140px" },
      { prop: "questionType", label: "问题类型", minWidth: "100px", slotName: "questionType" },
      { prop: "description", label: "问题描述", minWidth: "240px" },
      { prop: "uploadFile", label: "照片/视频", minWidth: "90px", slotName: "files" },
      { prop: "submitStaffName", label: "提交人", minWidth: "110px" },
      { prop: "submitOrganizeName", label: "提交人所在组织", minWidth: "165px" },
      { prop: "submitTime", label: "提交时间", minWidth: "180px", slotName: "submitTime" },
      { prop: "dealStaffName", label: "处理人", minWidth: "110px" },
      { prop: "dealOrganizeName", label: "处理人所在组织", minWidth: "165px" },
      { prop: "dealTime", label: "处理时间", minWidth: "180px", slotName: "dealTime" },
      { prop: "finishStaffName", label: "完结人", minWidth: "110px" },
      { prop: "finishOrganizeName", label: "完结人所在组织", minWidth: "165px" },
      { prop: "finishTime", label: "完结时间", minWidth: "180px", slotName: "finishTime" }
    ];
  }

  return columns;
};
const post: any = reactive({
  form: {},
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "workOrderNumber", label: "工单号", minWidth: "140px" },
      { prop: "questionType", label: "问题类型", slotName: "questionType" },
      { prop: "description", label: "问题描述", minWidth: "240px" },
      { prop: "uploadFile", label: "照片/视频", minWidth: "90px", slotName: "files" },
      { prop: "submitStaffName", label: "提交人", minWidth: "110px" },
      { prop: "submitOrganizeName", label: "提交人所在组织", minWidth: "165px" },
      { prop: "submitTime", label: "提交时间", minWidth: "180px", slotName: "submitTime" },
      { prop: "dealStaffName", label: "处理人", minWidth: "110px" },
      { prop: "dealOrganizeName", label: "处理人所在组织", minWidth: "165px" },
      { prop: "dealTime", label: "处理时间", minWidth: "180px", slotName: "dealTime" },
      { prop: "finishStaffName", label: "完结人", minWidth: "110px" },
      { prop: "finishOrganizeName", label: "完结人所在组织", minWidth: "165px" }
    ],
    // 操作
    operator: [],
    // 操作列样式
    operatorConfig: {
      fixed: "right", // 固定列表右边（left则固定在左边）
      width: 100,
      label: "操作"
    }
  }
});
let operator = [
  {
    code: true,
    text: "查看",
    fun: toDetail
  },
  {
    text: "处理",
    code: "547582",
    fun: handel,
    show: { key: "workOrderStatus", val: [101] }
  },
  {
    text: "完结",
    fun: finish,
    code: "996673",
    show: { key: "workOrderStatus", val: [102] }
  }
];
const addType = ref("orderManage");
const addOrderDialogRef = ref();
const addOrderDialog = () => {
  addOrderDialogRef.value?.openDialog();
};
const getList = async () => {
  let params = {
    ...post.form,
    workOrderStatus: workOrderStatus.value,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  let res = await orderManageList(params);
  if (res.code === 20000) {
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
    post.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  if (route.query.type == "102") {
    btnDefault.value = "处理中"; // 选中 "待完结"
    changeBtn(btnDefault.value);
  }
  nextTick(() => {
    getList();
  });
});
</script>
<style scoped lang="scss">
:deep(.el-scrollbar__view) {
  height: 100%;
}
.orderManage {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  .uploadFile-text {
    color: #004a9a;
    cursor: pointer;
  }
  .searchForm {
    position: relative;
    padding-left: 20px;
    .el-form-item {
      margin-left: 10px;
    }
    .addOrderButton {
      position: absolute;
      right: 20px;
    }
  }
  .radioBox {
    margin-top: -25px;
  }
  :deep(.t_layout_page) {
    flex: 1;
    padding: 0 20px;
  }
  :deep(.t-table .header_wrap) {
    display: none;
  }

  :deep(.el-form--inline .el-form-item) {
    margin-right: 0px;
  }
}
</style>
