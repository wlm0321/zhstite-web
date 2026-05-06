<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-11 17:24:53
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-13 16:31:18
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\email\components\readSearchDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" :title="props.title" ref="readSearchDialogRef">
    <div class="frame_table">
      <t-adaptive-page
        class="table"
        row-key="id"
        :table="frameState.table"
        :opts="opts"
        :columns="frameState.table.columns"
        height="100%"
        @size-change="handlesSizeChange"
        @page-change="handlesCurrentChange"
      >
        <template #title>
          <t-query-condition :opts="opts" @submit="conditionEnter" :isExpansion="true" :isShowOpen="false" class="">
          </t-query-condition>
        </template>
        <template #readRecord="{ scope }">
          <div>
            {{ scope.row.readRecord === 1 ? "已读" : "未读" }}
          </div>
        </template>
        <template #readTime="{ scope }">
          <div>
            {{ parseTime(scope.row.readTime, "{y}-{m}-{d} {h}:{i}") }}
          </div>
        </template>
      </t-adaptive-page>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
//0915
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { emailRecordReadList } from "@/api/workbench/email";
import { parseTime } from "@/utils";

const props = withDefaults(defineProps<{ title?: string; emailId: number | null }>(), {
  title: "站内信是否已读",
  emailId: null
});
const DialogProps = { footer: false, width: "800px" };
const readSearchDialogRef = ref();
const frameState = reactive({
  queryData: {
    recipientName: null, // 组织名称
    readRecord: null // 是否已读
  },
  listTypeInfo: {
    // organizeIdList: [],
    readRecordList: [
      {
        label: "未读",
        value: "0"
      },
      {
        label: "已读",
        value: "1"
      }
    ]
  },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "recipientName", label: "姓名" },
      { prop: "organizeName", label: "部门" },
      { prop: "readRecord", label: "是否已读", slotName: "readRecord" },
      { prop: "readTime", label: "读信时间", slotName: "readTime" }
    ]
  }
});
const handlesSizeChange = (val: number) => {
  frameState.table.pageSize = val;
  getReadList();
};
const handlesCurrentChange = (val: number) => {
  frameState.table.currentPage = val;
  getReadList();
};
// 筛选条件
const opts = computed(() => {
  return {
    recipientName: {
      label: "姓名",
      labelWidth: "40px",
      comp: "el-input",
      placeholder: "请输入姓名"
    },
    readRecord: {
      label: "是否已读",
      placeholder: "请选择",
      comp: "el-select",
      type: "select-arr",
      list: "readRecordList",
      arrLabel: "label",
      arrKey: "value",
      event: "select",
      labelWidth: "80px",
      listTypeInfo: frameState.listTypeInfo
    }
  };
});
// 点击查询按钮
const conditionEnter = (data: any) => {
  frameState.table.currentPage = 1;
  frameState.queryData = data;
  getReadList();
};
const openDialog = async () => {
  await getReadList();
  nextTick(() => {
    readSearchDialogRef.value?.openDialog();
  });
};
// 列表
const getReadList = async () => {
  let postData = {
    page: frameState.table.currentPage,
    size: frameState.table.pageSize,
    emailId: props.emailId,
    ...frameState.queryData
  };
  let res = await emailRecordReadList(postData);
  if (res.code === 20000) {
    frameState.table.data = res.data.array;
    frameState.table.total = res.data.totalSize;
  }
};
onMounted(() => {});
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.frame_table) {
  .t-query-condition {
    margin-bottom: 10px;
  }
  .header_wrap {
    .header_title {
      margin-left: 0;
    }
    .toolbar_top {
      display: none;
    }
  }
}
</style>
