<template>
  <div class="new-list flex-box flex-direction-c">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <div class="tabs-menu">
      <el-tabs v-model="tabsMenuValue" @tab-click="tabClick">
        <el-tab-pane v-for="item in tabsMenuList" :key="item?.name" :label="item?.name" :name="item?.name">
          <template #label>
            {{ item?.title }}
          </template>
        </el-tab-pane>
      </el-tabs>
    </div>
    <div class="newsBulletin flex-box">
      <div class="post_table serach-box flex1 flex-box flex-direction-c">
        <div class="flex-box flex-between">
          <div class="w80Per">
            <t-query-condition
              :opts="opts"
              @submit="conditionEnter"
              @keyup.enter="conditionEnter"
              :isExpansion="true"
              :isShowOpen="false"
              @reset="resetForm"
            >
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
            <el-button type="default" v-if="stringOperator('073527')" round @click="config()">审核配置</el-button>
            <el-button type="primary" round @click="addNews()" v-if="stringOperator('830555')"
              ><el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
            >
          </div>
        </div>

        <div class="head-tab2 mb14 radioBox flex-box flex-between">
          <radioGroupBtn class="pd-top0" v-model:btnDefault="btnDefault" :radioGroupList="radioGroupList" @change-btn="changeBtn">
          </radioGroupBtn>
          <div class="flex-box flex-ver">
            <div
              v-if="stringOperator('121879')"
              round
              class="right-button mt24 copyBtn flex-box flex-ver"
              @click="openCopyDialog()"
            >
              <span class="font14">复制权限配置</span>
            </div>
          </div>
        </div>
        <t-layout-page class="flex-table">
          <t-layout-page-item>
            <t-table
              :table="postState.table"
              @size-change="handlesSizeChange"
              @page-change="handlesCurrentChange"
              :columns="postState.table.columns"
            >
              <template #title="{ scope }">
                <div class="flex-box pointer flex-ver-v">
                  <div v-if="scope?.row.top === 1" class="top flex-box flex-ver">置顶</div>
                  <div class="text-ellipsis">{{ scope?.row.title }}</div>
                </div>
              </template>
            </t-table>
          </t-layout-page-item>
        </t-layout-page>
      </div>
    </div>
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
    <copyDialog ref="copyDialogRef" title="复制权限配置" dialogType="新闻公告" :copy-data="CopyData"> </copyDialog>
  </div>
</template>
<script setup lang="ts">
// import mittBus from "@/utils/mittBus";
import dialogCom from "@/components/dialog/index.vue";
import copyDialog from "@/views/workbench/chairmanDynamic/components/copyDialog.vue";
import { useRouter, useRoute } from "vue-router";
const route = useRoute();
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { newsBulletinType } = storeToRefs(userStore);
const userInfoName: any = userStore.userInfo.name;
import { cloneDeep } from "lodash";
import radioGroupBtn from "@/components/radioButton/index.vue";
import breadcrumb from "@/components/breadcrumb/index.vue";
import { parseTime, stringOperator, limitsOperator } from "@/utils";
import {
  backendNewsList,
  newsNoticeUnPublish,
  newsNoticePublish,
  newsNoticeDelete,
  newsNoticeRecover,
  pendingApprovalList,
  unApproval,
  newsNoticeDeleteForce,
  // newsNoticeConfigPrivilege,
  newsNoticeConfigPrivilegeInfo
} from "@/api/workbench/news";
import { myScopePortalAndRootOrganizes } from "@/api/workbench/metting";
import { useI18n } from "vue-i18n";
import { TabsPaneContext } from "element-plus";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const { t } = useI18n();
const router = useRouter();
const routePath = ref();
routePath.value = route.path.split("/");
//
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "新闻公告", path: `/${routePath.value[1]}/newsBulletin` },
  { name: "后台管理", path: "" }
]);
const tabBack = (val: any) => {
  router.push(val.path);
};
// tabs切换
const tabsMenuValue = ref("");
tabsMenuValue.value = newsBulletinType.value.toString();
const tabsMenuList = reactive([
  { title: "新闻中心", name: "101" },
  { title: "直击一线", name: "102" },
  { title: "转型评述", name: "103" },
  { title: "公告公示", name: "104" }
]);
const tabClick = (tabItem: TabsPaneContext) => {
  postState.table.currentPage = 1;
  tabsMenuValue.value = tabItem.props.label;
  newsStatus.value = "";
  btnDefault.value = "全部";
  getNewsList();
};
// 新闻状态
const btnDefault = ref("全部");
const radioGroupList = reactive([
  { label: "全部" },
  { label: "已发布" },
  { label: "待发布" },
  { label: "待审批" },
  { label: "草稿" },
  { label: "回收站" }
]);
// 表格
const addNews = () => {
  router.push({ path: `/${routePath.value[1]}/newsBulletin/addNews`, query: { tabsMenuValue: tabsMenuValue.value } });
};
const preview = (item: any) => {
  const url = router.resolve({
    path: `/${routePath.value[1]}/newsBulletin/newsNoticeDetail`,
    query: { newsNoticeId: item.newsNoticeId }
  });
  window.open(url.href, "_blank");
};
const resetFile = (item: any) => {
  newsNoticeRecover({ newsNoticeId: item.newsNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "恢复成功" });
      getNewsList();
    }
  });
};
const edit = (item: any) => {
  router.push({
    path: `/${routePath.value[1]}/newsBulletin/addNews`,
    query: { tabsMenuValue: tabsMenuValue.value, newsNoticeId: item.newsNoticeId }
  });
};
const release = (item: any) => {
  newsNoticePublish({ newsNoticeId: item.newsNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "发布成功" });
      getNewsList();
    }
  });
};
const cancelApproval = (item: any) => {
  unApproval({ newsNoticeId: item.newsNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "取消成功" });
      getNewsList();
    }
  });
};
const approval = (item: any) => {
  router.push({
    path: `/${routePath.value[1]}/newsBulletin/addNews`,
    query: { tabsMenuValue: tabsMenuValue.value, newsNoticeId: item.newsNoticeId, appType: 1 }
  });
};
const unrelease = (item: any) => {
  newsNoticeUnPublish({ newsNoticeId: item.newsNoticeId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "取消成功" });
      getNewsList();
    }
  });
};
// 删除
const del = (item: any) => {
  if (item.newsNoticeId) {
    newsNoticeId.value = item.newsNoticeId;
    delDialog.value?.openDialog();
  }
};
// 彻底删除
const deleteForce = (item: any) => {
  if (item.newsNoticeId) {
    newsNoticeId.value = item.newsNoticeId;
    deleteForceDialog.value?.openDialog();
  }
};
// 删除弹框
const delDialog = ref();
const newsNoticeId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    newsNoticeId: newsNoticeId.value
  };
  let res = await newsNoticeDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    newsNoticeId.value = null;
    delDialog.value.dialogVisible = false;
    getNewsList();
  }
};
// 彻底删除弹框
const deleteForceDialog = ref();
const deleteForceProps = { footer: true };
const deleteForceSubmit = async () => {
  let postData = {
    newsNoticeId: newsNoticeId.value
  };
  let res = await newsNoticeDeleteForce(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    newsNoticeId.value = null;
    deleteForceDialog.value.dialogVisible = false;
    getNewsList();
  }
};

const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getNewsList();
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getNewsList();
};
const resetForm = () => {
  if (organizeList.value.length > 0) {
    selectedOrganizeId.value = organizeList.value[0].organizeId;
  }
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
};
let operator = [
  {
    code: true,
    text: "预览",
    fun: preview
  },
  {
    code: "571166",
    text: "恢复",
    fun: resetFile,
    noshow: [{ key: "status", val: [101, 103, 105, 107, 102, 104] }]
  },
  {
    // 0819 回收站新增彻底删除
    text: "彻底删除",
    code: "830967",
    fun: deleteForce,
    noshow: [{ key: "status", val: [101, 103, 105, 107, 102, 104] }]
  },
  {
    text: "编辑",
    code: "266031",
    fun: edit,
    noshow: [{ key: "status", val: [106, 103, 104] }] // 0819 已发布也可以编辑
  },
  {
    text: "发布",
    code: "831840",
    fun: release,
    show: { key: "status", val: [102] }
  },
  {
    text: "审批",
    code: "886501",
    fun: approval,
    show: { key: "status", val: [103] }
  },
  {
    text: "取消审批",
    code: "886501",
    fun: cancelApproval,
    show: { key: "creatorName", val: [userInfoName] },
    noshow: [{ key: "status", val: [101, 102, 105, 106, 107] }]
  },
  {
    code: "365153",
    text: "取消发布",
    fun: unrelease,
    show: { key: "status", val: [101] }
  },
  {
    code: "197499",
    type: "danger",
    text: "删除",
    fun: del,
    noshow: [{ key: "status", val: [101, 106, 103, 104] }]
  }
];
const postState = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      fromTime: "",
      title: ""
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "title", label: "标题", slotName: "title", minWidth: "220px" },
      { prop: "creatorName", label: "创建人", width: "130px" },
      { prop: "createTime", label: "添加时间", width: "130px" },
      { prop: "publishTime", label: "发布时间", width: "130px" },
      { prop: "organizeName", label: "发布单位", minWidth: "220px" },
      { prop: "NewsNoticeStatusIntro", label: "状态", width: "130px" }
    ],
    // 操作
    // 100:立即发布,101:已发布,102:待发布,103:待审核,104:审核中,105:草稿,106:已删除,107:待修改;
    operator: [],
    operatorConfig: {
      label: "操作",
      width: 180
    }
  }
});
// 筛选条件
const opts = computed(() => {
  return {
    fromTime: {
      label: "添加时间",
      value: "fromTime",
      comp: "el-date-picker"
    },
    title: {
      label: "标题",
      value: "title",
      comp: "el-input"
    },
    publishOrganizeId: {
      placeholder: "请选择所在地点",
      value: "publishOrganizeId",
      slotName: "publishOrganizeId"
    }
  };
});
// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = {
    ...data,
    fromTime: data?.fromTime ? Date.parse(data.fromTime) : "",
    publishOrganizeId: selectedOrganizeId.value
  };
  if (newsStatus.value === 103) {
    getpendingApprovalList();
  } else {
    getNewsList();
  }
};
//
const getNewsList = () => {
  let params = {
    ...postState.table.formData,
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    type: tabsMenuValue.value,
    status: newsStatus.value,
    publishOrganizeId: selectedOrganizeId.value
  };
  backendNewsList(params).then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      return {
        ...item,
        publishTime: parseTime(item.publishTime, "{y}-{m}-{d}"),
        createTime: parseTime(item.createTime, "{y}-{m}-{d}")
      };
    });
    postState.table.data = aList;
    postState.table.total = res.data?.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  });
};
// 待审批列表
const getpendingApprovalList = () => {
  let params = {
    ...postState.table.formData,
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    type: tabsMenuValue.value
  };
  pendingApprovalList(params).then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      return {
        ...item,
        publishTime: parseTime(item.publishTime, "{y}-{m}-{d}"),
        createTime: parseTime(item.createTime, "{y}-{m}-{d}")
      };
    });
    postState.table.data = aList;
    postState.table.total = res.data?.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  });
};
let newsStatus = ref();
const changeBtn = (accept: any) => {
  switch (accept) {
    case t("全部"):
      newsStatus.value = null;
      break;
    case t("已发布"):
      newsStatus.value = 101;
      break;
    case t("待发布"):
      newsStatus.value = 102;
      break;
    case t("草稿"):
      newsStatus.value = 105;
      break;
    case t("回收站"):
      newsStatus.value = 106;
      break;
    case t("待审批"):
      newsStatus.value = 103;
      break;
  }
  postState.table.currentPage = 1;

  if (accept === "待审批") {
    getpendingApprovalList();
  } else {
    getNewsList();
  }
};

// 审核配置
const config = () => {
  router.push({ path: `/${routePath.value[1]}/newsBulletin/newsAuditConfig` });
};
// 复制权限配置
const copyDialogRef = ref();
const CopyData: any = ref();
const openCopyDialog = async () => {
  let res = await newsNoticeConfigPrivilegeInfo();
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
    accessCode: 609983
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
  getNewsList();
});
onActivated(async () => {
  await getMyScopePortalAndRootOrganizes();
  getNewsList();
});
</script>

<style scoped lang="scss">
.breadcrumb {
  padding: 20px 0px 10px 20px;
  background: #fff;
  height: 48px;
}
.new-list {
  // background: #fff;
  border-radius: 6px;
  width: 100%;
  height: 100%;
  overflow: hidden;
}
.newsBulletin {
  flex: 1;
  padding: 20px;
  position: relative;
  border-radius: 6px;
  overflow: hidden;
  background: #fff;
  // 导航栏添加

  .t-query-condition.el-form {
    display: flex;
    flex: none;
  }
  .top {
    border-radius: 3px;
    min-width: 30px;
    background: #ff3b30;
    color: #fff;
    font-size: 10px;
    margin-right: 5px;
    text-align: center;
    height: 16px;
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .header_title {
    margin: 0;
    padding: 0;
  }

  :deep(.post_table) {
    width: 100%;
    // height: 100%;
    .t-table .header_wrap {
      margin-top: 1px;
      margin-bottom: 35px;
    }
    .el-form-item__label {
      display: none;
    }
    .t-table .header_wrap .header_title {
      margin-left: 0;
      margin-bottom: 25px;
      padding: 0;
    }
  }
}
.tabs-menu {
  position: relative;
  width: 100%;
  height: 58px;
  :deep(.el-tabs) {
    display: flex;
    flex-direction: column;
    --el-tabs-header-height: 48px;
    height: 58px;
    .el-tabs__header {
      background-color: var(--el-color-white);
      border-radius: 6px;
      height: 48px;
      padding: 0 30px;
    }
    .el-tabs__nav-wrap::after {
      background: transparent;
    }
    .el-tabs__active-bar {
      height: 3px;
    }
    .el-tabs__content {
      flex: 1;
      .el-tab-pane {
        height: 100%;
      }
    }
  }
}
:deep(.flex-table) {
  .header_wrap {
    display: none;
  }
}
.radioBox {
  .radioButton {
    padding-left: 0;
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
</style>
