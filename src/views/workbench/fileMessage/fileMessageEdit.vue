<template>
  <div class="file">
    <breadcrumb :breadcrumbList="breadcrumbList" :breadcrumbTitle="breadcrumbTitle" @tab-back="tabBack"></breadcrumb>
    <div class="post_table flex-box flex-between">
      <div class="w90Per">
        <t-query-condition :opts="opts" @submit="conditionEnter" @reset="resetFrom" :isExpansion="true" :isShowOpen="false">
          <template #type>
            <el-select v-model="fileNoticeType" class="m-2" placeholder="全部">
              <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </template>
          <template #publishOrganizeId>
            <el-select v-model="selectedOrganizeId" placeholder="">
              <el-option
                v-for="(item, index) in organizeList"
                :key="index + 'meetingRoomList'"
                :label="item.shortName"
                :value="item.organizeId"
              />
            </el-select>
          </template>
        </t-query-condition>
      </div>
      <div>
        <el-button round type="primary" @click="toAdd" v-if="stringOperator('165013')"
          ><el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
        >
      </div>
    </div>
    <div class="radioBox flex-box flex-between">
      <radio-button v-model:btnDefault="btnDefault" :radioGroupList="radioGroupList" @change-btn="changeBtn"></radio-button>
      <div class="flex-box flex-ver">
        <div v-if="stringOperator('907026')" round class="right-button mt24 copyBtn flex-box flex-ver" @click="openCopyDialog()">
          <span class="font14">复制权限配置</span>
        </div>
      </div>
    </div>
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          :table="postState.table"
          :columns="postState.table.columns"
          height="100%"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :stripe="true"
        >
          <template #title="{ scope }">
            <div class="flex-box">
              <div v-if="scope?.row.top === 1" class="top flex-box flex-ver">置顶</div>
              <div class="text-ellipsis">{{ scope?.row.title }}</div>
            </div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
    <dialogCom
      v-bind="deleteForceProps"
      ref="deleteForceDialog"
      :customClass="'delDialog'"
      @submit="deleteForceSubmit"
      title="彻底删除"
    >
      <div class="delText flx-center">是否彻底删除？(删除后无法恢复)</div>
    </dialogCom>
    <!-- 复制权限弹框 -->
    <copyDialog ref="copyDialogRef" title="复制权限配置" dialogType="文件通知" :copy-data="CopyData"> </copyDialog>
  </div>
</template>
<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import copyDialog from "@/views/workbench/chairmanDynamic/components/copyDialog.vue";
import { useRouter, useRoute } from "vue-router";
import breadcrumb from "@/components/breadcrumb/index.vue";
import radioButton from "@/components/radioButton/index.vue";
import {
  manageFileMessage,
  fileMessagePublish,
  fileMessageRecover,
  fileMessageUnPublish,
  fileMessageDelete,
  fileMessageDeleteForce,
  fileNoticeConfigPrivilegeInfo
} from "@/api/workbench/file";
import { myScopePortalAndRootOrganizes } from "@/api/workbench/metting";
import { cloneDeep } from "lodash";
import { parseTime, stringOperator, limitsOperator } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
// 预览
const preview = (item: any) => {
  const url = router.resolve({
    path: "/workbench/fileMessage/fileMessageInfo",
    query: { fileNoticeId: item.fileNoticeId, isBackend: 1 }
  });
  window.open(url.href, "_blank");
};
// 编辑
const edit = (item: any) => {
  router.push({
    path: "/workbench/fileMessage/fileMessageAdd",
    query: { fileNoticeId: item.fileNoticeId }
  });
};
// 发布
const release = (item: any) => {
  fileMessagePublish({ fileNoticeId: item.fileNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "发布成功" });
      getManageFileMessage();
    }
  });
};
// 取消发布
const cancelRelease = (item: any) => {
  fileMessageUnPublish({ fileNoticeId: item.fileNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "取消成功" });
      getManageFileMessage();
    }
  });
};
//   删除
const del = (item: any) => {
  if (item.fileNoticeId) {
    fileNoticeId.value = item.fileNoticeId;
    delDialog.value?.openDialog();
  }
};
// 彻底删除
const deleteForce = (item: any) => {
  if (item.fileNoticeId) {
    fileNoticeId.value = item.fileNoticeId;
    deleteForceDialog.value?.openDialog();
  }
};
// 删除弹框
const delDialog = ref();
const fileNoticeId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    fileNoticeId: fileNoticeId.value
  };
  let res = await fileMessageDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    fileNoticeId.value = null;
    delDialog.value.dialogVisible = false;
    getManageFileMessage();
  }
};
// 彻底删除弹框
const deleteForceDialog = ref();
const deleteForceProps = { footer: true };
const deleteForceSubmit = async () => {
  let postData = {
    fileNoticeId: fileNoticeId.value
  };
  let res = await fileMessageDeleteForce(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    fileNoticeId.value = null;
    deleteForceDialog.value.dialogVisible = false;
    getManageFileMessage();
  }
};

// 恢复
const restore = (item: any) => {
  fileMessageRecover({ fileNoticeId: item.fileNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "恢复成功" });
      getManageFileMessage();
    }
  });
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getManageFileMessage();
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getManageFileMessage();
};
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "文件通知", path: `/${routePath.value[1]}/fileMessage` },
  { name: "后台管理", path: "" }
]);
const btnDefault = ref("全部");
// 状态
const radioGroupList = reactive([
  { label: "全部", value: "" },
  { label: "已发布" },
  { label: "待发布" },
  { label: "草稿" },
  { label: "回收站" }
]);
const fileNoticeType = ref("");
const options = [
  {
    value: "",
    label: "全部"
  },
  {
    value: "101",
    label: "文件"
  },
  {
    value: "102",
    label: "公告"
  },
  {
    value: "103",
    label: "党群"
  }
];
const fileNoticeStatus = ref();
const tabBack = (val: any) => {
  router.push(val.path);
};
let operator = [
  {
    text: "预览",
    fun: preview,
    code: true
  },
  {
    text: "编辑",
    code: "550078",
    fun: edit,
    noshow: [{ key: "FileNoticeStatusIntro", val: ["已删除"] }] // 0819 已发布也可以编辑
  },
  {
    text: "发布",
    code: "153184",
    fun: release,
    noshow: [{ key: "FileNoticeStatusIntro", val: ["已发布", "已删除"] }]
  },
  {
    text: "删除",
    code: "263378",
    type: "danger",
    fun: del,
    noshow: [{ key: "FileNoticeStatusIntro", val: ["已发布", "已删除"] }]
  },
  {
    text: "取消发布",
    code: "647232",
    fun: cancelRelease,
    noshow: [{ key: "FileNoticeStatusIntro", val: ["草稿", "已删除", "待发布"] }]
  },
  {
    text: "恢复",
    code: "496840",
    fun: restore,
    noshow: [{ key: "FileNoticeStatusIntro", val: ["已发布", "草稿", "待发布"] }]
  },
  {
    // 0819 回收站新增彻底删除
    text: "彻底删除",
    code: "196743",
    fun: deleteForce,
    noshow: [{ key: "FileNoticeStatusIntro", val: ["已发布", "草稿", "待发布"] }]
  }
];
const changeBtn = (accept: any) => {
  switch (accept) {
    case "全部":
      fileNoticeStatus.value = "";
      break;
    case "已发布":
      fileNoticeStatus.value = 103;
      break;
    case "待发布":
      fileNoticeStatus.value = 102;
      break;
    case "草稿":
      fileNoticeStatus.value = 101;
      break;
    case "回收站":
      fileNoticeStatus.value = 104;
      break;
  }
  postState.table.currentPage = 1;
  getManageFileMessage();
};
const postState = reactive({
  table: {
    queryData: {
      createTime: "",
      title: "",
      fileNoticeType: null
    },
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "title", label: "标题", slotName: "title" },
      { prop: "publishStaffName", label: "创建人", width: "100px" },
      { prop: "FileNoticeTypeIntro", label: "类型", width: "90px" },
      { prop: "createTime", label: "添加时间", width: "180px" },
      { prop: "publishTime", label: "发布时间", width: "130px" },
      { prop: "FileNoticeStatusIntro", label: "状态", width: "120px" }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作",
      width: 180
    }
  }
});

const opts = computed(() => {
  return {
    createTime: {
      label: "",
      placeholder: "请选择时间",
      comp: "el-date-picker"
    },
    title: {
      label: "",
      placeholder: "请输入标题",
      comp: "el-input"
    },
    fileNoticeType: {
      label: "",
      value: "fileNoticeType",
      slotName: "type"
    },
    publishOrganizeId: {
      placeholder: "请选择所在地点",
      value: "publishOrganizeId",
      slotName: "publishOrganizeId"
    }
  };
});
const resetFrom = () => {
  if (organizeList.value.length > 0) {
    selectedOrganizeId.value = organizeList.value[0].organizeId;
  }
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
  fileNoticeType.value = "";
};
const toAdd = () => {
  router.push("/workbench/fileMessage/fileMessageAdd");
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.queryData = { ...data };
  getManageFileMessage();
};

const getManageFileMessage = () => {
  let params = {
    searchCreateTime: postState.table.queryData.createTime ? Date.parse(postState.table.queryData.createTime) : "",
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    title: postState.table.queryData.title,
    fileNoticeStatus: fileNoticeStatus.value,
    fileNoticeType: fileNoticeType.value,
    publishOrganizeId: selectedOrganizeId.value
  };
  manageFileMessage(params).then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      return {
        ...item,
        publishTime: parseTime(item.publishTime, "{y}-{m}-{d}"),
        createTime: parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}")
      };
    });
    postState.table.data = aList;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  });
};
// 复制权限配置
const copyDialogRef = ref();
const CopyData: any = ref();
const openCopyDialog = async () => {
  let res = await fileNoticeConfigPrivilegeInfo();
  if (res.code === 20000) {
    CopyData.value = res.data;
    nextTick(() => {
      copyDialogRef.value?.openDialog();
    });
  }
};
// 我有权限的门户单位列表+集团
const organizeList: any = ref([]);
const selectedOrganizeId = ref();
const getMyScopePortalAndRootOrganizes = async () => {
  let postData = {
    accessCode: 156695
  };
  let res = await myScopePortalAndRootOrganizes(postData);
  if (res.code === 20000) {
    organizeList.value = res.data.array;
    if (organizeList.value.length > 0) {
      selectedOrganizeId.value = organizeList.value[0].organizeId;
    }
  }
};
onMounted(async () => {
  await getMyScopePortalAndRootOrganizes();
  getManageFileMessage();
});
onActivated(async () => {
  await getMyScopePortalAndRootOrganizes();
  getManageFileMessage();
});
</script>

<style scoped lang="scss">
:deep(.el-form) {
  display: flex !important;
  grid-template-columns: repeat(5, minmax(0px, 20%)) !important;
  .el-select {
    width: 180px;
  }
}
.file {
  height: 100%;
  position: relative;
  background: #fff;
  padding: 0px 20px 20px 20px;
  display: flex;
  flex-direction: column;
  border-radius: 6px;
  .top {
    border-radius: 3px;
    width: 28px;
    height: 20px;
    background: #ff3b30;
    color: #fff;
    font-size: 12px;
    margin-right: 5px;
    min-width: 28px;
  }

  // 导航栏添加
  .add-pic {
    position: relative;
    width: 16px;
    height: 16px;
  }

  .t-query-condition.el-form {
    display: flex;
    flex: none;
  }

  .header_title {
    margin: 0;
    padding: 0;
  }

  .add-box {
    position: absolute;
    right: 20px;
    top: 18px;
  }
  .radioBox {
    .radioButton {
      padding-left: 0;
      padding-top: 16px !important;
    }
    .right-button {
      width: 95px;
      height: 30px;
      border-radius: 15px;
      border: 1px solid $primary-color;
      text-align: center;
      line-height: 30px;
      cursor: pointer;
      margin-left: 20px;
    }
    .copyBtn {
      width: 110px;
    }
  }

  :deep(.post_table) {
    width: 100%;
    margin-top: 16px;
    .el-form-item__label {
      display: none;
    }
    .t-table .header_wrap {
      margin-bottom: 35px;
    }
  }
}
</style>
