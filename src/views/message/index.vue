<template>
  <div class="all-message flex-box flex-direction-c">
    <div class="tabs-menu">
      <el-tabs v-model="tabsMenuValue" @tab-click="tabClick">
        <el-tab-pane v-for="item in tabsMenuList" :key="item?.name" :label="item?.name" :name="item?.name">
          <template #label>
            {{ item?.title }}
          </template>
        </el-tab-pane>
      </el-tabs>
    </div>

    <div class="bg-white flex-box flex-direction-c">
      <div class="flex-box flex-between">
        <div class="flex-box">
          <el-input
            class="mr10 search-border"
            clearable
            style="width: 228px"
            @keyup.enter="search"
            v-model="content"
            @clear="search"
            placeholder="请输入关键字"
          >
            <template #prefix>
              <el-icon color="#2E65DF">
                <Search />
              </el-icon>
            </template>
          </el-input>
          <el-button type="primary" @click="search">搜索</el-button>

          <!-- <div class="edit" v-if="stringOperator('')" @click="()"><img src="@/assets/images/edit.png" /></div> -->
        </div>
        <div class="flex-box">
          <div class="all-read parColor" @click="readAll">
            <img src="@/assets/images/read.png" class="read" />
            <span class="font12">全部已读</span>
          </div>
          <div class="all-read c99 ml10" @click="getNoticeBatchDelete">
            <img src="@/assets/images/del.png" class="read" />
            <span class="font12">批量删除</span>
          </div>
        </div>
      </div>
      <el-table
        class="table-height mt10"
        ref="multipleTableRef"
        :data="tableData"
        @row-click="rowClick"
        height="100%"
        @cell-click="toJump"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column label="标题" width="730">
          <template #default="scope">
            <div class="flex-box flex-ver-v">
              <div v-if="scope.row.ynRead === 0" class="points"></div>
              <div class="color-333 sle">{{ scope.row.title }}</div>
            </div>
            <div class="w700 color-999">{{ scope.row.content }}</div>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="时间">
          <template #default="scope">
            {{ parseTime(scope.row.createTime, "{y}年{m}月{d}日") }}
          </template>
        </el-table-column>
        <el-table-column prop="NoticeCategoryIntro" label="类型" />
      </el-table>
      <div class="flex-box flex-ver-v flex-ver-h-right mt30">
        <el-pagination
          v-model:current-page="currentPage3"
          v-model:page-size="pageSize3"
          background
          :small="true"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes,prev, pager, next, jumper"
          :total="totalSize"
          @current-change="handleCurrentChange"
        />
      </div>
    </div>
    <dialogCom v-bind="messageDialogProps" ref="messageRefDialog" @submit="submitDelete">
      <div class="dialogCom_text flx-center">确定要批量删除吗?</div>
    </dialogCom>
  </div>
</template>
<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { useUserStore } from "@/store/modules/user";
import { ref } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
import { ElTable } from "element-plus";
import { parseTime } from "@/utils";
import { noticeList, noticeReadAll, noticeRead, noticeBatchDelete, noticeCountRead, jumpUrl } from "@/api/message/index";
import { TabsPaneContext } from "element-plus";
const messageRefDialog = ref();
const messageDialogProps = { title: "批量删除", footer: true, width: "380px", height: "200px", top: "20vh" };
const userStore = useUserStore();
// tabs切换
const tabsMenuValue = ref("");
const tabsMenuList = reactive([
  { title: "全部消息", name: "" },
  // { title: "动态提醒", name: "101" },
  // { title: "审批抄送", name: "102" },
  // { title: "应用提醒", name: "103" },
  // { title: "系统消息", name: "104" }
  { title: "未读", name: "0" },
  { title: "已读", name: "1" }
]);
const tabClick = (tabItem: TabsPaneContext) => {
  tabsMenuValue.value = tabItem.props.label;
  getNoticeList();
};
//表格
const content = ref("");
const multipleSelection = ref([]);
const currentPage3 = ref(1);
const pageSize3 = ref(10);
const totalSize = ref(50);
const handleCurrentChange = (val: number) => {
  console.log(`current page: ${val}`);
  getNoticeList();
};
const tableData = ref([]);
const handleSelectionChange = (val: any) => {
  multipleSelection.value = val;
};
const submitDelete = () => {
  let ids = multipleSelection.value.map((v: any) => v.noticeId);
  noticeBatchDelete({ ids: ids }).then(() => {
    $ElMessage.success({ message: "删除成功" });
    messageRefDialog.value!.dialogVisible = false;
    getNoticeList();
  });
};
// 阅读全部
const readAll = () => {
  noticeReadAll({ category: tabsMenuValue.value }).then(() => {
    $ElMessage.success({
      message: "阅读全部成功"
    });
    getNoticeList();
    getNoticeCountRead();
  });
};
// 行点击
const rowClick = (row: any) => {
  if (row.ynRead === 0) {
    noticeRead({ noticeId: row.noticeId }).then(() => {
      $ElMessage.success({
        message: "阅读成功"
      });
      getNoticeList();
      getNoticeCountRead();
    });
  }
};
// 未读数
const getNoticeCountRead = () => {
  noticeCountRead().then((res: any) => {
    userStore.readNum = res.data.value;
  });
};
// 删除
const getNoticeBatchDelete = () => {
  if (multipleSelection.value.length === 0) {
    $ElMessage.warning({ message: "请选择消息" });
    return;
  } else {
    messageRefDialog.value?.openDialog();
  }
};
// 点击跳转
const toJump = (row: any) => {
  if (row.jump === 1) {
    jumpUrl({ dataId: row.noticeId, type: 103 }).then((res: any) => {
      window.open(res.data.url, "_blank");
    });
  }
};
const search = () => {
  currentPage3.value = 1;
  getNoticeList();
};
const getNoticeList = () => {
  let params = {
    page: currentPage3.value,
    size: pageSize3.value,
    content: content.value,
    ynRead: tabsMenuValue.value
  };
  noticeList(params).then((res: any) => {
    tableData.value = res.data.array;
    totalSize.value = res.data.totalSize;
  });
};

onMounted(() => {
  getNoticeList();
});
</script>
<style lang="scss" scoped>
.all-message {
  width: 1430px;
  margin: auto;
  height: 100%;
  border-radius: 6px;
  padding: 12px 20px;
  overflow: hidden;
  .w200 {
    width: 200px;
  }

  .bg-white {
    background-color: var(--el-color-white);
    padding: 12px 20px;
    flex: 1;
    overflow: auto;
  }

  .all-read {
    width: 95px;
    height: 30px;
    line-height: 26px;
    background: #ffffff;
    border-radius: 15px;
    text-align: center;
    cursor: pointer;

    .read {
      width: 16px;
      height: 16px;
      vertical-align: middle;
      margin-right: 4px;
    }
  }
  .parColor {
    border: 1px solid $primary-color;
    color: $primary-color;
  }
  .c2e {
    border: 1px solid #2e65df;
    color: #2e65df;
  }

  .c99 {
    border: 1px solid #999;
    color: #999;
  }

  .color99 {
    color: #999;
  }

  .points {
    width: 6px;
    height: 6px;
    background: #faa100;
    border-radius: 50%;
    margin-right: 10px;
  }

  .w700 {
    width: 700px;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }

  :deep(.cell) {
    cursor: pointer;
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
.dialogCom_text {
  height: 86px;
  font-size: 16px;
  color: #333333;
}
</style>
