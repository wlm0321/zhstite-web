<template>
  <div class="workOrderCenter flex-box flex-direction-c">
    <div class="top-box flex-box">
      <div class="top-con" v-for="(item, index) in topList" :key="index" @click="toJump(item)">
        <div v-if="item.show" class="flex-box flex-ver-v mr30">
          <img :src="item.img" class="top-img" />
          <div class="top-font color-333 font14">{{ item.name }}</div>
        </div>
      </div>
    </div>
    <div class="con-box flex-box flex-between flex1">
      <div class="newOrder">
        <div class="flex-box flex-between">
          <div class="con-header">最新工单</div>
          <div v-if="stringOperator('904652')" class="button-more" @click="moreOrder(101)">
            更多<el-icon>
              <ArrowRight />
            </el-icon>
          </div>
        </div>
        <div class="post_table header-t">
          <t-adaptive-page
            class="table"
            row-key="id"
            :table="newOrderPostState.table"
            :columns="newOrderPostState.table.columns"
            :isShowPagination="false"
            height="100%"
          >
            <template #questionType="{ scope }">
              {{ getStatusText(scope.row.questionType) }}
            </template>
            <template #submitTime="{ scope }">
              {{ scope?.row?.submitTime ? parseTime(scope?.row.submitTime, "{y}-{m}-{d} {h}:{i}") : "" }}
            </template>
            <template #files="{ scope }">
              <span v-if="scope.row?.uploadFile?.length > 0" @click="onPreview(scope.row)" class="uploadFile-text">查看</span>
            </template>
          </t-adaptive-page>
        </div>
      </div>
      <div class="backlog">
        <div class="flex-box flex-between">
          <div class="con-header">待完结工单</div>
          <div v-if="stringOperator('904652')" class="button-more" @click="moreOrder(102)">
            更多<el-icon>
              <ArrowRight />
            </el-icon>
          </div>
        </div>
        <div class="post_table header-t">
          <t-adaptive-page
            class="table"
            row-key="id"
            :table="dealOrderPostState.table"
            :columns="dealOrderPostState.table.columns"
            :isShowPagination="false"
            height="100%"
          >
            <template #questionType="{ scope }">
              {{ getStatusText(scope.row.questionType) }}
            </template>
            <template #submitTime="{ scope }">
              {{ scope?.row?.submitTime ? parseTime(scope?.row.submitTime, "{y}-{m}-{d} {h}:{i}") : "" }}
            </template>
            <template #dealTime="{ scope }">
              {{ scope?.row?.dealTime ? parseTime(scope?.row.dealTime, "{y}-{m}-{d} {h}:{i}") : "" }}
            </template>
            <template #files="{ scope }">
              <span v-if="scope.row?.uploadFile?.length > 0" @click="onPreview(scope.row)" class="uploadFile-text">查看</span>
            </template>
          </t-adaptive-page>
        </div>
      </div>
    </div>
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
import addOrder from "./components/addOrder.vue";
import orderInfo from "./components/orderInfo.vue";
import finishDialog from "./components/finishDialog.vue";
import { ref, reactive } from "vue";
import { useRoute, useRouter } from "vue-router";
import { limitsOperator, stringOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { useUserStore } from "@/store/modules/user";
import { parseTime } from "@/utils/index";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
import { handelOrder, newOrderList, dealOrderList } from "@/api/workOrderCenter/index";
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
// tab点击弹框、跳转
const addType = ref("workbench");
const toJump = (item: any) => {
  if (item.name === "提工单") {
    addOrderDialogRef.value?.openDialog();
  } else {
    let full = route.path.split("/");
    if (item.url) {
      router.push(`/${full[1]}${item.url}`);
    }
  }
};
let topList = reactive([
  {
    name: "提工单",
    img: new URL("@/assets/workOrderCenter/addWorkOrder.png", import.meta.url).href,
    show: userInfo.value.accessCodes?.includes("212940")
  },
  {
    name: "我的工单",
    img: new URL("@/assets/workOrderCenter/myWorkOrder.png", import.meta.url).href,
    url: "/myOrder",
    show: userInfo.value.accessCodes?.includes("098331")
  },
  {
    name: "工单处理中心",
    img: new URL("@/assets/workOrderCenter/workOrderCenter.png", import.meta.url).href,
    url: "/orderManage",
    show: userInfo.value.accessCodes?.includes("904652")
  }
]);
const moreOrder = (type: any) => {
  if (type === 102) {
    router.push({
      path: "/workOrderCenter/orderManage",
      query: { type: type }
    });
  } else {
    router.push({
      path: "/workOrderCenter/orderManage"
    });
  }
};

// 提工单dialog
const addOrderDialogRef = ref();
const getStatusText = (questionType: any) => {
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

  const match = typeOptions.find(option => option.value === questionType);
  return match ? match.text : "";
};

const orderParams = ref();
const orderInfoRef = ref();
const viewDetail = (item: any) => {
  // 测详情
  // router.push({
  //   path: "/workOrderCenter/orderDetail",
  //   query: { id: item.workOrderId }
  // });
  // return;
  orderParams.value = item;
  orderInfoRef.value?.openDialog();
};
// 工单处理.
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

// 最新工单
const newOrderPostState = reactive({
  queryData: {},
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "workOrderNumber", label: "工单号", minWidth: "140px" },
      { prop: "questionType", label: "问题类型", minWidth: "100px", slotName: "questionType" },
      { prop: "description", label: "问题描述", minWidth: "240px" },
      { prop: "uploadFile", label: "照片/视频", minWidth: "90px", slotName: "files" },
      { prop: "submitStaffName", label: "提交人" },
      { prop: "submitOrganizeName", label: "提交人所在组织", minWidth: "130px" },
      { prop: "submitTime", label: "提交时间", minWidth: "160px", slotName: "submitTime" }
    ],
    operator: [],
    // 操作列样式
    operatorConfig: {
      fixed: "right", // 固定列表右边（left则固定在左边）
      width: 100,
      label: "操作"
    }
  }
});
// 待完结工单
const dealOrderPostState = reactive({
  queryData: {},
  table: {
    // firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "workOrderNumber", label: "工单号", minWidth: "140px" },
      { prop: "questionType", label: "问题类型", minWidth: "100px", slotName: "questionType" },
      { prop: "description", label: "问题描述", minWidth: "240px" },
      { prop: "uploadFile", label: "照片/视频", minWidth: "90px", slotName: "files" },
      { prop: "submitStaffName", label: "提交人" },
      { prop: "submitOrganizeName", label: "提交人所在组织", minWidth: "130px" },
      { prop: "submitTime", label: "提交时间", minWidth: "160px", slotName: "submitTime" },
      { prop: "dealStaffName", label: "处理人" },
      { prop: "dealOrganizeName", label: "处理人所在组织", minWidth: "130px" },
      { prop: "dealTime", label: "处理时间", minWidth: "160px", slotName: "dealTime" }
    ],
    operator: [],
    // 操作列样式
    operatorConfig: {
      fixed: "right", // 固定列表右边（left则固定在左边）
      width: 100,
      label: "操作"
    }
  }
});
let newOrderOperator = [
  {
    code: true,
    text: "查看",
    fun: viewDetail
  },
  {
    text: "处理",
    fun: handel,
    code: "682746"
  }
];
let dealOrderOperator = [
  {
    code: true,
    text: "查看",
    fun: viewDetail
  },
  {
    text: "完结",
    fun: finish,
    code: "350481"
  }
];
const getList = async () => {
  console.log("更新表单");
  let params = {
    size: 20
  };
  let res = await newOrderList(params);
  if (res.code === 20000) {
    newOrderPostState.table.data = res.data.array;
    newOrderPostState.table.operator = limitsOperator(cloneDeep(newOrderOperator));
  }
  let res1 = await dealOrderList(params);
  if (res1.code === 20000) {
    dealOrderPostState.table.data = res1.data.array;
    dealOrderPostState.table.operator = limitsOperator(cloneDeep(dealOrderOperator));
  }
};
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
:deep(.t_adaptive_page) .right_content .table_main {
  padding: 0 !important;
  padding-top: 5px !important;
}
:deep(.header_wrap) {
  display: none !important;
}
.workOrderCenter {
  width: 100%;
  height: 100%;
  // overflow: hidden;
  .top-box {
    width: 100%;
    height: 80px;
    background: #fff;
    border-radius: 6px;
    padding: 10px 10px;
    .top-con {
      height: 60px;
      padding: 10px;
      border-radius: 8px;
      background: #fff;
      cursor: pointer;
      .top-img {
        margin-right: 10px;
        width: 40px;
        height: 40px;
      }
      .top-font {
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
      }
    }
    .top-con:hover {
      background: #f2f4f7;
      cursor: pointer;
    }
  }
  .con-box {
    height: calc(100% - 90px);
    align-content: flex-start;
    .con-header {
      height: 16px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 600;
      font-size: 16px;
      color: #333333;
      line-height: 16px;
      text-align: left;
      font-style: normal;
    }

    .button-more {
      display: flex;
      align-items: center;
      justify-content: center;
      width: 56px;
      height: 24px;
      background: #f9f9f9;
      border-radius: 12px;
      color: var(--el-color-info);
      font-size: 12px;
      cursor: pointer;
      text-align: right;
      padding-left: 5px;
    }
    .button-more:hover {
      background: #f1f1f1;
    }
    .newOrder {
      border-radius: 6px;
      margin-top: 10px;
      padding: 14px 16px 0;
      width: calc(50% - 5px);
      background: #fff;
      height: calc(100% - 10px);
      .post_table {
        height: calc(100% - 38px);
        .uploadFile-text {
          color: #004a9a;
          cursor: pointer;
        }
      }
    }
    .backlog {
      border-radius: 6px;
      margin-top: 10px;
      padding: 14px 16px 0;
      width: calc(50% - 5px);
      background: #fff;
      height: calc(100% - 10px);
      .post_table {
        height: calc(100% - 38px);
        .uploadFile-text {
          color: #004a9a;
          cursor: pointer;
        }
      }
    }
    .messageCenter {
      border-radius: 6px;
      margin-top: 10px;
      padding: 14px 16px 0;
      width: calc(50% - 5px);
      background: #fff;
      height: 259px;
    }
  }
}
</style>
