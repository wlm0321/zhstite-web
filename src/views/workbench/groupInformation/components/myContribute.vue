<!--
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-10-31 15:42:17
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2024-03-09 16:19:01
 * @Description: 
 * @FilePath: /ztportal-web/src/views/workbench/groupInformation/components/myContribute.vue
 * 
-->
<template>
  <div class="contributeDialog">
    <dialogCom v-bind="DialogProps" ref="myDialog" :customClass="'organizationDialog'">
      <div class="pd20">
        <div class="header">
          <div class="box">
            <div class="box-number text-c">{{ statisticsList.month }}</div>
            <div class="box-text text-c">本月投稿</div>
          </div>
          <div class="box ml10">
            <div class="box-number text-c">{{ statisticsList.monthPass }}</div>
            <div class="box-text text-c">本月通过</div>
          </div>
          <div class="box ml10">
            <div class="box-number text-c">{{ statisticsList.total }}</div>
            <div class="box-text text-c">总共投稿</div>
          </div>
        </div>
        <div class="table">
          <div class="title ml14">信息列表</div>
          <t-layout-page class="mt20">
            <t-layout-page-item>
              <t-table
                :table="postState.table"
                :columns="postState.table.columns"
                height="100%"
                @size-change="handlesSizeChange"
                @page-change="handlesCurrentChange"
              >
                <template #GroupInformationStatusIntro="{ scope }">
                  <div class="flex-box">
                    <div :class="scope?.row.GroupInformationStatusIntro === '不通过' ? 'red' : ''">
                      {{ scope?.row.GroupInformationStatusIntro }}
                    </div>
                  </div>
                </template></t-table
              >
            </t-layout-page-item>
          </t-layout-page>
        </div>
      </div>
    </dialogCom>
    <contribute ref="contributeDialog"></contribute>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { parseTime } from "@/utils";
import { useRouter, useRoute } from "vue-router";
const router = useRouter();
const routePath = ref();
const route = useRoute();
routePath.value = route.path.split("/");
import { submissionStatistics, submissionList, groupInformationDelete } from "@/api/workbench/groupInformation";
import dialogCom from "@/components/dialog/index.vue";
import contribute from "./contribute.vue";
const contributeDialog = ref<InstanceType<typeof contribute> | null>(null);
const DialogProps = { title: "我的投稿", footer: false, width: "1053px", top: "5%" };
const myDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const statisticsList = ref();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const openMyDialog = () => {
  myDialog.value?.openDialog();
};
const getStatisticsList = async () => {
  let res = await submissionStatistics();
  if (res.code === 20000) {
    statisticsList.value = res.data;
  }
};
const edit = (item: any) => {
  contributeDialog.value?.openDialog(item.groupInformationId);
};
const toInfo = (item: any) => {
  const url = router.resolve({
    path: `/${routePath.value[1]}/groupInformation/groupInformationInfo`,
    query: { groupInformationId: item.groupInformationId, organizeId: item.organizeId }
  });
  window.open(url.href, "_blank");
};
const del = (item: any) => {
  if (item.groupInformationId) {
    groupInformationId.value = item.groupInformationId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const groupInformationId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    groupInformationId: groupInformationId.value
  };
  let res = await groupInformationDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    groupInformationId.value = null;
    delDialog.value.dialogVisible = false;
    getSubmissionList();
  }
};

const postState = reactive({
  table: {
    // firstColumn: { type: "selection", fixed: true },
    firstColumn: { type: "index", fixed: true },
    data: [],
    total: 0,
    currentPage: 1,
    pageSize: 20,
    // 表头数据
    columns: [
      { prop: "title", label: "标题" },
      { prop: "type", label: "类型" },
      { prop: "createTime", label: "添加时间" },
      { prop: "GroupInformationStatusIntro", label: "状态", slotName: "GroupInformationStatusIntro" }
    ],
    // 操作
    operator: [
      {
        text: "预览",
        fun: toInfo,
        noshow: [{ key: "GroupInformationStatusIntro", val: ["不通过"] }]
      },
      {
        text: "编辑",
        fun: edit,
        noshow: [{ key: "GroupInformationStatusIntro", val: ["审核中", "已发布"] }]
      },
      {
        text: "删除",
        type: "danger",
        fun: del
      }
    ],
    operatorConfig: {
      label: "操作"
    }
  }
});
const getSubmissionList = () => {
  submissionList().then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      return {
        ...item,
        page: postState.table.currentPage,
        size: postState.table.pageSize,
        createTime: parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}")
      };
    });
    postState.table.data = aList;
    postState.table.total = res.data.totalSize;
  });
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getSubmissionList();
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getSubmissionList();
};
onMounted(() => {
  getSubmissionList();
  getStatisticsList();
});
defineExpose({ openMyDialog });
</script>

<style scoped lang="scss">
.contributeDialog {
  .pd20 {
    padding: 20px;
  }
  .red {
    color: #ff5851;
  }
  .header {
    display: flex;
    .box {
      width: 165px;
      height: 77px;
      background: #ffffff;
      box-shadow: 0px 3px 15px 0px rgba(26, 71, 148, 0.18);
      border-radius: 8px;
      .box-number {
        text-align: center;
        font-size: 28px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: #333333;
        line-height: 28px;
        padding-top: 11px;
      }
      .box-text {
        text-align: center;
        font-size: 14px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: #666666;
        line-height: 20px;
        padding-top: 8px;
      }
    }
  }
  .table {
    margin-top: 30px;
    .title {
      width: 64px;
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
    }
  }
}
:deep(.t-table) {
  // .el-pagination {
  //   display: none;
  // }
  .header_wrap {
    display: none;
  }
}
</style>
