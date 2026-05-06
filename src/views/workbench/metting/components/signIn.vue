<template>
  <dialogCom v-bind="signDialogProps" ref="signDialogRef" customClass="signInDialog" title="签到">
    <div class="frame_table">
      <t-adaptive-page
        class="table"
        row-key="id"
        :table="postState.table"
        :opts="opts"
        :columns="postState.table.columns"
        height="100%"
        @size-change="handlesSizeChange"
        @page-change="handlesCurrentChange"
      >
        <template #title>
          <t-layout-page-item>
            <t-query-condition labelWidth="0" isShowOpen :opts="opts" @submit="conditionEnter"> </t-query-condition>
          </t-layout-page-item>
        </template>
      </t-adaptive-page>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { reactive, ref } from "vue";
import { parseTime } from "@/utils";
import { meetingRecordSingList } from "@/api/workbench/metting";
const props = withDefaults(defineProps<{ meetingRecordParentId: any }>(), {
  meetingRecordParentId: null
});
const signDialogRef = ref();
const signDialogProps = { footer: false, width: "850px" };

let state = reactive({
  listTypeInfo: {
    departmentList: [],
    signList: [
      { label: "是", value: 1 },
      { label: "否", value: 0 }
    ],
    beLateList: [
      { label: "是", value: 1 },
      { label: "否", value: 0 }
    ]
  }
});
const postState = reactive({
  queryData: {
    staffName: "", // 姓名
    organizeName: "",
    sign: null,
    beLate: null
  },

  table: {
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "staffName", label: "姓名" },
      { prop: "organizeName", label: "部门" },
      {
        prop: "sign",
        label: "是否签到",
        render: (text: any) => {
          return h("span", {}, { default: () => (text === 1 ? "是" : "否") });
        }
      },
      {
        prop: "beLate",
        label: "是否迟到",
        // render: (text: any) => {
        //   return h("span", {}, { default: () => (text === 1 ? "是" : "否") });
        // }
        render: (text: any, row: any) => {
          if (row.sign === 1) {
            return h("span", {}, { default: () => (text === 1 ? "是" : "否") });
          } else {
            return null;
          }
        }
      },
      {
        prop: "signTime",
        label: "签到时间",
        align: "center",
        render: (val: any) => {
          return h("span", {}, { default: () => (val ? parseTime(val, "{y}-{m}-{d} {h}:{i}") : "") });
        }
      }
    ]
  }
});
const opts = ref({
  staffName: {
    placeholder: "请输入姓名",
    comp: "el-input",
    widthSize: 3
  },
  organizeName: {
    placeholder: "请输入部门",
    comp: "el-input"
  },
  sign: {
    comp: "el-select",
    changeEvent: "change",
    placeholder: "是否签到",
    type: "select-arr",
    list: "signList",
    arrLabel: "label",
    arrKey: "value",
    listTypeInfo: state.listTypeInfo
  },
  beLate: {
    comp: "el-select",
    placeholder: "是否迟到",
    changeEvent: "change",
    type: "select-arr",
    list: "beLateList",
    arrLabel: "label",
    arrKey: "value",
    listTypeInfo: state.listTypeInfo
  }
});

// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.queryData = data;
  getRecordSingList();
  // console.log("最终参数", postState.queryData);
};
const getRecordSingList = async () => {
  let postData = {
    ...postState.queryData,
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    ...props
  };
  let data = await meetingRecordSingList(postData);
  if (data.code === 20000) {
    postState.table.total = data.data.totalSize;
    postState.table.data = data.data.array;
  }
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getRecordSingList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getRecordSingList();
};
const openDialog = () => {
  postState.queryData = {
    staffName: "", // 姓名
    organizeName: "",
    sign: null,
    beLate: null
  };
  signDialogRef.value?.openDialog();
  getRecordSingList();
};
onMounted(() => {});
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.t_layout_page .el-table .el-table__cell .cell) {
  text-align: center;
}
.frame_table {
  display: flex;
  flex: 1;
}
:deep(.t-table) {
  max-height: 500px;
  .el-table {
    overflow: scroll;
    flex: 1;
    display: flex;
  }
  .header_title,
  .t_layout_page_item {
    width: 100%;
    margin-left: 0 !important;
  }
  .header_wrap {
    display: flex !important;
    flex-wrap: wrap;
    .el-form {
      grid-template-columns: repeat(5, minmax(0px, 20%)) !important;
    }
    .btn_flex_end {
      grid-area: auto !important;
    }
    .el-form-item__content {
      justify-content: flex-end !important;
    }
  }
  .toolbar_top {
    display: none !important;
  }
}
</style>
