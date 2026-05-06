<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 18:43:01
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2023-11-07 09:45:55
 * @Description: 
 * @FilePath: /ztportal-web/src/views/workbench/groupInformation/components/personAddDialog.vue
 * 
-->
<template>
  <div class="personAddDialog">
    <dialogCom v-bind="DialogProps" ref="personDialog" :width="'1000px'" :top="'30px'" :customClass="'personAddDialog'">
      <div class="personAddBox flex-box">
        <div class="personAddorganiza">
          <div class="title mb14">组织架构</div>
          <el-input :suffix-icon="Search" v-model="parentId" placeholder="请输入搜索关键词" @input="onQueryChanged" />
          <frameComponentTree
            :title="title"
            v-model:organizeId="organizeId"
            ref="dialogComTree"
            :width="'212px'"
            :defaultProps="defaultProps"
            :height="475"
            @staff-list="resetStaffList"
          >
          </frameComponentTree>
        </div>
        <div class="personAddTable">
          <t-layout-page>
            <t-layout-page-item>
              <t-table
                :title="tableTitle"
                ref="selectionTable"
                :table="table"
                :columns="table.columns"
                row-key="staffId"
                :isShowPagination="true"
                @size-change="handlesSizeChange"
                @page-change="handlesCurrentChange"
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
        <div class="personSelect">
          <div class="title">已选择</div>
          <div class="select-con mt13">
            <el-tag class="mb6" v-for="(tag, index) in showSelect" :key="tag.staffId" closable @close="tagClose(index)">
              {{ tag.name }}
            </el-tag>
          </div>
          <el-button @click="clearSelect">清空</el-button>
          <!-- {{ showSelect.map((v: any) => v.name).toString() }} -->
        </div>
      </div>
      <div class="flex-box flex-ver mt10">
        <el-button type="primary" @click="save">保存</el-button>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { nextTick, ref } from "vue";
import frameComponentTree from "@/components/AllTree/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { Search } from "@element-plus/icons-vue";
const parentId = ref();
const title = ref("");
const organizeId = ref();
const tableTitle = ref("人员选择");
const dialogComTree = ref();
const defaultProps = {
  children: "childrens",
  label: "name"
};
interface personFrom {
  personList?: [];
}
const props = withDefaults(defineProps<personFrom>(), {
  personList: () => []
});
watch(
  () => props.personList,
  newValue => {
    showSelect.value = newValue;
  }
);
const emits = defineEmits(["staffinfo"]);
const choose = (val: any) => {
  let arr: any = [
    {
      firstLevelApprovalName: val.name,
      firstLevelApprovalId: val.staffId,
      firstLevelApprovalPostName: val.postName,
      firstLevelApprovalAvatar: val?.avatar
    }
  ];
  showSelect.value = arr;
};
let table = reactive({
  total: 0,
  currentPage: 1,
  pageSize: 10,
  queryData: {
    name: ""
  },
  data: [],
  // 表头数据
  columns: [
    { prop: "name", label: "姓名", minWidth: "80" },
    { prop: "companyName", label: "单位" },
    { prop: "organizeName", label: "部门" }
  ],
  operator: [
    {
      text: "选择",
      fun: choose
    }
  ]
});
// 多选
export interface shows {
  name: string;
  staffId: number;
}
const showSelect = ref<shows[]>([]);
const selectionTable = ref();
const tagClose = (index: number) => {
  let ids = table.data.map((v: any) => v.staffId);
  if (ids.includes(showSelect.value[index].staffId)) {
    let rows = table.data.find((vs: any) => vs.staffId === showSelect.value[index].staffId);
    selectionTable.value.toggleRowSelection(rows, false);
  }
  showSelect.value.splice(index, 1);
};
const clearSelect = () => {
  showSelect.value = [];
  selectionTable.value.clearSelection();
};
const save = () => {
  emits("staffinfo", showSelect);
  personDialog.value!.dialogVisible = false;
};
const resetStaffList = () => {
  table.pageSize = 10;
  getStaffList(organizeId.value);
};
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  table.pageSize = val;
  getStaffList(organizeId.value);
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  table.currentPage = val;
  getStaffList(organizeId.value);
};
const { proxy } = getCurrentInstance() as any;
const searchList = () => {
  console.log(table.queryData);
  getStaffList(organizeId.value);
};
const getStaffList = async (id: number) => {
  let postData = {
    organizeId: id,
    ...table.queryData,
    page: table.currentPage,
    size: table.pageSize
  };
  console.log(postData, "postData");
  let res = await proxy.$api.staffList(postData);
  if (res.code === 20000) {
    table.data = res.data.array;
    // selectList.value = [];
    table.total = res.data.totalSize;
    // 回显
    nextTick(() => {
      table.data.map((v: any) => {
        showSelect.value.map((vv: any) => {
          if (v.staffId === vv.staffId) {
            selectionTable.value.toggleRowSelection(v, true);
          }
        });
      });
    });
  }
};
const personDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "组织负责人", footer: false, width: "750px" };
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
const openDialog = () => {
  personDialog.value?.openDialog();
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.personAddDialog,
.personAddBox {
  width: 100%;
  .personAddorganiza {
    width: 300px;
    height: 100%;
    background: #fff;
    box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
    border-radius: 8px;
    border: 1px solid #e5e5e5;
    padding: 16px 12px 0px 12px;
    .title {
      font-size: 14px;
      font-weight: 600;
      color: #333;
    }
  }
  .personAddTable {
    width: 100%;
    background: #fff;
    box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
    border-radius: 8px;
    border: 1px solid #e5e5e5;
    margin-left: 10px;
    overflow: hidden;
  }
  .personSelect {
    width: 130px;
    background: #fff;
    box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
    border-radius: 8px;
    border: 1px solid #e5e5e5;
    margin-left: 10px;
    padding: 16px 10px 0px 10px;
    .title {
      font-size: 14px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
    }
    .select-con {
      height: 500px;
      overflow-y: auto;
      margin-bottom: 8px;
    }
  }
}
.personAddBox {
  padding: 10px;
  overflow: hidden;
}
:deep(.personAddDialog .el-dialog__body) {
  min-height: 650px;
  padding: 6px;
  background: #f9f9f9;
}
</style>
