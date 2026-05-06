<template>
  <div class="vehicle flex-box flex-direction-c">
    <div class="content-box flex-box flex-direction-c flex1 mt10">
      <t-adaptive-page
        :opts="opts"
        class="table"
        row-key="id"
        :table="postState.table"
        :columns="postState.table.columns"
        @size-change="handlesSizeChange"
        @page-change="handlesCurrentChange"
        height="100%"
      >
        <template #title>
          <div class="flex-box">
            <t-query-condition :opts="opts" :isShowOpen="false" @submit="search" @reset="resetForm">
              <template #toTimeFormTime>
                <el-date-picker
                  v-model="postState.searchParams.date"
                  value-format="YYYY-MM-DD"
                  type="date"
                  style="width: 200px"
                  placeholder="请选择用车时间"
                ></el-date-picker>
              </template>
              <template #staffName>
                <el-input v-model="postState.searchParams.staffName" style="width: 200px" placeholder="请输入申请人"></el-input>
              </template>
              <template #typeOpt>
                <el-select v-model="postState.searchParams.type" placeholder="请选择类型" style="width: 120px">
                  <el-option v-for="item in optsType" :key="item.value" :label="item.label" :value="item.value" />
                </el-select>
              </template>
              <template #statusOpt>
                <el-select v-model="postState.searchParams.status" placeholder="请选择状态" style="width: 120px">
                  <el-option v-for="item in optsStatus" :key="item.value" :label="item.label" :value="item.value" />
                </el-select>
              </template>
              <template #companyId>
                <el-select v-model="postState.searchParams.companyId" placeholder="请选择所属组织" style="width: 160px">
                  <el-option
                    v-for="(item, index) in companyList"
                    :key="item.name + index"
                    :label="item.shortName"
                    :value="item.organizeId"
                  />
                </el-select>
              </template>
            </t-query-condition>
          </div>
        </template>
        <template #toolbar>
          <el-switch v-model="onlyApproval" class="mr10" active-text="只看审批" @change="switchChange" />
          <el-button v-if="stringOperator('328329')" class="add" @click="addUseCar">
            <el-icon style="color: #fff"><CirclePlus /></el-icon>
            <span>新增派车</span>
          </el-button>
        </template>
        <template #carNumber="{ scope }">
          {{ scope.row.detailVos?.map((item: any) => `${item.carNumber} ${item.driverStaffName}`).join("、") }}
        </template>
        <template #time="{ scope }"> {{ parseTime(scope.row.useCarTime, "{y}-{m}-{d} {h}:{i}") }} </template>
        <template #dispatchType="{ scope }">
          <div v-if="scope.row.type === 101">审批派车</div>
          <div v-else-if="scope.row.type === 102">直接派车</div>
        </template>
        <template #isAlternate="{ scope }">
          <div v-if="scope.row.isAlternate === 1">是</div>
          <div v-else>否</div>
        </template>
        <template #status="{ scope }">
          <div v-if="scope.row.status === 101">待审批</div>
          <div v-else-if="scope.row.status === 102">申请撤回</div>
          <div v-else-if="scope.row.status === 103">申请失败</div>
          <div v-else-if="scope.row.status === 104">待确认</div>
          <div v-else-if="scope.row.status === 105">待开始</div>
          <!-- <div v-else-if="scope.row.status === 106">任务中</div> -->
          <div v-else-if="scope.row.status === 107">已完成</div>
          <!-- <div v-else-if="scope.row.status === 108">任务终止</div> -->
          <div v-else-if="scope.row.status === 109">任务撤销</div>
        </template>
      </t-adaptive-page>
    </div>
    <!-- 新增派车、审批派车 -->
    <dialogCom v-bind="DialogProps" ref="applyUseCarRef" @submit="submitForm" @cancel="cancel" @nopass="nopass">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'">
            <template #staffName>
              <div v-if="formOpts.formData.isAlternate === false">
                <el-input
                  v-if="DialogProps.title !== '审批派车'"
                  v-model="formOpts.formData.staffName"
                  style="width: 264px"
                  placeholder="请选择用车人"
                  readonly
                  @click="personDialogOpen()"
                ></el-input>
                <span v-else>{{ formOpts.formData.staffName }}</span>
              </div>
              <div v-else>
                <el-input
                  v-if="DialogProps.title !== '审批派车'"
                  v-model="formOpts.formData.staffName"
                  style="width: 264px"
                  placeholder="请输入用车人"
                ></el-input>
                <span v-else>{{ formOpts.formData.staffName }}</span>
              </div>
            </template>
            <template #isAlternate>
              <el-radio-group v-model="formOpts.formData.isAlternate" @change="isAlternateChange" class="ml-4">
                <el-radio :value="true" size="large">是</el-radio>
                <el-radio :value="false" size="large">否</el-radio>
              </el-radio-group>
            </template>
            <template v-if="formOpts.formData.isAlternate" #staffPhone>
              <el-input v-model="formOpts.formData.staffPhone" placeholder="请输入联系方式"></el-input>
            </template>
            <!-- 用车日期 -->
            <template #useCarTime>
              <div class="flex-box">
                <el-date-picker
                  v-model="formOpts.formData.useCarTimeDate"
                  type="date"
                  placeholder="选择用车日期"
                  format="YYYY/MM/DD"
                  value-format="x"
                  @change="timeChange"
                />
                <el-time-picker
                  v-model="formOpts.formData.useCarTimeHM"
                  class="ml10"
                  format="HH:mm"
                  value-format="HH:mm"
                  placeholder="选择用车时间"
                  @change="timeChange"
                />
              </div>
            </template>
            <!-- 返程日期 -->
            <template #returnTime>
              <div class="flex-box">
                <el-date-picker
                  v-model="formOpts.formData.returnTimeDate"
                  type="date"
                  placeholder="选择返程日期"
                  format="YYYY/MM/DD"
                  value-format="x"
                  @change="timeChange"
                />
                <el-time-picker
                  v-model="formOpts.formData.returnTimeHM"
                  class="ml10"
                  format="HH:mm"
                  value-format="HH:mm"
                  placeholder="选择返程时间"
                  @change="timeChange"
                />
              </div>
            </template>
            <!-- 请输入乘车人数 -->
            <template #amount>
              <el-input v-model="formOpts.formData.amount" placeholder="请输入乘车人数" @input="filterNum" clearable>
                <template #suffix>
                  <span>人</span>
                </template></el-input
              >
            </template>
            <template #detailForms>
              <div class="detailForms flex-box flex-direction-c">
                <t-table
                  class="carTable"
                  :table="state.table"
                  :columns="state.table.columns"
                  :isShowPagination="false"
                  :listTypeInfo="state.listTypeInfo"
                >
                  <template #tableCar="{ scope }">
                    <div class="flex-box">
                      <el-select v-model="scope.row.carId" @change="carChange(scope)">
                        <el-option
                          v-for="(item, index) in state.listTypeInfo.useCarList"
                          :key="scope.$index + index"
                          :label="item.carNumber + ' ' + item.CarTypeIntro"
                          :value="item.carId"
                          :disabled="carDisabled(state.table.data, item)"
                        ></el-option>
                      </el-select>
                    </div>
                  </template>
                  <template #tableDriver="{ scope }">
                    <div class="flex-box">
                      <el-select v-model="scope.row.driverId">
                        <el-option
                          v-for="(item, index) in state.listTypeInfo.driverList"
                          :key="scope.$index + index"
                          :label="item.staffName"
                          :value="item.driverId"
                          :disabled="driverDisabled(state.table.data, item)"
                        ></el-option>
                      </el-select>
                    </div>
                  </template>
                </t-table>
                <div @click="addDetailForms" class="addDetailForms mt10 flex-box flex-ver-v">
                  <el-icon style="color: #406fcb"><CirclePlus /></el-icon>
                  <span class="ml9">添加车辆</span>
                </div>
              </div>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <!-- 申请退回 -->
    <dialogCom v-bind="reasonProps" ref="reasonRef" @submit="reasonSubmitForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="reasonTFormDemo" v-model="reasonFormOpts.ref" :formOpts="reasonFormOpts" :labelWidth="'110px'"> </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <personAddDialog
      :code="328328"
      @staffinfo="staffInfo"
      :treeTitle="'选择用车人'"
      :personList="personList"
      :firstColumnType="firstColumnType"
      ref="personAddRef"
    ></personAddDialog>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>
<script setup lang="ts">
import moment from "moment";
import dialogCom from "@/components/dialog/index.vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import { cloneDeep } from "lodash";
import { deepClone, parseTime, stringOperator, limitsOperator } from "@/utils";
import {
  myCompanyList,
  dispatchCarList,
  dispatchDialogCarList,
  dispatchDialogDriverList,
  dispatchCarAdd,
  dispatchCarEdit,
  dispatchCarDel,
  dispatchCarTaskRecession,
  dispatchCarInfo,
  dispatchCarApproval
} from "@/api/workbench/useCarManage";
import { useRouter } from "vue-router";
const router = useRouter();
const route = useRoute();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const routePath = ref();
routePath.value = route.path.split("/");

const applyUseCarRef = ref();
const reasonRef = ref();
const DialogProps = ref({ title: "新增派车", footer: true, width: "800px", footerBtnText: "提交", cancelBtn: "取消" });
const reasonProps = ref({ title: "退回原因", footer: true, width: "800px", footerBtnText: "提交" });

// 只看审批开关状态
const onlyApproval = ref(false);
// 只看审批开关change触发
const switchChange = (item: any) => {
  if (item) {
    postState.searchParams.status = 101;
  } else {
    postState.searchParams.status = null;
  }
  getList();
};

const isAlternateChange = () => {
  if (formOpts.formData.dispatchCarId) {
  } else {
    formOpts.formData.staffName = null;
  }
  formOpts.fieldList[2].isHideItem = formOpts.formData.isAlternate ? false : true;
};
const addUseCar = () => {
  TFormDemo.value?.clearValidate();
  DialogProps.value.title = "新增派车";
  DialogProps.value.cancelBtn = "取消";
  formOpts.formData = {
    staffName: null, // 申请人
    staffPhone: null, //联系方式
    staffId: null,
    isAlternate: false,
    amount: null, // 乘车人数
    origination: null, // 始发地
    destination: null, // 目的地
    useCarTime: null, // 用车日期
    useCarTimeDate: null,
    useCarTimeHM: null,
    returnTime: null, // 返程日期
    returnTimeDate: null,
    returnTimeHM: null,
    remark: null, // 用车事由及其他需求
    detailForms: [
      {
        carId: null,
        driverId: null
      }
    ]
  };
  state.table.data = [];
  isAlternateChange();
  applyUseCarRef.value?.openDialog();
};
// 提交dialog表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    formOpts.formData.detailForms = state.table.data;
    // 至少一辆车
    if (formOpts.formData.detailForms.length === 0) {
      $ElMessage.warning({ message: "请至少添加一辆车辆" });
      return;
    }
    // 每条都要有车和司机
    const carValidate = formOpts.formData.detailForms.some((item: any) => !item.carId || !item.driverId);
    if (carValidate) {
      $ElMessage.warning({ message: "请为每条派车数据选择车辆和司机" });
      return;
    }
    let params = deepClone(formOpts.formData);
    if (DialogProps.value.title === "审批派车") {
      params.approvalStatus = 101;
      let res = await dispatchCarApproval(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "审批成功" });
        applyUseCarRef.value.dialogVisible = false;
        DialogProps.value.title = "申请派车";
        getList();
      }
    } else {
      if (formOpts.formData.isEdit === true) {
        let res = await dispatchCarEdit(params);
        if (res.code === 20000) {
          $ElMessage.success({ message: "编辑成功" });
          applyUseCarRef.value.dialogVisible = false;
          formOpts.formData.isEdit = null;
          getList();
        }
      } else {
        let res = await dispatchCarAdd(params);
        if (res.code === 20000) {
          $ElMessage.success({ message: "添加成功" });
          applyUseCarRef.value.dialogVisible = false;
          getList();
        }
      }
    }
  });
};
// 提交退回原因表单
const reasonSubmitForm = async () => {
  reasonFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = {
      approvalStatus: 102,
      dispatchCarId: formOpts.formData.dispatchCarId,
      notPassReason: reasonFormOpts.formData.notPassReason
    };
    let res = await dispatchCarApproval(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "提交成功" });
      reasonRef.value.dialogVisible = false;
      applyUseCarRef.value.dialogVisible = false;
      getList();
    }
  });
};
const cancel = () => {
  applyUseCarRef.value.dialogVisible = false;
};
const nopass = () => {
  reasonTFormDemo.value?.clearValidate();
  reasonRef.value.dialogVisible = true;
};
const filterNum = (e: any) => {
  let value = e.replace(/[^\d]/g, ""); // 只能输入数字
  value = value.replace(/^0+(\d)/, "$1"); // 第一位0开头 0后面为数字 取后面的数字
  formOpts.formData.amount = value;
};
// 用车人单选回显
const staffInfo = (val: any) => {
  formOpts.formData.staffName = val.value.map((v: any) => v.name).toString();
  formOpts.formData.staffId = val.value.map((v: any) => v.staffId).toString();
};
const personAddRef = ref();
const personList: any = ref([]);
const firstColumnType = ref(); // 单选多选
const personDialogOpen = () => {
  personList.value = [];
  firstColumnType.value = "radio";
  let arr: any = [];
  arr.push({
    name: formOpts.formData.staffName,
    staffId: formOpts.formData.StaffId
  });
  personList.value = arr;
  personAddRef.value?.openDialog();
};

const TFormDemo: any = ref<HTMLElement | null>(null);
const reasonTFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    staffName: null, // 申请人
    staffPhone: null, // 联系方式
    staffId: null,
    isAlternate: false,
    amount: null, // 乘车人数
    origination: null, // 始发地
    destination: null, // 目的地
    useCarTime: null, // 用车日期
    useCarTimeDate: null,
    useCarTimeHM: null,
    returnTime: null, // 返程日期
    returnTimeDate: null,
    returnTimeHM: null,
    remark: null, // 用车事由及其他需求
    detailForms: [
      {
        carId: null,
        driverId: null
      }
    ]

    // isEdit: null,
    // companyId: null, // 所属组织
  },
  fieldList: [
    {
      label: "是否后补",
      value: "isAlternate",
      widthSize: 1,
      slotName: "isAlternate"
    },
    {
      label: "用车人",
      value: "staffName",
      slotName: "staffName"
    },
    {
      label: "联系方式",
      value: "staffPhone",
      slotName: "staffPhone"
    },
    {
      label: "乘车人数",
      value: "amount",
      slotName: "amount"
    },
    {
      label: "始发地",
      value: "origination",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 20 }
    },
    {
      label: "目的地",
      value: "destination",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 20 }
    },
    {
      label: "用车日期",
      value: "useCarTime",
      slotName: "useCarTime"
    },
    {
      label: "返程日期",
      value: "returnTime",
      slotName: "returnTime"
    },
    {
      label: "用车事由及其他需求",
      value: "remark",
      type: "textarea",
      comp: "el-input",
      placeholder: "请输入用车事由及其他需求",
      widthSize: 1,
      bind: { maxlength: 100 }
    },
    {
      label: "派车",
      value: "detailForms",
      slotName: "detailForms",
      widthSize: 1
    }
  ],
  rules: {
    staffName: [{ required: true, message: "请选择用车人", trigger: "change" }],
    origination: [{ required: true, message: "请输入始发地", trigger: "blur" }],
    destination: [{ required: true, message: "请输入目的地", trigger: "blur" }],
    useCarTime: [{ required: true, message: "请选择用车日期", trigger: "change" }],
    // returnTime: [{ required: true, message: "请选择返程日期", trigger: "change" }],
    amount: [{ required: true, message: "请输入乘车人数", trigger: "blur" }],
    remark: [{ required: true, message: "请输入用车事由及其他需求", trigger: "blur" }]
    // detailForms: [{ required: true, message: "请选择用车", trigger: "change" }]
  }
});
const reasonFormOpts: any = reactive({
  ref: null,
  formData: {
    notPassReason: null // 原因
  },
  fieldList: [
    {
      label: "原因",
      value: "notPassReason",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: { maxlength: 100 }
    }
  ],
  rules: {
    notPassReason: [{ required: true, message: "请输入原因", trigger: "blur" }]
  }
});
const timeChange = () => {
  let params: any = deepClone({
    useDate: formOpts.formData.useCarTimeDate,
    useHM: formOpts.formData.useCarTimeHM,
    returnDate: formOpts.formData.returnTimeDate,
    returnHM: formOpts.formData.returnTimeHM
  });
  if (params.useDate && params.useHM) {
    let useDate = parseTime(new Date(params.useDate).getTime(), "{y}-{m}-{d}");
    formOpts.formData.useCarTime = Date.parse(`${useDate} ${params.useHM}`);
  }
  if (params.returnDate && params.returnHM) {
    let returnDate = parseTime(new Date(params.returnDate).getTime(), "{y}-{m}-{d}");
    formOpts.formData.returnTime = Date.parse(`${returnDate} ${params.returnHM}`);
  }
  // 0719 去除时间限制
  // if (formOpts.formData.useCarTime) {
  //   if (Date.now() > formOpts.formData.useCarTime) {
  //     formOpts.formData.useCarTimeHM = null;
  //     formOpts.formData.useCarTime = null;
  //     $ElMessage.error({ message: "用车时间已过" });
  //     return;
  //   }
  // }
  // if (formOpts.formData.useCarTime && formOpts.formData.returnTime) {
  //   if (formOpts.formData.useCarTime > formOpts.formData.returnTime) {
  //     formOpts.formData.returnTimeHM = null;
  //     formOpts.formData.returnTime = null;
  //     $ElMessage.error({ message: "返程时间不能早于用车时间" });
  //     return;
  //   }
  // }
};
// 删除行
const editDel = (item: any, index: any, row: any) => {
  row.splice(index, 1);
};
// 添加行
const addDetailForms = () => {
  state.table.data.push({
    carId: null,
    driverId: null
  });
};

const carChange = (scope: any) => {
  const selectedCarId = scope.row?.carId;
  const selectedCar = state.listTypeInfo.useCarList.find((item: any) => item.carId === selectedCarId);
  scope.row.driverId = selectedCar.driverId;
  scope.row.driverStaffName = selectedCar?.driverStaffName;
};
let state: any = reactive({
  table: {
    data: [],
    columns: [
      {
        prop: "carId",
        label: "车辆",
        minWidth: "160",
        canEdit: true,
        configEdit: {
          type: "el-select",
          editComponent: "el-select",
          editSlotName: "tableCar"
        }
      },
      {
        prop: "driverId",
        label: "司机",
        minWidth: "120",
        canEdit: true,
        configEdit: {
          type: "el-select",
          editComponent: "el-select",
          editSlotName: "tableDriver"
        }
      }
    ],
    operator: [
      {
        type: "danger",
        text: "删除",
        fun: editDel
      }
    ],
    operatorConfig: {}
  },
  // 下拉选择项
  listTypeInfo: {
    useCarList: [],
    driverList: []
  }
});
state.table.data = formOpts.formData.detailForms;
const carDisabled = (row: any, val: any) => {
  let carIdList = row.map((item: any) => item.carId);
  let findNumber = carIdList.findIndex((filItem: any) => {
    return filItem === val.carId;
  });
  return findNumber > -1;
};
const driverDisabled = (row: any, val: any) => {
  let driverIdList = row.map((item: any) => item.driverId);
  let findNumber = driverIdList.findIndex((filItem: any) => {
    return filItem === val.driverId;
  });
  return findNumber > -1;
};
const opts = computed(() => {
  return {
    date: {
      slotName: "toTimeFormTime"
    },
    staffName: {
      slotName: "staffName"
    },
    type: {
      slotName: "typeOpt"
    },
    status: {
      slotName: "statusOpt"
    },
    companyId: {
      slotName: "companyId"
    }
  };
});
// 状态筛选
const optsStatus = [
  {
    value: 101,
    label: "待审批"
  },
  {
    value: 102,
    label: "申请撤回"
  },
  {
    value: 103,
    label: "申请失败"
  },
  {
    value: 104,
    label: "待确认"
  },
  {
    value: 105,
    label: "待开始"
  },
  {
    value: 106,
    label: "任务中"
  },
  {
    value: 107,
    label: "已完成"
  },
  {
    value: 108,
    label: "任务终止"
  },
  {
    value: 109,
    label: "任务撤销"
  }
];
// 类型筛选
const optsType = [
  {
    value: 101,
    label: "审批派车"
  },
  {
    value: 102,
    label: "直接派车"
  }
];
// 表单搜索
const search = async () => {
  if (postState.searchParams.date) {
    let date = postState.searchParams.date;
    // date.setHours(0, 0, 0, 0);
    // postState.searchParams.useCarTimeFrom = date.getTime();
    // date.setHours(23, 59, 59, 999);
    // postState.searchParams.useCarTimeTo = date.getTime();
    postState.searchParams.useCarTimeFrom = moment(date).startOf("day").valueOf();
    postState.searchParams.useCarTimeTo = moment(date).endOf("day").valueOf();
  }
  postState.table.currentPage = 1;
  postState.table.pageSize = 10;
  getList();
};
// 表单筛选重置
const resetForm = () => {
  postState.searchParams = {
    companyId: null, // 所属单位
    staffName: null, // 申请人name
    status: null, // 状态
    type: null, //类型
    date: null,
    useCarTimeFrom: null,
    useCarTimeTo: null
  };
};
// 查看
const formView = (row: any) => {
  router.push({
    path: "/workbench/useCarManage/vehicleInfo",
    query: {
      dispatchCarId: row.dispatchCarId
    }
  });
};
// 修改
const formEdit = async (row: any) => {
  let params = {
    dispatchCarId: row.dispatchCarId
  };
  let res = await dispatchCarInfo(params);
  if (res.code === 20000) {
    TFormDemo.value?.clearValidate();
    formOpts.formData = res.data;
    formOpts.formData.isEdit = true;
    formOpts.formData.useCarTimeDate = res.data.useCarTime;
    formOpts.formData.useCarTimeHM = parseTime(res.data.useCarTime, "{h}:{i}");
    formOpts.formData.returnTimeDate = res.data.returnTime;
    formOpts.formData.returnTimeHM = parseTime(res.data.returnTime, "{h}:{i}");
    formOpts.formData.detailForms = res.data.detailVos;
    state.table.data = res.data.detailVos;
    // for (let i = 0; i < res.data.detailVos; i++) {
    //   formOpts.formData.detailForms[i].carId = res.data.detailVos[i].carId;
    //   formOpts.formData.detailForms[i].driverId = res.data.detailVos[i].driverId;
    // }
    applyUseCarRef.value?.openDialog();
  }
};
// 审批派车
const formApproval = async (row: any) => {
  let params = {
    dispatchCarId: row.dispatchCarId
  };
  let res = await dispatchCarInfo(params);
  if (res.code === 20000) {
    formOpts.formData = res.data;
    formOpts.formData.isAlternate = false;
    TFormDemo.value?.clearValidate();
    formOpts.formData.useCarTimeDate = res.data.useCarTime;
    formOpts.formData.useCarTimeHM = parseTime(res.data.useCarTime, "{h}:{i}");
    formOpts.formData.returnTimeDate = res.data.returnTime;
    formOpts.formData.returnTimeHM = parseTime(res.data.returnTime, "{h}:{i}");
    formOpts.formData.detailForms = res.data.detailVos;
    state.table.data = res.data.detailVos;
    DialogProps.value.title = "审批派车";
    DialogProps.value.cancelBtn = "申请退回";

    // formOpts.fieldList[2].isHideItem = formOpts.formData.isAlternate ? false : true;
    isAlternateChange();
    applyUseCarRef.value?.openDialog();
  }

  // formOpts.formData = { ...row };
};
// 删除
const formDel = async (row: any) => {
  if (row.dispatchCarId) {
    dispatchCarId.value = row.dispatchCarId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const dispatchCarId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    dispatchCarId: dispatchCarId.value
  };
  let res = await dispatchCarDel(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    dispatchCarId.value = null;
    delDialog.value.dialogVisible = false;
    getList();
  }
};

// 撤销
const formBackout = async (row: any) => {
  let params = {
    dispatchCarId: row.dispatchCarId
  };
  let res = await dispatchCarTaskRecession(params);
  if (res.code === 20000) {
    $ElMessage.success({ message: "撤销成功" });
    getList();
  }
};
// 待审批101 | 审批派车 | 流程提交上来的审批
// 待确认104 | 查看  撤销 | 等待司机完成确认
// 待开始105 | 查看  修改 撤销 | 直接派车/审批通过，司机都确认后
// 申请失败103 | 查看  删除 | 申请审批被拒绝的
// 已完成107 | 查看 | 司机点击完成
// 任务撤销109 | 查看  删除 | 只有车管人员主动撤销任务后
let operator = [
  {
    text: "查看",
    code: "328328",
    noshow: [{ key: "status", val: [101] }],
    fun: formView
  },
  {
    text: "修改",
    code: "328330",
    show: { key: "status", val: [105] },
    fun: formEdit
  },
  {
    text: "审批派车",
    code: "328332",
    show: { key: "status", val: [101] },
    fun: formApproval
  },
  {
    text: "撤销",
    code: "328333",
    show: { key: "status", val: [104, 105] }, // 105:待开始 0911新增
    fun: formBackout
  },
  {
    text: "删除",
    code: "328331",
    show: { key: "status", val: [103, 109] },
    fun: formDel
  }
];
// 首页列表
const postState: any = reactive({
  searchParams: {
    staffName: null, // 申请人name
    status: null, // 状态
    type: null, //类型
    date: null,
    useCarTimeFrom: null,
    useCarTimeTo: null
  },
  table: {
    firstColumn: { type: "index", fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "date", label: "用车时间", minWidth: "100px", slotName: "time" },
      // { prop: "amount", label: "人数", minWidth: "50px" },
      { prop: "carNumber", label: "车牌及驾驶员", minWidth: "", slotName: "carNumber" },
      { prop: "staffName", label: "用车人", minWidth: "80px" },
      { prop: "origination", label: "始发地点", minWidth: "80px" },
      // { prop: "destination", label: "目的地", minWidth: "" },
      { prop: "remark", label: "用途", minWidth: "80px" },
      { prop: "type", label: "派车类型", minWidth: "80px", slotName: "dispatchType" },
      { prop: "isAlternate", label: "是否后补", minWidth: "60px", slotName: "isAlternate" },
      { prop: "status", label: "状态", minWidth: "80px", slotName: "status" }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作"
    }
  }
});
// 改变单页数据量
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getList();
};
// 切换页数
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getList();
};

const getList = async () => {
  let params = {
    ...postState.searchParams,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await dispatchCarList(params);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
const companyList: any = ref([]);
const getmyCompanyList = async () => {
  let res = await myCompanyList();
  if (res.code === 20000) {
    companyList.value = res.data.array;
  }
};
const getDialogCarList = async () => {
  let res = await dispatchDialogCarList();
  state.listTypeInfo.useCarList = res.data.array;
};
const getDialogDriverList = async () => {
  let res = await dispatchDialogDriverList();
  state.listTypeInfo.driverList = res.data.array;
};
onMounted(() => {
  getList();
  getmyCompanyList(); // 我所在的公司列表
  getDialogCarList();
  getDialogDriverList();
});
</script>

<style scoped lang="scss">
:deep(.t-form .asterisk-left .el-form-item__label) {
  display: -webkit-box;
  display: -webkit-flex;
  display: flex;
  align-items: center;
}
:deep(.el-form-item__label) {
  height: 100%;
}
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}
:deep(.t-query-condition.el-form) {
  display: flex;
}
:deep(.t-query-condition.el-form .el-date-editor) {
  width: 300px;
}
:deep(.t_layout_page_item.table_main) {
  padding: 0 !important;
}
:deep(.header_title) {
  flex: none !important;
  padding-top: 1px !important;
  // margin-left: 0 !important;
}
:deep(.toolbar_top) {
  padding-top: 1px !important;
}
.detailForms:deep(.t-table) {
  width: 500px;
  .carTable .el-select__selected-item {
    padding: 1px 11px !important;
  }
  .el-select__selected-item .el-select__placeholder {
    margin-left: 10px;
  }
}
.addDetailForms {
  cursor: pointer;
  width: 100px;
  span {
    height: 14px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 14px;
    color: #406fcb;
    line-height: 14px;
    text-align: left;
    font-style: normal;
  }

  .el-icon {
    width: 16px;
    height: 16px;
  }
}
.vehicle {
  width: 100%;
  height: 100%;
  padding: 20px 10px;
  padding-top: 0;
  background: #fff;
  border-radius: 6px;
  .head-box {
    padding: 0 12px;
    .toConfig {
      position: absolute;
      top: 15px;
      right: 20px;
    }
    .head-tit {
      height: 16px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 600;
      font-size: 16px;
      color: #333333;
      line-height: 16px;
      text-align: left;
      font-style: normal;
      .icon-back {
        width: 26px;
        height: 26px;
        background: #ffffff;
        border-radius: 4px;
        border: 1px solid #e9e9e9;
      }
    }
  }
  .content-box {
    height: calc(100% - 35px);
  }
  .add {
    height: 30px;
    background: $primary-default-color;
    border-radius: 15px;
    border: none;
    span {
      font-weight: 400;
      color: #ffffff;
    }
  }
  .detailForms-item {
    width: 100%;
    position: relative;
    margin-top: 5px;
    .delDetailForms {
      cursor: pointer;
      position: absolute;
      right: -40px;
    }
  }
  .detailForms-item:first-child {
    margin-top: 0px;
  }
  .add:hover {
    background: $primary-hover-color;
  }
  :deep(.el-date-editor) .el-icon {
    color: $primary-default-color;
  }
  :deep(.el-input) .el-icon {
    color: $primary-default-color;
  }
}
</style>
