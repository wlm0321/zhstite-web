<template>
  <div class="commentManage">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <div class="post_table">
      <t-adaptive-page
        class="table"
        row-key="id"
        :opts="addOpts"
        :table="postState.table"
        :columns="postState.table.columns"
        height="100%"
      >
        <template #title>
          <div class="mr20">已有评论：{{ postState.table.total }}条</div>
          <div class="flex-box">
            <el-button type="primary" @click="addComment">发布评论</el-button>
          </div>
        </template>
        <template #createTime="{ scope }">
          <div>{{ parseTime(scope.row.createTime) }}</div>
        </template>
        <template #reply="{ scope }">
          <div v-if="scope.row.reply">{{ scope.row.reply.content }}</div>
        </template>
        <template #replyTime="{ scope }">
          <div v-if="scope.row.reply">{{ parseTime(scope.row.reply.createTime) }}</div>
        </template>
      </t-adaptive-page>
    </div>
    <!-- 发布评论 -->
    <dialogCom v-bind="addDialogProps" ref="addForm" @submit="submitAddForm" @cancel="addCancel" @close="addCloseForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form style="margin: 5px" ref="addTFormDemo" v-model="addFormOpts.ref" :formOpts="addFormOpts" :labelWidth="'0px'">
            <template #content>
              <!-- <span>评论：</span> -->
              <el-input
                v-model="addFormOpts.formData.content"
                resize="none"
                type="textarea"
                placeholder="评论千万条，需要你的发声"
              >
              </el-input>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <!-- 回复评论 -->
    <dialogCom v-bind="replyDialogProps" ref="replyForm" @submit="submitReplyForm" @cancel="replyCancel" @close="replyCloseForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form
            style="margin: 5px"
            ref="replyTFormDemo"
            v-model="replyFormOpts.ref"
            :formOpts="replyFormOpts"
            :labelWidth="'0px'"
          >
            <template #content>
              <el-input
                v-model="replyFormOpts.formData.content"
                resize="none"
                type="textarea"
                placeholder="评论千万条，需要你的发声"
              >
              </el-input>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import breadcrumb from "@/components/breadcrumb/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { deepClone, parseTime } from "@/utils";
import { useRouter, useRoute } from "vue-router";
import {
  managementSystemCommentList,
  managementSystemCommentAdd,
  managementSystemCommentDel,
  managementSystemCommentInfo,
  managementSystemCommentEdit
} from "@/api/workbench/manageSystem";

import { ElMessageBox } from "element-plus";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

// 面包屑
const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "管理制度", path: `/${routePath.value[1]}/manageSystem` },
  { name: "制度管理", path: `/${routePath.value[1]}/manageSystem/fileBackend` },
  { name: "评论管理", path: "" }
]);
const tabBack = () => {
  router.push(breadcrumbList[1].path);
};

const managementSystemId = route.query.managementSystemId;

const reply = async (row: any) => {
  replyFormOpts.formData = {};
  await replyForm.value?.openDialog();
  replyTFormDemo.value.clearValidate();
  replyFormOpts.formData.parentId = row.managementSystemCommentId;
};
const replyEdit = async (row: any) => {
  await replyForm.value?.openDialog();
  replyTFormDemo.value.clearValidate();
  let res = await managementSystemCommentInfo({ managementSystemCommentId: row.reply.managementSystemCommentId });
  replyFormOpts.formData.managementSystemCommentId = res.data.managementSystemCommentId;
  replyFormOpts.formData.content = res.data.content;
};

const commentDel = async (row: any) => {
  try {
    await ElMessageBox.confirm("是否确认删除选中的评论？(删除后将不可恢复)", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning"
    });
    await managementSystemCommentDel({ managementSystemCommentId: row.managementSystemCommentId });
    $ElMessage.success({
      message: "删除成功"
    });
    getManagementSystemCommentList();
  } catch (error) {
    console.error(error);
  }
};
const replyDel = async (row: any) => {
  try {
    await ElMessageBox.confirm("是否确认删除选中的回复？(删除后将不可恢复)", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning"
    });
    await managementSystemCommentDel({ managementSystemCommentId: row.reply.managementSystemCommentId });
    $ElMessage.success({
      message: "删除成功"
    });
    getManagementSystemCommentList();
  } catch (error) {
    console.error(error);
  }
};
const postState = reactive({
  firstColumn: { type: "selection", fixed: true },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "staffName", label: "评论人", width: "50px" },
      { prop: "companyName", label: "公司/部门", width: "80px" },
      { prop: "content", label: "评论内容", width: "110px" },
      { prop: "createTime", label: "评论时间", width: "75px", slotName: "createTime" },
      { prop: "reply", label: "回复内容", width: "120px", slotName: "reply" },
      { prop: "replyTime", label: "回复时间", width: "75px", slotName: "replyTime" }
    ],
    // 操作
    operator: [
      {
        text: "回复",
        fun: reply,
        show: { key: "haveReply", val: [0] }
      },
      {
        text: "编辑回复",
        fun: replyEdit,
        show: { key: "haveReply", val: [1] }
      },
      {
        text: "删除回复",
        fun: replyDel,
        show: { key: "haveReply", val: [1] }
      },
      {
        text: "删除评论",
        fun: commentDel
      }
    ],
    operatorConfig: {
      width: 75
    }
  }
});

const getManagementSystemCommentList = async () => {
  let res = await managementSystemCommentList({ managementSystemId: managementSystemId });
  postState.table.data = res.data.array;
  postState.table.total = res.data.totalSize;
  postState.table.data.forEach((item: any) => {
    if (item?.reply && item.reply?.id) {
      item.haveReply = 1;
    } else {
      item.haveReply = 0;
    }
  });
};

// 发布评论
// #region
const addComment = async () => {
  addFormOpts.formData = {};
  await addForm.value?.openDialog();
  addTFormDemo.value.clearValidate();
};
const addForm = ref();
const addDialogProps = { title: "发布评论", footer: true, width: "800px", footerBtnText: "发送评论" };
const addCancel = () => {
  addFormOpts.formData = {};
};
const addCloseForm = () => {
  addFormOpts.formData = {};
};
const addTFormDemo: any = ref<HTMLElement | null>(null);
const addOpts = computed(() => {
  return {};
});
const submitAddForm = () => {
  addFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = deepClone(addFormOpts.formData);
    params.managementSystemId = managementSystemId;
    params.commentType = 101;
    let res = await managementSystemCommentAdd(params);
    if (res.code === 20000) {
      addForm.value.dialogVisible = false;
      $ElMessage.success({ message: "发布成功" });
      getManagementSystemCommentList();
    }
  });
};
const addFormOpts: any = reactive({
  ref: null,
  formData: {
    content: null
  },
  fieldList: [
    {
      value: "content",
      slotName: "content",
      widthSize: 1
    }
  ],
  rules: {
    content: [{ required: true, message: "请输入内容", trigger: "blur" }]
  }
});
// #endregion

// 回复评论
// #region
const replyForm = ref();
const replyDialogProps = { title: "回复评论", footer: true, width: "800px", footerBtnText: "发送回复" };
const replyCancel = () => {
  replyFormOpts.formData = {};
};
const replyCloseForm = () => {
  replyFormOpts.formData = {};
};
const replyTFormDemo: any = ref<HTMLElement | null>(null);
const submitReplyForm = async () => {
  replyFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = deepClone(replyFormOpts.formData);
    params.commentType = 102;
    if (params.parentId) {
      let res = await managementSystemCommentAdd(params);
      if (res.code === 20000) {
        replyForm.value.dialogVisible = false;
        $ElMessage.success({ message: "添加成功" });
        getManagementSystemCommentList();
      }
    } else {
      let res = await managementSystemCommentEdit(params);
      if (res.code === 20000) {
        replyForm.value.dialogVisible = false;
        $ElMessage.success({ message: "回复成功" });
        getManagementSystemCommentList();
      }
    }
  });
};
const replyFormOpts: any = reactive({
  ref: null,
  formData: {
    content: null,
    parentId: null
  },
  fieldList: [
    {
      value: "content",
      slotName: "content",
      widthSize: 1
    }
  ],
  rules: {
    content: [{ required: true, message: "请输入内容", trigger: "blur" }]
  }
});
// #endregion
onMounted(() => {
  getManagementSystemCommentList();
});
</script>

<style scoped lang="scss">
.commentManage {
  height: 100%;
  .breadcrumb {
    padding: 15px 0 15px 20px;
    background: #fff;
  }
  .el-textarea {
    height: 100px;
    :deep(.el-textarea__inner) {
      height: 100px;
    }
  }
}
</style>
