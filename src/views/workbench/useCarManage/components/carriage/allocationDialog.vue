<template>
  <dialogCom v-bind="DialogProps" :title="props.title" ref="addForm">
    <!-- table -->
    <div class="alloca_dialog">
      <t-layout-page class="flex-table">
        <t-layout-page-item>
          <t-table
            class="table"
            :table="postState.table"
            :columns="postState.table.columns"
            :isShowPagination="false"
            :stripe="true"
          >
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { driverCarList, assignmentCar } from "@/api/workbench/driverManage";
const props = withDefaults(defineProps<{ title: string; currentRow: any }>(), {
  title: "车辆分配",
  currentRow: () => ({})
});
const addForm = ref();
const DialogProps = { footer: false, width: "600px", footerBtnText: "保存" };
// 提交form表单
const emits = defineEmits(["updateData"]);
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
// const submitForm = async () => {
//   if (!allocationId.value) {
//     $ElMessage.warning({ message: "请选择分配车辆" });
//     return;
//   }
//   let postData = {
//     carId: allocationId.value,
//     driverId: props.currentRow.driverId
//   };
//   let res = await assignmentCar(postData);
//   if (res.code === 20000) {
//     $ElMessage.success({ message: "分配成功" });
//     addForm.value.dialogVisible = false;
//     emits("updateData");
//   }
// };
// const cancel = () => {
//   addForm.value.dialogVisible = false;
// };
// let allocationId: any = ref(); // 区分选中/未选中
const edit = async (row: any) => {
  let postData = {
    carId: row.carId,
    driverId: props.currentRow.driverId
  };
  let res = await assignmentCar(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "分配成功" });
    addForm.value.dialogVisible = false;
    emits("updateData");
  }
  // //重置 所有选中的
  // postState.table.data?.forEach((item: any) => {
  //   item.allocationId = null;
  // });
  // allocationId.value = row.carId;
  // row.allocationId = row.carId;
  // postState.table.operator[1].show.val = [allocationId.value];
};
const postState: any = reactive({
  table: {
    // total: 0,
    // currentPage: 1,
    // pageSize: 20,
    formData: {
      carNumber: ""
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "carNumber", label: "车牌号" },
      { prop: "CarTypeIntro", label: "车型" },
      { prop: "CarMarkIntro", label: "类型" }
    ],
    // 操作
    // 100:立即发布,101:已发布,102:待发布,103:待审核,104:审核中,105:草稿,106:已删除,107:待修改
    operator: [
      {
        text: "分配",
        // show: { key: "allocationId", val: [null] },
        fun: edit
      }
      // {
      //   text: "已分配",
      //   show: { key: "allocationId", val: [allocationId.value] },
      //   noshow: [{ key: "allocationId", val: [null] }],
      //   bind: {
      //     style: {
      //       cursor: "not-allowed",
      //       color: "#C0C4CC"
      //     }
      //   }
      //   // fun: edit
      // }
    ],
    operatorConfig: {
      label: "操作",
      width: 80
    }
  }
});
//table
// 选择当前展示的总页码
// const handlesSizeChange = (val: number) => {
//   postState.table.pageSize = val;
//   getDiverCarList();
// };
// // 选择当前页码
// const handlesCurrentChange = (val: number) => {
//   postState.table.currentPage = val;
//   getDiverCarList();
// };
const getDiverCarList = async () => {
  let postData = {
    // page: postState.table.currentPage,
    // size: postState.table.pageSize
  };
  let res: any = await driverCarList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array?.filter((item: any) => !item.driverId);
    // res.data.array?.forEach((item: any) => {
    //   if (allocationId.value === item.carId) {
    //     item.allocationId = item.carId;
    //   } else {
    //     item.allocationId = null;
    //   }
    // });
    // postState.table.data = res.data.array;
    // postState.table.total = res.data?.totalSize;
    // postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
const openDialog = async () => {
  // allocationId.value = null;
  await getDiverCarList();
  addForm.value?.openDialog();
};
onMounted(() => {
  //   getCatList();
});
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.el-table__body-wrapper) {
  max-height: 445px;
  display: flex;
  overflow-y: auto;
}
:deep(.alloca_dialog) {
  max-height: 500px;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  .t_layout_page_item {
    overflow: hidden;
  }
  .t-table {
    overflow: hidden;
    padding-bottom: 10px;
  }
  .el-pagination {
    padding-right: 10px;
  }
  .el-table--fit {
    // overflow: auto;
    display: flex;
  }
}
</style>
