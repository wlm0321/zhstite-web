<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-11 14:59:22
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-12 17:12:46
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\postIdAddDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="postIdDialog" :customClass="'postIdDialog'" @submit="submit" @cancel="cancel">
    <div class="personAddBox flex-box">
      <drogFlex>
        <template #left>
          <div class="personAddorganiza flex-box flex-direction-c">
            <div class="tree_title">组织架构</div>
            <el-input
              :suffix-icon="Search"
              v-model="parentId"
              type="102"
              placeholder="请输入搜索关键词"
              @input="onQueryChanged"
            />
            <frameComponentTree
              :title="title"
              v-model:organizeId="organizeId"
              ref="dialogComTree"
              :width="'212px'"
              class="mt10"
              :defaultProps="defaultProps"
              @staff-list="resetPostList"
              :accessCode="521214"
            >
            </frameComponentTree>
          </div>
        </template>
        <template #right>
          <div class="personAddTable">
            <t-layout-page>
              <t-layout-page-item>
                <t-table
                  :title="tableTitle"
                  ref="selectionTable"
                  :table="table"
                  :columns="table.columns"
                  :isShowPagination="true"
                  @radio-change="radioChange"
                  @size-change="handlesSizeChange"
                  :row-class-name="tableRowClassName"
                  @page-change="handlesCurrentChange"
                  :pagerCount="4"
                >
                  <template #toolbar>
                    <el-input
                      :suffix-icon="Search"
                      v-model="table.queryData.name"
                      placeholder="请输入搜索关键词"
                      @input="searchList"
                    />
                  </template>
                </t-table>
              </t-layout-page-item>
            </t-layout-page>
          </div>
        </template>
      </drogFlex>
    </div>
  </dialogCom>
</template>
<script setup lang="ts">
import drogFlex from "@/components/dragFlex/index.vue";
import frameComponentTree from "@/components/AllTree/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { Search } from "@element-plus/icons-vue";
import { postList } from "@/api/System/station/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const parentId = ref();
const title = ref("");
const organizeId = ref();
const tableTitle = ref("岗位选择");
const radioChangeRow = ref(); //选择的数据
const dialogComTree = ref();
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
let table = reactive({
  total: 0,
  currentPage: 1,
  pageSize: 20,
  queryData: {
    name: ""
  },
  firstColumn: { type: "radio", fixed: true },
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "岗位名称", minWidth: "80" },
    {
      prop: "financial",
      label: "是否财务",
      render: (val: any) => {
        let label;
        switch (val) {
          case 0:
            label = "否";
            break;
          case 1:
            label = "是";
            break;
        }
        return label;
      }
    }
  ]
});
// 获取ref
const selectionTable: any = ref<HTMLElement | null>(null);
const tableRowClassName = (row: any) => {
  if (row.row.id === radioChangeRow.value?.id) {
    return "tableBk";
  } else {
    return "";
  }
};

const postIdDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "岗位", footer: true, width: "740px" };
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
// 选择单选框
const radioChange = (val: any) => {
  radioChangeRow.value = val;
};
//注册emit
const emits = defineEmits(["refresh", "closeDialogVisible"]);
const cancel = () => {
  emits("closeDialogVisible");
};
//提交
const submit = () => {
  if (!radioChangeRow.value) {
    $ElMessage.warning({ message: "请选择岗位" });
  } else {
    emits("refresh", radioChangeRow.value);
    postIdDialog.value!.dialogVisible = false;
  }
};
const resetPostList = (id: any) => {
  table.currentPage = 1;
  getPostList(id);
};
const getPostList = async (id: number) => {
  let postData = {
    organizeId: id,
    ...table.queryData,
    page: table.currentPage,
    size: table.pageSize
  };
  let res = await postList(postData);
  if (res.code === 20000) {
    table.data = res.data.array;
    table.total = res.data.totalSize;
  }
};
const searchList = () => {
  getPostList(organizeId.value);
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  table.pageSize = val;
  getPostList(organizeId.value);
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  table.currentPage = val;
  getPostList(organizeId.value);
};

const openDialog = () => {
  postIdDialog.value?.openDialog();
};
defineExpose({ openDialog });
onMounted(() => {});
watch(
  () => selectionTable.value?.radioVal,
  newVal => {
    radioChangeRow.value = table.data[newVal - 1];
  }
);
</script>
<style lang="scss" scoped>
:deep(.postIdDialog) {
  margin-top: 8vh;

  .personAddBox {
    height: 659px;
    overflow: hidden;
    width: 720px;
    background: #fff;
    border-radius: 6px;

    #silderLeft {
      box-shadow: none;
      padding: 10px;
    }

    .tree_title {
      padding: 0 0 10px 0;
      font-size: 16px;
      font-weight: 700;
      line-height: 35px;
      margin-left: 10px;
      color: var(--el-text-color-primary);
    }

    .personAddorganiza {
      height: 100%;
    }
  }
}

:deep(.personAddTable) {
  width: 100%;
  height: 100%;
  overflow: hidden;

  .t_layout_page_item {
    padding: 0 !important;
    height: 100%;

    .t-table {
      height: 100%;
      display: flex;
      flex-direction: column;
    }
  }
}

:deep(.postIdDialog .el-dialog__body) {
  background: #f9f9f9;
  padding: 10px;
}
</style>
