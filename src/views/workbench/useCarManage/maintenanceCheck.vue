<template>
  <div class="maintenanceCheck flex-box flex-direction-c">
    <div class="head-box flex-box">
      <breadcrumb
        class="breadcrumb"
        :breadcrumbList="breadcrumbList"
        :breadcrumbTitle="breadcrumbTitle"
        @tab-back="tabBack"
      ></breadcrumb>
    </div>
    <div class="content flex-box flex1 flex-direction-c mt20">
      <span class="con-tit">申请记录</span>
      <div>
        <t-layout-page>
          <t-layout-page-item>
            <t-form ref="TFormTopDemo" v-model="formOptsTop.ref" :formOpts="formOptsTop" :labelWidth="'110px'">
              <template #carNumber>
                <span>{{ formOptsTop.formData.carNumber }}</span>
              </template>
              <template #maintenanceDate>
                <el-input v-model="formOptsTop.formData.maintenanceDate" disabled></el-input>
              </template>
              <!-- <template #planPickUpDate>
                <el-input v-model="formOptsTop.formData.planPickUpDate" readonly></el-input>
              </template> -->
              <template #mileage>
                <el-input v-model="formOptsTop.formData.mileage" disabled>
                  <template #suffix>
                    <span>公里</span>
                  </template></el-input
                >
              </template>
            </t-form>
          </t-layout-page-item>
        </t-layout-page>
      </div>
      <span class="con-tit">完善记录</span>
      <div>
        <t-layout-page>
          <t-layout-page-item>
            <t-form ref="TFormBottomDemo" v-model="formOptsBottom.ref" :formOpts="formOptsBottom" :labelWidth="'110px'">
              <template #estimatePaid>
                <el-input v-model="formOptsBottom.formData.estimatePaid" disabled>
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #actualPaid>
                <el-input v-model="formOptsBottom.formData.actualPaid" disabled>
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
            </t-form>
            <t-table
              :table="state.table"
              :columns="state.table.columns"
              :isShowPagination="false"
              :listTypeInfo="state.listTypeInfo"
            />
            <div v-if="!route.query.isView" class="flex-box flex-ver-h mt50">
              <el-button @click="pass" type="primary">审批通过</el-button>
              <el-button @click="noPass" type="default">退回申请</el-button>
            </div>
          </t-layout-page-item>
        </t-layout-page>
      </div>
    </div>
    <dialogCom v-bind="reasonProps" ref="reasonRef" @submit="reasonSubmitForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="reasonTFormDemo" v-model="reasonFormOpts.ref" :formOpts="reasonFormOpts" :labelWidth="'110px'"> </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { carMaintenanceInfo, carMaintenanceApproval } from "@/api/workbench/useCarManage";
import breadcrumb from "@/components/breadcrumb/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import { parseTime } from "@/utils";
import { useRouter, useRoute } from "vue-router";
const route = useRoute();
const routePath = ref();
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
routePath.value = route.path.split("/");
const router = useRouter();
const breadcrumbTitle = ref("返回");
const breadcrumbList: any = ref([
  { name: "我的用车", path: `/${routePath.value[1]}/useCarManage` },
  { name: "车辆管理", path: `/${routePath.value[1]}/useCarManage/carriageManagement` },
  { name: "申请审核", path: "" }
]);
const tabBack = () => {
  router.push(breadcrumbList.value[1].path);
};

const TFormTopDemo: any = ref<HTMLElement | null>(null);
const formOptsTop: any = reactive({
  ref: null,
  formData: {
    staffName: null, // 申请人
    staffId: null,
    driverNames: null,
    origination: null, // 始发地
    destination: null, // 目的地
    useCarTime: null, // 用车日期
    returnTime: null, // 返程日期
    remark: null // 用车事由及其他需求
  },
  fieldList: [
    {
      label: "车牌号",
      value: "carNumber",
      widthSize: 1,
      slotName: "carNumber"
    },
    {
      label: "维修日期",
      value: "maintenanceDate",
      slotName: "maintenanceDate"
    },
    // {
    //   label: "计划取车日期",
    //   value: "planPickUpDate",
    //   slotName: "planPickUpDate"
    // },
    {
      label: "维修里程",
      value: "mileage",
      slotName: "mileage"
    },
    {
      label: "维保单位",
      value: "cooperateCompanyName",
      type: "input",
      comp: "el-input",
      bind: { disabled: true }
    },
    {
      label: "项目",
      value: "project",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: { disabled: true, placeholder: "" }
    }
  ]
});
const TFormBottomDemo: any = ref<HTMLElement | null>(null);
const formOptsBottom: any = reactive({
  ref: null,
  formData: {
    staffName: null, // 申请人
    staffId: null,
    driverNames: null,
    origination: null, // 始发地
    destination: null, // 目的地
    useCarTime: null, // 用车日期
    returnTime: null, // 返程日期
    remark: null // 用车事由及其他需求
  },
  fieldList: [
    {
      label: "预估费用",
      value: "estimatePaid",
      slotName: "estimatePaid"
    },
    {
      label: "实际支付费用",
      value: "actualPaid",
      slotName: "actualPaid"
    },
    {
      label: "备注",
      value: "remark",
      type: "textarea",
      comp: "el-input",
      widthSize: 1,
      bind: { disabled: true, placeholder: "" }
    }
  ]
});

const toDetail = async (row: any) => {
  if (row.url) {
    window.open(row.url, "_blank");
  }
};
let state: any = reactive({
  table: {
    data: [],
    columns: [
      {
        prop: "name",
        label: "事故附件名称",
        minWidth: "120"
      },
      {
        prop: "suffix",
        label: "格式类型",
        minWidth: "50"
      }
    ],
    operator: [
      {
        // type: "view",
        text: "预览",
        fun: toDetail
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

const pass = async () => {
  let params = {
    approvalStatus: 101,
    carMaintenanceId: Number(route.query.carMaintenanceId)
  };
  let res = await carMaintenanceApproval(params);
  if (res.code === 20000) {
    $ElMessage.success({ message: "操作成功" });
    tabBack();
  }
};
const noPass = async () => {
  reasonTFormDemo.value?.clearValidate();
  reasonFormOpts.formData.notPassReason = null;
  reasonRef.value.dialogVisible = true;
};
// 提交退回原因表单
const reasonSubmitForm = async () => {
  reasonFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = {
      approvalStatus: 102,
      carMaintenanceId: Number(route.query.carMaintenanceId),
      notPassReason: reasonFormOpts.formData.notPassReason
    };
    let res = await carMaintenanceApproval(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "提交成功" });
      reasonRef.value.dialogVisible = false;
      tabBack();
    }
  });
};

const reasonRef = ref();
const reasonProps = ref({ title: "退回原因", footer: true, width: "800px", footerBtnText: "提交" });
const reasonTFormDemo: any = ref<HTMLElement | null>(null);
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

const getInfo = async () => {
  let params = {
    carMaintenanceId: route.query.carMaintenanceId
  };
  let res = await carMaintenanceInfo(params);
  if (res.code === 20000) {
    formOptsTop.formData = res.data;
    formOptsBottom.formData = res.data;
    formOptsTop.formData.maintenanceDate = parseTime(res.data.maintenanceDate, "{y}-{m}-{d} {h}:{i}");
    formOptsTop.formData.planPickUpDate = parseTime(res.data.planPickUpDate, "{y}-{m}-{d} {h}:{i}");
    state.table.data = res.data?.attachment;
  }
};
onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}
:deep(.t-table) {
  padding-left: 40px;
}
.maintenanceCheck {
  padding: 0 20px 20px 20px;
  width: 100%;
  height: 100%;
  background-color: #fff;
  overflow: hidden;
  border-radius: 6px;
  .content {
    height: 100%;
    overflow-y: auto;
    .con-tit {
      margin-left: 10px;
      position: relative;
      height: 14px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 600;
      font-size: 14px;
      color: #333333;
      line-height: 14px;
      text-align: left;
      font-style: normal;
    }
    .con-tit::before {
      content: "";
      position: absolute;
      left: -8px;
      top: -2px;
      width: 4px;
      height: 18px;
      background: #2e65df;
      border-radius: 2px;
    }
  }
}
</style>
