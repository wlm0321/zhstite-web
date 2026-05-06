<template>
  <div>
    <dialogCom
      v-bind="DialogProps"
      ref="noCheckedDialog"
      :width="'600px'"
      :top="'30px'"
      @submit="submitForm"
      @cancel="cancel"
      :customClass="'noCheckedDialog'"
    >
      <div class="noCheckBox flex-box">
        <div class="personAddTable">
          <t-layout-page>
            <t-layout-page-item>
              <t-table
                ref="selectionTable"
                @selection-change="handleSelectionChange"
                :table="table"
                :columns="table.columns"
                row-key="staffId"
                :isShowPagination="false"
              >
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
          <div class="text-center">
            <el-button @click="clearSelect">清空</el-button>
          </div>
        </div>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
// const { proxy } = getCurrentInstance() as any;
// const $ElMessage = proxy.$ElMessage;
import dialogCom from "@/components/dialog/index.vue";
const DialogProps = { title: "无需考勤人员设置", footer: true };

interface personFrom {
  unStaffIdList?: [];
  unStaffs?: [];
}
const props = withDefaults(defineProps<Partial<personFrom>>(), {
  unStaffIdList: () => [],
  unStaffs: () => []
});

const noCheckedDialog = ref();
const openDialog = () => {
  noCheckedDialog.value?.openDialog();
  nextTick(() => {
    selectionTable.value.clearSelection();
    props.unStaffIdList.forEach((item: any) => {
      let rows = props.unStaffs?.filter((v: any) => v === item.staffId);
      if (rows.length) {
        selectionTable.value.toggleRowSelection(item, true);
      }
    });
  });
};

watch(
  () => props.unStaffIdList,
  newValue => {
    table.data = newValue;
  }
);
let table = reactive({
  autoSetRest: false,
  firstColumn: { type: "selection", fixed: true },
  data: [],
  // 表头数据
  columns: [{ prop: "name", label: "姓名" }]
});
const handleSelectionChange = (val: any) => {
  showSelect.value = val;
};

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
};
const clearSelect = () => {
  showSelect.value = [];
  selectionTable.value.clearSelection();
};

const emits = defineEmits(["nocheckinfo"]);
const submitForm = () => {
  emits("nocheckinfo", showSelect.value);
  noCheckedDialog.value!.dialogVisible = false;
};
const cancel = () => {
  showSelect.value = [];
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.noCheckedDialog) {
  .noCheckBox {
    height: 630px;
    overflow: hidden;
    width: 100%;
    border-radius: 6px;

    .personSelect {
      width: 120px;
      background: #fff;
      box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
      border-radius: 8px;
      border: 1px solid #e5e5e5;
      margin-left: 10px;
      padding: 16px 5px 10px 5px;
      display: flex;
      flex-direction: column;
      justify-content: space-between;
      align-items: center;
      .title {
        font-size: 14px;
        font-family: PingFangSC-Semibold, PingFang SC;
        font-weight: 600;
        color: #333333;
      }
      .select-con {
        width: 100%;
        height: 100%;
        overflow-y: auto;
        margin-bottom: 8px;
      }
    }
  }
}
:deep(.personAddTable) {
  flex: 1;
  height: 100%;
  border-radius: 6px;
  border: 1px solid #e5e5e5;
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
</style>
