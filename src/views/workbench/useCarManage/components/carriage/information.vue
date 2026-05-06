<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-28 11:04:03
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-29 09:52:28
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\useCarManage\components\carriage\information.vue
 * 
-->
<template>
  <div class="information flex-box flex-direction-c" ref="informationRef">
    <div class="flex-box flex-between information_condition">
      <div class="w80Per">
        <t-query-condition
          :opts="opts"
          @submit="conditionEnter"
          :isExpansion="true"
          :isShowOpen="false"
          @reset="resetForm"
        ></t-query-condition>
      </div>
      <div>
        <el-button type="primary" round @click="addVehicle()" v-if="stringOperator('328531')"
          ><el-icon class="mr5"><CirclePlus /></el-icon>新增车辆</el-button
        >
      </div>
    </div>
    <!-- table -->
    <t-layout-page class="flex-table">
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
          <template #specialCarStaffName="{ scope }">
            <div>{{ scope.row.mark === 101 ? "" : scope.row.specialCarStaffName }}</div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <!-- 新增车辆 -->
    <addVehicleCom
      ref="addVehicleRef"
      :title="addVehicleComTitle"
      @update-data="getCatList"
      :currentRow="currentRow"
    ></addVehicleCom>
    <dialogCom class="statusDialog" v-bind="reasonProps" ref="statusRef" @submit="statusSubmitForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="statusTFormDemo" v-model="statusFormOpts.ref" :formOpts="statusFormOpts" :labelWidth="'110px'">
            <template #nowStatus>
              <div>
                <span v-if="nowStatus === 101" style="color: #65c06f">空闲</span>
                <span v-else-if="nowStatus === 105" style="color: #5c8ff8">已出车</span>
                <span v-else-if="nowStatus === 109" style="color: #f6903e">不可用</span>
              </div>
            </template>
            <template #changeTo>
              <el-radio-group v-model="statusFormOpts.formData.status" class="radioGroup flex-box w100Per">
                <el-radio v-if="nowStatus !== 101" :value="101"><span style="color: #65c06f">空闲</span></el-radio>
                <el-radio v-if="nowStatus !== 105" :value="105"><span style="color: #5c8ff8">已出车</span></el-radio>
                <el-radio v-if="nowStatus !== 109" :value="109"><span style="color: #f6903e">不可用</span></el-radio>
              </el-radio-group>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
  </div>
</template>

<script setup lang="tsx">
import { ref } from "vue";
import { stringOperator } from "@/utils";
import dialogCom from "@/components/dialog/index.vue";
import { carList, carEdit } from "@/api/workbench/useCarManage";
import { cloneDeep } from "lodash";
import { limitsOperator } from "@/utils";
import addVehicleCom from "./addVehicle.vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const informationRef = ref();
// 筛选条件
const opts = computed(() => {
  return {
    carNumber: {
      label: "车牌号",
      value: "carNumber",
      placeholder: "请输入车牌号",
      comp: "el-input"
    }
  };
});
let currentRow: any = ref();
const edit = (row: any) => {
  addVehicleComTitle.value = "编辑车辆信息";
  currentRow.value = row;
  nextTick(() => {
    addVehicleRef.value?.openDialog();
  });
};
const nowStatus = ref();
const changStatus = (row: any) => {
  statusFormOpts.formData = [];
  nowStatus.value = row.status;
  statusFormOpts.formData.carId = row.carId;
  nextTick(() => {
    statusRef.value?.openDialog();
  });
};
const postState = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      carNumber: ""
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "carNumber", label: "车牌", bind: { fontWeight: 600 } },
      { prop: "CarTypeIntro", label: "车型" },
      { prop: "carseries", label: "车系" },
      { prop: "CarColorIntro", label: "颜色" },
      { prop: "CarMarkIntro", label: "类型" },
      { prop: "specialCarStaffName", label: "高管", slotName: "specialCarStaffName" },
      {
        prop: "status",
        label: "状态",
        render: (status: any) => {
          return h(
            "span",
            { style: { color: status === 101 ? "#65C06F" : status === 105 ? "#5C8FF8" : "#F6903E" } },
            { default: () => (status === 101 ? "空闲" : status === 105 ? "已出车" : "不可用") }
          );
        }
      }
    ],
    // 操作
    // 100:立即发布,101:已发布,102:待发布,103:待审核,104:审核中,105:草稿,106:已删除,107:待修改
    operator: [],
    operatorConfig: {
      label: "操作",
      width: 180
    }
  }
});
let operator = [
  {
    code: "328532",
    text: "编辑",
    fun: edit
  },
  {
    code: "328532",
    text: "修改状态",
    fun: changStatus
  }
  // 删除code328533
];
// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = { ...data };
  getCatList();
};
const resetForm = () => {
  postState.table.currentPage = 1;
  getCatList();
};
const addVehicleRef = ref();
const addVehicleComTitle = ref("");
const addVehicle = () => {
  addVehicleComTitle.value = "新增车辆";
  nextTick(() => {
    addVehicleRef.value?.openDialog();
  });
};

// 提交退回原因表单
const statusSubmitForm = async () => {
  statusFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = {
      ...statusFormOpts.formData
    };
    if (!params.status) {
      params.status = nowStatus.value;
    }
    let res = await carEdit(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "修改成功" });
      statusRef.value.dialogVisible = false;
      getCatList();
    }
  });
};
const statusRef = ref();
const reasonProps = ref({ title: "车辆状态", footer: true, width: "400px", footerBtnText: "保存" });
const statusTFormDemo: any = ref<HTMLElement | null>(null);
const statusFormOpts: any = reactive({
  ref: null,
  formData: {
    carId: null,
    status: null
  },
  fieldList: [
    {
      label: "当前状态",
      widthSize: 1,
      slotName: "nowStatus"
    },
    {
      label: "修改为",
      widthSize: 1,
      slotName: "changeTo"
    }
  ],
  rules: {
    // notPassReason: [{ required: true, message: "请输入原因", trigger: "blur" }]
  }
});

//table
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getCatList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getCatList();
};
const getCatList = async () => {
  let postData = {
    ...postState.table.formData,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await carList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getCatList();
});
</script>

<style scoped lang="scss">
.information {
  width: 100%;
  height: 100%;
  :deep(.information_condition .el-form) {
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
  .statusDialog {
    :deep(.t_layout_page) {
      .el-form-item__label {
        width: 80px !important;
      }
    }
  }
}
</style>
