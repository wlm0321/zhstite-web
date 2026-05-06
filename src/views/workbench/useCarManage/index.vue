<template>
  <div class="useCarManage flex-box flex-direction-c">
    <div class="top-box flex-box">
      <div class="top-content mr30" v-for="(item, index) in topList" :key="index" @click="toJump(item)">
        <div v-if="item.show" class="flex-box flex-ver-v">
          <img :src="item.img" alt="" class="top-img" />
          <div class="color-333 font14 top-font">{{ item.name }}</div>
        </div>
      </div>
    </div>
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
          <span class="title">我的用车</span>
        </template>
        <template #toolbar>
          <div class="flex-box">
            <t-query-condition :opts="opts" @submit="search" @reset="resetForm" :isExpansion="true" :isShowOpen="false">
              <template #toTimeFormTime>
                <el-date-picker
                  v-model="dateRange"
                  type="daterange"
                  range-separator="-"
                  start-placeholder="用车日期"
                  end-placeholder="返程日期"
                />
              </template>
              <template #statusOpt>
                <el-select v-model="postState.searchParams.status" placeholder="请选择" style="width: 100px">
                  <el-option v-for="item in optsStatus" :key="item.value" :label="item.label" :value="item.value" />
                </el-select>
              </template>
            </t-query-condition>
          </div>
        </template>
        <template #time="{ scope }"> {{ parseTime(scope.row.useCarTime, "{y}-{m}-{d} {h}:{i}") }} </template>
        <template #carNumber="{ scope }">
          {{
            scope.row.detailVos && scope.row.detailVos[0] ? scope.row.detailVos.map((item: any) => item.carNumber).join(", ") : ""
          }}
        </template>
        <template #driverName="{ scope }">
          {{
            scope.row.detailVos && scope.row.detailVos[0]
              ? scope.row.detailVos.map((item: any) => item.driverStaffName).join(", ")
              : ""
          }}
        </template>
        <template #status="{ scope }">
          <div v-if="scope.row.status === 101">待审批</div>
          <div v-else-if="scope.row.status === 102">申请撤回</div>
          <div v-else-if="scope.row.status === 103" class="flex-box flex-ver-v">
            申请失败
            <el-tooltip class="box-item" effect="dark" :content="scope.row.notPassReason" placement="top">
              <el-icon class="ml5" style="color: #ff7b1b" :size="18"><WarningFilled /></el-icon>
            </el-tooltip>
          </div>
          <div v-else-if="scope.row.status === 104">待确认</div>
          <div v-else-if="scope.row.status === 105">待开始</div>
          <div v-else-if="scope.row.status === 106">任务中</div>
          <div v-else-if="scope.row.status === 107">已完成</div>
          <div v-else-if="scope.row.status === 108">任务终止</div>
          <div v-else-if="scope.row.status === 109">任务撤销</div>
        </template>
      </t-adaptive-page>
    </div>
    <!-- 用车申请 -->
    <dialogCom v-bind="DialogProps" ref="applyUseCarRef" @submit="submitForm" @cancel="cancel">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'">
            <template #applicant> {{ userInfo.organizeName }} {{ userInfo.name }}</template>
            <!-- 用车日期 -->
            <template #useCarTime>
              <div class="flex-box">
                <el-date-picker
                  v-model="formOpts.formData.useCarTimeDate"
                  :disabled="formOpts.formData.isInfo === true"
                  type="date"
                  placeholder="选择用车日期"
                  format="YYYY/MM/DD"
                  value-format="x"
                  @change="timeChange"
                />
                <el-time-picker
                  v-model="formOpts.formData.useCarTimeHM"
                  :disabled="formOpts.formData.isInfo === true"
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
                  :disabled="formOpts.formData.isInfo === true"
                  type="date"
                  placeholder="选择返程日期"
                  format="YYYY/MM/DD"
                  value-format="x"
                  @change="timeChange"
                />
                <el-time-picker
                  v-model="formOpts.formData.returnTimeHM"
                  :disabled="formOpts.formData.isInfo === true"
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
              <el-input
                v-model="formOpts.formData.amount"
                :disabled="formOpts.formData.isInfo === true"
                placeholder="请输入乘车人数"
                @input="filterNum"
                clearable
              >
                <template #suffix>
                  <span>人</span>
                </template></el-input
              >
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import { deepClone, parseTime, limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { useUserStore } from "@/store/modules/user";
import { useRoute, useRouter } from "vue-router";
import {
  myUseCarList,
  myUseCarAdd,
  myUseCarEdit,
  myUseCarDel,
  myUseCarWithdrawnApply,
  myUseCarRecommit
} from "@/api/workbench/useCarManage";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const route = useRoute();
const router = useRouter();

const applyUseCarRef = ref();
const DialogProps = ref({ title: "用车申请", footer: true, width: "800px", footerBtnText: "保存" });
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
// 提交dialog表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = deepClone(formOpts.formData);
    // 重新提交
    if (params.isRecommit) {
      let res = await myUseCarRecommit(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "提交成功" });
        applyUseCarRef.value.dialogVisible = false;
      }
    } else {
      // 添加
      if (!params.dispatchCarId) {
        let res = await myUseCarAdd(params);
        if (res.code === 20000) {
          $ElMessage.success({ message: "添加成功" });
          applyUseCarRef.value.dialogVisible = false;
        }
      } else {
        // 编辑
        let res = await myUseCarEdit(params);
        if (res.code === 20000) {
          $ElMessage.success({ message: "编辑成功" });
          applyUseCarRef.value.dialogVisible = false;
        }
      }
    }
    getUseCarList();
  });
};
const cancel = () => {
  applyUseCarRef.value.dialogVisible = false;
};
const filterNum = (e: any) => {
  let value = e.replace(/[^\d]/g, ""); // 只能输入数字
  value = value.replace(/^0+(\d)/, "$1"); // 第一位0开头 0后面为数字 取后面的数字
  formOpts.formData.amount = value;
};
// const disabledUseDate = (time: Date) => {
//   // 今天之前的日期禁止选择
//   return time.getTime() < Date.now() - 8.64e7;
// };
const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    applicant: userInfo.value.name, // 申请人
    staffId: userInfo.value.staffId,
    amount: null, // 乘车人数
    origination: null, // 始发地
    destination: null, // 目的地
    useCarTime: null, // 用车日期
    useCarTimeDate: null,
    useCarTimeHM: null,
    returnTime: null, // 返程日期
    returnTimeDate: null,
    returnTimeHM: null,
    remark: null // 用车事由及其他需求
    // isEdit: null,
    // companyId: null, // 所属组织
  },
  fieldList: [
    {
      label: "申请人",
      // value: "type",
      slotName: "applicant",
      widthSize: 1
    },
    {
      label: "始发地",
      value: "origination",
      type: "input",
      comp: "el-input",
      bind: () => {
        return {
          disabled: formOpts.formData.isInfo === true,
          maxlength: 20
        };
      }
    },
    {
      label: "目的地",
      value: "destination",
      type: "input",
      comp: "el-input",
      bind: () => {
        return {
          disabled: formOpts.formData.isInfo === true,
          maxlength: 20
        };
      }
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
      label: "乘车人数",
      value: "amount",
      slotName: "amount"
    },
    {
      label: "用车事由及其他需求",
      value: "remark",
      type: "textarea",
      comp: "el-input",
      placeholder: "请输入用车事由及其他需求",
      widthSize: 1,
      bind: () => {
        return {
          disabled: formOpts.formData.isInfo === true,
          maxlength: 100
        };
      }
    }
  ],
  rules: {
    origination: [{ required: true, message: "请输入始发地", trigger: "blur" }],
    destination: [{ required: true, message: "请输入目的地", trigger: "blur" }],
    useCarTime: [{ required: true, message: "请选择用车日期", trigger: "change" }],
    // returnTime: [{ required: true, message: "请选择返程日期", trigger: "change" }],
    amount: [{ required: true, message: "请输入乘车人数", trigger: "blur" }],
    remark: [{ required: true, message: "请输入用车事由及其他需求", trigger: "blur" }]
  }
});
// 点击上方四个页面跳转方法
const toJump = (item: any) => {
  if (item.name === "申请用车") {
    TFormDemo.value?.clearValidate(); // 清除校验
    formOpts.formData = {}; // 清除数据
    DialogProps.value.footer = true;
    applyUseCarRef.value?.openDialog();
  } else {
    let full = route.path.split("/");
    if (item.url) {
      router.push(`/${full[1]}${item.url}`);
    }
  }
};
// 页面上方四个页面跳转list
let topList = reactive([
  {
    name: "申请用车",
    img: new URL("@/assets/workbench/useCarManage/carApply.png", import.meta.url).href,
    show: userInfo.value.accessCodes?.includes("328127")
  },
  {
    name: "车务管理",
    img: new URL("@/assets/workbench/useCarManage/carServiceManage.png", import.meta.url).href,
    url: "/useCarManage/carManage",
    show: userInfo.value.accessCodes?.includes("328328")
  },
  // {
  //   name: "派车总览",
  //   img: new URL("@/assets/workbench/useCarManage/carOverview.png", import.meta.url).href,
  //   url: "/useCarManage/carOverview",
  //   show: `${userInfo.value.accessCodes?.includes("328227")}`
  // },
  {
    name: "车辆管理",
    img: new URL("@/assets/workbench/useCarManage/carManage.png", import.meta.url).href,
    url: "/useCarManage/carriageManagement",
    show: `${userInfo.value.accessCodes?.includes("328530")}`
  }
]);
const dateRange = ref();
const search = async (data: any) => {
  // postState.searchParams = data;
  postState.searchParams.origination = data.origination;
  if (dateRange.value) {
    postState.searchParams.useCarTimeFrom = dateRange.value[0].getTime();
    postState.searchParams.useCarTimeTo = dateRange.value[1].getTime();
  }
  postState.table.currentPage = 1;
  postState.table.pageSize = 10;
  getUseCarList();
};
const resetForm = () => {
  postState.searchParams = {
    origination: null, // 始发地
    status: null, // 状态
    useCarTimeFrom: null,
    useCarTimeTo: null
  };
  dateRange.value = null;
  // getUseCarList();
};
const opts = computed(() => {
  return {
    dateRange: {
      value: "dateRange",
      slotName: "toTimeFormTime"
    },
    origination: {
      value: "origination",
      type: "input",
      comp: "el-input",
      placeholder: "请输入始发地点"
    },
    status: {
      value: "status",
      slotName: "statusOpt"
    }
  };
});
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
const formInfo = (row: any) => {
  TFormDemo.value?.clearValidate();
  formOpts.formData = { ...row };
  formOpts.formData.useCarTimeDate = row.useCarTime;
  formOpts.formData.useCarTimeHM = parseTime(row.useCarTime, "{h}:{i}");
  formOpts.formData.returnTimeDate = row.returnTime;
  formOpts.formData.returnTimeHM = parseTime(row.returnTime, "{h}:{i}");
  DialogProps.value.footer = false;
  formOpts.formData.isInfo = true;
  applyUseCarRef.value?.openDialog();
};
const funRecommit = (row: any) => {
  TFormDemo.value?.clearValidate();
  formOpts.formData = { ...row };
  formOpts.formData.useCarTimeDate = row.useCarTime;
  formOpts.formData.useCarTimeHM = parseTime(row.useCarTime, "{h}:{i}");
  formOpts.formData.returnTimeDate = row.returnTime;
  formOpts.formData.returnTimeHM = parseTime(row.returnTime, "{h}:{i}");
  formOpts.formData.isRecommit = true;
  DialogProps.value.footer = true;
  applyUseCarRef.value?.openDialog();
};
const formRevoke = async (row: any) => {
  let params = {
    dispatchCarId: row.dispatchCarId
  };
  let res = await myUseCarWithdrawnApply(params);
  if (res.code === 20000) {
    $ElMessage.success({ message: "已撤销申请" });
    getUseCarList();
  }
};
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
  let res = await myUseCarDel(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    dispatchCarId.value = null;
    delDialog.value.dialogVisible = false;
    getUseCarList();
  }
};

let operator = [
  // {
  //   text: "编辑",
  //   code: "328025",
  //   show: { key: "status", val: [102, 103] },
  //   fun: formEdit
  // },
  {
    text: "撤销申请",
    code: "328128",
    show: { key: "status", val: [101] },
    fun: formRevoke
  },
  {
    text: "查看",
    code: "328025",
    show: { key: "status", val: [105, 106, 107] },
    fun: formInfo
  },
  {
    text: "重新提交",
    code: "328129",
    show: { key: "status", val: [102] },
    fun: funRecommit
  },
  {
    text: "删除",
    code: "328130",
    show: { key: "status", val: [103] },
    fun: formDel
  }
];
const postState: any = reactive({
  searchParams: {
    origination: null, // 始发地
    status: null, // 状态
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
      { prop: "date", label: "用车时间", minWidth: "80px", slotName: "time" },
      { prop: "remark", label: "用途", minWidth: "120px" },
      { prop: "origination", label: "始发地点", minWidth: "" },
      { prop: "destination", label: "目的地", minWidth: "" },
      { prop: "", label: "安排车辆", minWidth: "", slotName: "carNumber" },
      { prop: "", label: "驾驶员", minWidth: "", slotName: "driverName" },
      { prop: "status", label: "状态", minWidth: "", slotName: "status", noShowTip: false }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作"
    }
  }
});
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getUseCarList();
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getUseCarList();
};
const getUseCarList = async () => {
  let params = {
    ...postState.searchParams,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await myUseCarList(params);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getUseCarList();
});
</script>

<style scoped lang="scss">
:deep(.header_wrap) {
  display: flex;
  justify-content: space-between;
  flex: 1;
}
:deep(.t-table .header_wrap .header_title) {
  display: flex;
  flex: none;
}
:deep(.el-form-item__label) {
  height: 100%;
  // text-align: center;
}
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}
.el-form.el-form--default.el-form--label-right.t-query-condition {
  grid-template-columns: none !important;
}
:deep(.t-query-condition.el-form .el-date-editor) {
  width: 300px;
}
.useCarManage {
  width: 100%;
  height: 100%;
  .top-box {
    width: 100%;
    height: 80px;
    background: #fff;
    border-radius: 6px;
    padding: 10px 10px;
    .top-content {
      height: 60px;
      padding: 10px;
      border-radius: 8px;
      background: #fff;
      cursor: pointer;
      .top-img {
        margin-right: 10px;
        width: 40px;
        height: 40px;
      }
      .top-font {
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
      }
    }
    .top-content:hover {
      background: #f2f4f7;
      cursor: pointer;
    }
  }
  .content-box {
    background: #fff;
    border-radius: 6px;
    .title {
      // height: 16px;
      font-size: 16px;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
    }
    .buttons {
      .searchBox {
        .el-button {
          height: 32px;
          background: $primary-default-color;
          border-radius: 4px;
        }
      }
    }
  }

  :deep(.el-date-editor) .el-icon {
    color: $primary-default-color;
  }
  :deep(.el-input) .el-icon {
    color: $primary-default-color;
  }
}
</style>
