<template>
  <div class="refueling flex-box flex-direction-c" ref="refuelingRef">
    <div class="flex-box flex-between refueling_condition">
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
        <el-dropdown ref="dropdown1" trigger="contextmenu" class="mr10">
          <el-button round class="mr10" @click="showDropDown"> 导入 </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="downTemplate">模板下载</el-dropdown-item>
              <uploadOne :slotName="'trigger'" :validFormat="['xlsx', 'xls']" @change-img-list="importFile">
                <el-dropdown-item>导入文件</el-dropdown-item>
              </uploadOne>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
        <el-button v-if="stringOperator('328839')" type="primary" round @click="refuelingAdd()">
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
import { carRefuelList, carRefuelDel, carRefuelImport } from "@/api/workbench/useCarManage";
import { parseTime, stringOperator } from "@/utils";
import { ElMessageBox } from "element-plus";
import uploadOne from "@/components/uploadOne/index.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
// import { limitsOperator } from "@/utils";
import { ref } from "vue";
import moment from "moment";
import { useRouter } from "vue-router";
const router = useRouter();
const refuelingRef = ref();
// 筛选条件
const opts = computed(() => {
  return {
    date: {
      label: "加油时间",
      value: "date",
      type: "date",
      comp: "el-date-picker",
      bind: {
        type: "daterange",
        rangeSeparator: "-",
        startPlaceholder: "开始日期",
        endPlaceholder: "结束日期",
        valueFormat: "YYYY-MM-DD"
      }
    },
    carNumber: {
      label: "车牌号",
      placeholder: "请输入车牌号",
      labelWidth: "80px",
      comp: "el-input"
    }
  };
});
const dropdown1 = ref();
// 展开导入下拉栏
const showDropDown = () => {
  if (!dropdown1.value) return;
  dropdown1.value.handleOpen();
};
// 下载模板
const downTemplate = () => {
  let url = "https://oss.zhihanyun.com/1726989713363_加油导入表.xlsx";
  const link = document.createElement("a");
  link.href = url;
  let fileName = "";
  link.setAttribute("download", fileName);
  document.body.appendChild(link);
  link.click();
};
// 导入文件
const importFile = async (item: any) => {
  if (item.url) {
    let res = await carRefuelImport({ url: item.url });
    if (res.code === 20000) {
      $ElMessage.success({ message: "导入成功" });
      getList();
    }
  }
};
// 新增
const refuelingAdd = () => {
  router.push({
    path: "/workbench/useCarManage/refuelingAdd"
  });
};
// // 操作-审核
// const check = (row: any) => {
//   router.push({
//     path: "/workbench/useCarManage/refuelingAdd",
//     query: { carRefuelId: row.carRefuelId }
//   });
// };
// 操作-查看
const view = (row: any) => {
  router.push({
    path: "/workbench/useCarManage/refuelingAdd",
    query: { carRefuelId: row.carRefuelId }
  });
};
// 操作-删除
const del = (row: any) => {
  ElMessageBox.confirm("确定删除吗?", "提示", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning"
  }).then(async () => {
    let postData = {
      carRefuelId: row.carRefuelId
    };
    let data = await carRefuelDel(postData);
    if (data.code === 20000) {
      $ElMessage.success({
        message: "删除成功"
      });
      getList();
    }
  });
};
const postState: any = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      refuelTimeFrom: null, //加油时间from
      refuelTimeTo: null // 加油时间to
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "carNumber", label: "车牌" },
      {
        prop: "refuelTime",
        label: "交易时间",
        render: (refuelTime: any) => {
          return h("span", {}, { default: () => (refuelTime ? parseTime(refuelTime, "{y}-{m}-{d}") : "") });
        }
      },
      { prop: "cardNumber", label: "卡号" },
      { prop: "expenses", label: "金额(元)" },
      { prop: "refuelAddress", label: "地点" },
      { prop: "oilNumber", label: "油号" },
      { prop: "unitPrice", label: "单价(元)" }
    ],
    // 操作
    operator: [
      // 0911 去除审核
      // { code: "328738", text: "审核", fun: check, show: { key: "status", val: [101] } },
      { text: "查看", fun: view },
      { text: "删除", fun: del }
    ],
    operatorConfig: {
      width: 120
    }
  }
});

// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = {
    ...data,
    refuelTimeFrom: data.date ? moment(data.date[0]).startOf("day").valueOf() : null,
    refuelTimeTo: data.date ? moment(data.date[1]).endOf("day").valueOf() : null
  };
  getList();
};
const getList = async () => {
  let postData = {
    ...postState.table.formData,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await carRefuelList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
  }
};
const resetForm = () => {
  postState.table.currentPage = 1;
  postState.table.formData.refuelTimeFrom = null;
  postState.table.formData.refuelTimeTo = null;
  getList();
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
onMounted(() => {
  getList();
});
onActivated(() => {
  getList();
});
</script>

<style scoped lang="scss">
:deep(.t-query-condition.el-form) {
  display: flex !important;
}
:deep(.t-query-condition.el-form .el-date-editor) {
  width: 240px !important;
}
.refueling {
  width: 100%;
  height: 100%;
  :deep(.refueling_condition .el-form) {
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
