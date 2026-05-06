<template>
  <div class="otherApplications flex-box flex-direction-c" ref="otherApplicationsRef">
    <div class="flex-box flex-between otherApplications_condition">
      <div class="w75Per">
        <t-query-condition
          :formOpts="postState"
          :opts="opts"
          @submit="conditionEnter"
          :isExpansion="true"
          :isShowOpen="false"
          @reset="resetForm"
        >
        </t-query-condition>
      </div>
      <div>
        <!-- <el-button type="" round> 导入 </el-button> -->
        <el-button v-if="stringOperator('328849')" type="primary" round @click="otherApplicationsAdd()">
          <el-icon class="mr5"><CirclePlus /></el-icon>新增
        </el-button>
      </div>
    </div>
    <!-- table -->
    <t-layout-page class="flex-table mt1">
      <t-layout-page-item>
        <t-table
          class="table"
          :table="postState.table"
          :columns="postState.table.columns"
          height="100%"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :stripe="true"
        >
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts">
import { carOtherItem } from "@/api/workbench/useCarManage";
import { parseTime, stringOperator } from "@/utils";
// import { limitsOperator } from "@/utils";
import { ref } from "vue";
import moment from "moment";
import { useRouter } from "vue-router";
const router = useRouter();
const otherApplicationsRef = ref();
// 筛选条件
const opts = computed(() => {
  return {
    carNumber: {
      label: "车牌号",
      placeholder: "请输入车牌号",
      labelWidth: "80px",
      comp: "el-input"
    },
    fromTime: {
      label: "产生时间",
      value: "fromTime",
      type: "date",
      comp: "el-date-picker",
      bind: {
        valueFormat: "x"
      }
    }
  };
});
// const check = (row: any) => {
//   currentRow.value = row;
//   isView.value = false;
//   nextTick(() => {
//     otherDialogRef.value?.openDialog();
//   });
// };
// 查看
const view = (row: any) => {
  router.push({
    path: "/workbench/useCarManage/otherApplicationsAdd",
    query: { carOtherItemId: row.carOtherItemId }
  });
};
// 新增
const otherApplicationsAdd = () => {
  router.push({
    path: "/workbench/useCarManage/otherApplicationsAdd",
    query: {}
  });
};
const postState: any = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      // organizeId: null,
      // carNumber: null,
      // type: null,
      fromTime: null,
      toTime: null
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "carNumber", label: "车牌" },
      { prop: "content", label: "项目内容" },
      { prop: "submitStaffName", label: "发起人" },
      {
        prop: "createTime",
        label: "产生时间",
        render: (createTime: any) => {
          return h("span", {}, { default: () => (createTime ? parseTime(createTime, "{y}-{m}-{d} {h}:{i}") : "") });
        }
      },
      { prop: "expenses", label: "产生费用" }
    ],
    operator: [{ text: "查看", fun: view }],
    operatorConfig: {
      label: "操作",
      width: 120
    },
    listTypeInfo: {
      companyList: []
    }
  }
});

// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = { ...data, toTime: data.fromTime ? moment(data.fromTime).endOf("day").valueOf() : null };
  getList();
};
const getList = async () => {
  let postData = {
    ...postState.table.formData,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await carOtherItem(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
  }
};
const resetForm = () => {
  postState.table.currentPage = 1;
};
//table
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getList();
};
// const getEnums = () => {
//   let enums = [116]; // 枚举数据类型,可用值:116维保类型
//   Object.keys(enums).forEach(async (item: any) => {
//     let res = await enumsList({ enumType: enums[item] });
//     if (enums[item] === 116) {
//       state.listTypeInfo.typeList = res.data.array;
//     }
//   });
// };
onMounted(() => {
  // getEnums();
  getList();
});
onActivated(() => {
  getList();
});
</script>

<style scoped lang="scss">
.otherApplications {
  width: 100%;
  height: 100%;
  :deep(.otherApplications_condition .el-form) {
    .el-form-item__label {
      width: max-content !important;
      padding-left: 0;
    }
  }
  :deep(.flex-table) {
    .header_title,
    .toolbar_top {
      display: none;
    }
  }
}
</style>
