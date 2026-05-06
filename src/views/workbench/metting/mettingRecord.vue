<template>
  <div class="mettingRecord">
    <breadcrumb class="ml20" :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <el-form :inline="true" :model="post.form" class="mt20 ml20" label-width="80px">
      <el-form-item>
        <el-input v-model="post.form.title" placeholder="请输入会议主题" clearable />
      </el-form-item>
      <el-form-item>
        <el-input class="ml10" v-model="post.form.operatorName" placeholder="请输入创建人" clearable />
      </el-form-item>
      <el-form-item style="width: 180px">
        <el-select class="ml10" v-model="post.form.status" placeholder="请选择会议状态">
          <el-option label="未开始" :value="101" />
          <el-option label="即将开始" :value="102" />
          <el-option label="会议中" :value="103" />
          <el-option label="已结束" :value="104" />
          <el-option label="已撤销" :value="105" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-date-picker class="ml10" v-model="post.form.startTime" type="date" placeholder="请选择开始时间" value-format="x" />
      </el-form-item>
      <el-form-item style="width: 180px">
        <el-select class="ml10" v-model="post.form.createType" placeholder="请选择创建类型">
          <el-option label="自建" :value="101" />
          <el-option label="同步" :value="102" />
          <el-option label="参会" :value="103" />
        </el-select>
      </el-form-item>
      <el-form-item class="ml10">
        <el-button type="primary" @click="onSubmit">查询</el-button>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
    </el-form>
    <div class="mb14">
      <radioGroupBtn class="pd-top0" v-model:btnDefault="btnDefault" :radioGroupList="radioGroupList" @change-btn="changeBtn">
      </radioGroupBtn>
    </div>
    <t-layout-page class="flex-table" style="flex: 1">
      <t-layout-page-item>
        <t-table
          :table="post.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="post.table.columns"
        >
          <template #headtitle="{ scope }">
            <div class="flex-box">
              <div class="headtitle">{{ scope.row.title }}</div>
              <div v-if="scope.row.createType === 101" class="flex-box flex-ver createType101">
                <span>自建</span>
              </div>
              <div v-if="scope.row.createType === 102" class="flex-box flex-ver createType102">
                <span>同步</span>
              </div>
              <div v-if="scope.row.createType === 103" class="flex-box flex-ver createType103">
                <span>参会</span>
              </div>
            </div>
          </template>
          <template #operator="{ scope }">
            <el-button text type="danger" @click="del(scope.row)">删除</el-button>
          </template>
          <template #startTime="{ scope }">
            <div>{{ parseTime(scope.row.startTime, "{y}-{m}-{d} {h}:{i}") }}</div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <mettingInfo ref="mettingInfoRef" :id="detailId"></mettingInfo>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除该会议？</div>
    </dialogCom>
    <!-- 签到 -->
    <signDialog v-model:meetingRecordParentId="meetingRecordParentId" ref="signDialogRef"></signDialog>
    <!-- 签到码查看 -->
    <signCode ref="signCodeDialogRef" v-model:codeUrl="codeUrl"></signCode>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { reactive } from "vue";
import { useRouter, useRoute } from "vue-router";
import mettingInfo from "@/views/workbench/scheduleManage/mettingInfo.vue";
import radioGroupBtn from "@/components/radioButton/index.vue";
import { useI18n } from "vue-i18n";
import signDialog from "./components/signIn.vue";
import signCode from "./components/signCode.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { meetingRecordList, meetingRecordCancel, meetingRecordDelete } from "@/api/workbench/metting";
const router = useRouter();
const route = useRoute();
const routePath = ref();
const { t } = useI18n();
routePath.value = route.path.split("/");
import breadcrumb from "@/components/breadcrumb/index.vue";
import { parseTime } from "@/utils";
import { ElMessageBox } from "element-plus";
// deepClone
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "会议管理", path: `/${routePath.value[1]}/metting` },
  { name: "我的会议", path: "" }
]);
const tabBack = (val: any) => {
  router.push(val.path);
};
const onSubmit = () => {
  post.table.currentPage = 1;
  if (post.form.startTime) {
    let start = parseTime(post.form.startTime, "{y}-{m}-{d}");
    post.form.endTime = new Date(`${start} 23:59:59`).getTime();
  }
  getmeetingRecordList();
};
const reset = () => {
  post.form = {};
  post.table.currentPage = 1;
  getmeetingRecordList();
};
const btnDefault = ref("全部");
const radioGroupList = reactive([
  { label: "全部", value: 1 },
  { label: "线下会议", value: 2 },
  { label: "视频会议", value: 3 },
  { label: "线下+视频", value: 4 }
]);
let newsStatus = ref();
const changeBtn = (accept: any) => {
  post.table.currentPage = 1;
  switch (accept) {
    case t("全部"):
      newsStatus.value = null;
      break;
    case t("线下会议"):
      newsStatus.value = 101;
      break;
    case t("视频会议"):
      newsStatus.value = 102;
      break;
    case t("线下+视频"):
      newsStatus.value = 103;
      break;
  }
  getmeetingRecordList();
};

const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  getmeetingRecordList();
};
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;
  getmeetingRecordList();
};
const mettingInfoRef = ref();
const detailId = ref();
const toDetail = (row: any) => {
  detailId.value = row.meetingRecordId;
  nextTick(() => {
    mettingInfoRef.value?.openDialog();
  });
  // router.push({
  //   path: `/${routePath.value[1]}/metting/mettingRecordInfo`,
  //   query: {
  //     id: row.meetingRecordId
  //   }
  // });
};
const revoke = (row: any) => {
  ElMessageBox.confirm("是否取消选中的会议?", "提示", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning"
  }).then(() => {
    meetingRecordCancel({ meetingRecordId: row.meetingRecordId }).then(() => {
      $ElMessage.success({
        message: "操作成功"
      });
      getmeetingRecordList();
    });
  });
};
const del = (row: any) => {
  if (row.meetingRecordId) {
    meetingRecordId.value = row.meetingRecordId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const meetingRecordId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    meetingRecordId: meetingRecordId.value
  };
  let res = await meetingRecordDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    meetingRecordId.value = null;
    delDialog.value.dialogVisible = false;
    getmeetingRecordList();
  }
};
//签到查看
const meetingRecordParentId = ref(null);
const signDialogRef = ref();
const openSignFun = (row: any) => {
  console.log(row, "openSignFun");
  meetingRecordParentId.value = row.meetingRecordParentId;
  nextTick(() => {
    signDialogRef.value?.openDialog();
  });
};
//签到码查看
const signCodeDialogRef = ref();
const codeUrl = ref("");
const checkSignCode = (row: any) => {
  codeUrl.value = row.signUrl;
  nextTick(() => {
    signCodeDialogRef.value?.openDialog();
  });
};
const post: any = reactive({
  form: {
    title: "",
    startTime: "",
    operatorName: ""
  },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    firstColumn: { type: "index", fixed: true },
    // 表头数据
    columns: [
      { prop: "title", label: "会议主题", slotName: "headtitle" },
      { prop: "operatorName", label: "创建人" },
      { prop: "organizeName", label: "发起部门" },
      { prop: "MeetingWayTypeIntro", label: "会议方式" },
      {
        prop: "MeetingStatusIntro",
        label: "会议状态",
        render: (text: any) => {
          let style: any;
          if (text == "已结束") {
            style = { color: "#999999" };
          } else if (text == "即将开始") {
            style = { color: "#2E65DF" };
          } else if (text == "未开始") {
            style = { color: "#EEA038" };
          } else if (text == "会议中") {
            style = { color: "#56B889" };
          } else {
          }
          return h("span", { style: style }, { default: () => text });
        }
      },
      {
        prop: "signNum",
        label: "签到",
        width: 80,
        render: (row: any, val: any) => {
          return h(
            "span",
            { class: "signNum", onClick: () => openSignFun(val) },
            { default: () => val.signNum + "/" + val.signTotal }
          );
        }
      },
      { prop: "startTime", label: "开始时间", slotName: "startTime" }
    ],
    // 操作
    operator: [
      {
        text: "查看",
        fun: toDetail
      },
      {
        text: "签到码",
        noshow: [{ key: "openSign", val: [0] }],
        fun: checkSignCode
      },
      {
        text: "删除",
        fun: del,
        noshow: [{ key: "MeetingStatusIntro", val: ["已结束", "未开始", "即将开始", "会议中"] }],
        bind: {
          class: "danger_btn",
          text: true,
          link: false,
          plain: true,
          color: "red"
        }
      },
      {
        text: "取消会议",
        fun: revoke,
        noshow: [{ key: "MeetingStatusIntro", val: ["已结束", "已撤销"] }],
        bind: {
          class: "danger_btn",
          text: true,
          link: false,
          plain: true,
          color: "red"
        }
      }
    ],
    operatorConfig: {
      label: "操作"
    }
  }
});
const getmeetingRecordList = () => {
  let params = {
    ...post.form,
    meetingWayType: newsStatus.value,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  meetingRecordList(params).then((res: any) => {
    post.table.data = res.data.array;
    post.table.total = res.data.totalSize;
    console.log(res);
  });
};
onMounted(() => {
  getmeetingRecordList();
});
</script>
<style scoped lang="scss">
:deep(.el-scrollbar__view) {
  height: 100%;
}
.headtitle {
  width: 65%;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.createType101 {
  margin-left: 6px;
  width: 36px;
  height: 20px;
  background: #ebf4ff;
  border-radius: 4px;
  color: #4c9dff;
}
.createType102 {
  margin-left: 6px;
  width: 36px;
  height: 20px;
  background: #e5faf0;
  border-radius: 4px;
  color: #56b889;
}
.createType103 {
  margin-left: 6px;
  width: 36px;
  height: 20px;
  background: #ffeded;
  border-radius: 4px;
  color: #ff4c4c;
}
.mettingRecord {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  display: flex;
  flex-direction: column;
  .radioButton {
    padding-top: 0;
  }
  :deep(.signNum) {
    color: #004a9a;
    cursor: pointer;
  }
  :deep(.el-radio-group) .el-radio-button__inner {
    width: auto;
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
:deep(.danger_btn):hover {
  background: transparent;
  color: red;
}
</style>
