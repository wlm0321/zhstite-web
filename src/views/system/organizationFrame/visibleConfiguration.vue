<template>
  <div class="visibleConfiguration">
    <t-adaptive-page
      class="table"
      row-key="id"
      :opts="opts"
      :table="postState.table"
      :columns="postState.table.columns"
      height="100%"
      @size-change="handlesSizeChange"
      @page-change="handlesCurrentChange"
    >
      <template #toolbar>
        <el-button type="primary" v-if="stringOperator('342081')" @click="addConfiguration" round
          ><el-icon class="mr5"> <CirclePlus /> </el-icon>新增</el-button
        >
      </template>
    </t-adaptive-page>
    <personAddDialog
      :code="446969"
      @staffinfo="staffInfo"
      :treeTitle="'选择配置人员'"
      :personList="personList"
      firstColumnType="radio"
      ref="personAddRef"
    ></personAddDialog>
    <!-- 配置范围 -->
    <visibleConfigRange ref="visibleConfigRangeRef" v-model:staffRow="staffRow" @refresh="refresh"></visibleConfigRange>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { staffVisibleConfigList, staffVisibleConfigAdd, staffVisibleConfigDelete } from "@/api/System/visibleConfiguration";
import { limitsOperator, stringOperator } from "@/utils";
import { cloneDeep } from "lodash";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import visibleConfigRange from "./components/visibleConfigRange.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const opts = computed(() => {
  return {};
});
const visibleConfigRangeRef = ref();
// 删除
const delDialogProps = { footer: true };
const delDialog = ref();
const staffVisibleConfigId = ref();
const deleteConfiguration = async (val: any) => {
  if (val.staffVisibleConfigId) {
    staffVisibleConfigId.value = val.staffVisibleConfigId;
    delDialog.value?.openDialog();
  }
};
const deleteSubmit = async () => {
  let postData = {
    staffVisibleConfigId: staffVisibleConfigId.value
  };
  let res = await staffVisibleConfigDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    staffVisibleConfigId.value = null;
    delDialog.value.dialogVisible = false;
    getStaffVisibleConfig();
  }
};
// 配置可见范围
const staffRow = ref();
const configVisible = (row: any) => {
  staffRow.value = row;
  nextTick(() => {
    visibleConfigRangeRef.value?.openDialog();
  });
};
let operator = [
  {
    code: "747539",
    text: "配置可见范围",
    fun: configVisible
  },
  {
    code: "698294",
    text: "删除",
    fun: deleteConfiguration
  }
];
// frame_table
const postState = reactive({
  queryData: {},
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [{ prop: "staffName", label: "姓名" }],
    operator: [],
    operatorConfig: {
      fixed: "right", // 固定列表右边（left则固定在左边）
      align: "left",
      width: "200",
      label: "操作"
    },
    listTypeInfo: {}
  }
});
// 新增人员配置
const personAddRef = ref();
const personList: any = ref([]);

const addConfiguration = () => {
  personAddRef.value?.openDialog();
};
// 配置成功回调
const refresh = () => {
  visibleConfigRangeRef.value?.closeDialog();
  getStaffVisibleConfig();
};
// 配置人员 单选回显
const staffInfo = async (val: any) => {
  let postData = {
    staffId: val.value[0].staffId
  };
  let res = await staffVisibleConfigAdd(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "新增成功" });
    getStaffVisibleConfig();
  }
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getStaffVisibleConfig();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getStaffVisibleConfig();
};
//init
const getStaffVisibleConfig = async () => {
  let postData = {
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await staffVisibleConfigList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getStaffVisibleConfig();
});
</script>

<style scoped lang="scss">
.visibleConfiguration {
  height: 100%;
  .delText {
    padding: 20px;
  }
}
</style>
