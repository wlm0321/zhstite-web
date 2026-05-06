<template>
  <div class="insuranceInfo flex-box flex-direction-c">
    <div class="head-box flex-box">
      <breadcrumb
        class="breadcrumb"
        :breadcrumbList="breadcrumbList"
        :breadcrumbTitle="breadcrumbTitle"
        @tab-back="tabBack"
      ></breadcrumb>
    </div>
    <div class="content flex-box flex1 flex-direction-c mt20">
      <!-- 车牌号 -->
      <div>
        <t-layout-page>
          <t-layout-page-item>
            <t-form ref="headFormRef" v-model="formOptsHead.ref" :formOpts="formOptsHead" :labelWidth="'110px'" style="margin: 0">
              <template #carId>
                <el-select
                  filterable
                  v-model="formOptsHead.formData.carId"
                  placeholder="请选择车辆"
                  :disabled="route.query.isView ? true : false"
                >
                  <el-option v-for="item in carList" :key="item.carId" :label="item.carNumber" :value="item.carId" />
                </el-select>
              </template>
            </t-form>
          </t-layout-page-item>
        </t-layout-page>
      </div>
      <span class="con-tit">保险记录</span>
      <div>
        <t-layout-page>
          <t-layout-page-item>
            <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'">
              <template #cooperateCompanyId>
                <!-- <el-input
                  v-model="formOpts.formData.cooperateCompanyId"
                  :placeholder="route.query.isView ? '' : '请输入保险公司'"
                  :disabled="route.query.isView ? true : false"
                ></el-input> -->
                <el-select
                  filterable
                  v-model="formOpts.formData.cooperateCompanyId"
                  placeholder="请选择维修单位"
                  :disabled="route.query.isView ? true : false"
                >
                  <el-option
                    v-for="item in cooperateCompanyList"
                    :key="item.cooperateCompanyId"
                    :label="item.name"
                    :value="item.cooperateCompanyId"
                  />
                </el-select>
              </template>
              <template #insuranceDate>
                <el-date-picker
                  v-model="formOpts.formData.insuranceDate"
                  value-format="x"
                  :placeholder="route.query.isView ? '' : '请选择投保日期'"
                  clearable
                  :disabled="route.query.isView ? true : false"
                />
              </template>
              <template #commercial>
                <el-input
                  v-model="formOpts.formData.commercial"
                  :placeholder="route.query.isView ? '' : '请输入商业险费用'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  :disabled="route.query.isView ? true : false"
                  @change="calculateTotalExpenses"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #compulsoryTraffic>
                <el-input
                  v-model="formOpts.formData.compulsoryTraffic"
                  :placeholder="route.query.isView ? '' : '请输入交强险费用'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  :disabled="route.query.isView ? true : false"
                  @change="calculateTotalExpenses"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #vehicleAndVesselTax>
                <el-input
                  v-model="formOpts.formData.vehicleAndVesselTax"
                  :placeholder="route.query.isView ? '' : '请输入车船税费用'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  :disabled="route.query.isView ? true : false"
                  @change="calculateTotalExpenses"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #otherExpenses>
                <el-input
                  v-model="formOpts.formData.otherExpenses"
                  :placeholder="route.query.isView ? '' : '请输入其他费用'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  :disabled="route.query.isView ? true : false"
                  @change="calculateTotalExpenses"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #totalExpenses>
                <el-input
                  v-model="formOpts.formData.totalExpenses"
                  :placeholder="route.query.isView ? '' : '请输入投保金额合计'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  :disabled="route.query.isView ? true : false"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #actualPaid>
                <el-input
                  v-model="formOpts.formData.actualPaid"
                  :placeholder="route.query.isView ? '' : '请输入实际支付费用'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  :disabled="route.query.isView ? true : false"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #effectiveTime>
                <el-date-picker
                  v-model="formOpts.formData.effectiveTime"
                  :placeholder="route.query.isView ? '' : '请选择生效日期'"
                  value-format="x"
                  clearable
                  :disabled="route.query.isView ? true : false"
                />
              </template>
              <template #expirationTime>
                <el-date-picker
                  v-model="formOpts.formData.expirationTime"
                  :placeholder="route.query.isView ? '' : '请选择到期日期'"
                  value-format="x"
                  clearable
                  :disabled="route.query.isView ? true : false"
                />
              </template>
            </t-form>
          </t-layout-page-item>
        </t-layout-page>
      </div>
      <span class="con-tit">保险附件</span>
      <div>
        <t-layout-page>
          <t-layout-page-item>
            <t-form ref="fileFormRef" v-model="formOptsFile.ref" :formOpts="formOptsFile" :labelWidth="'110px'" style="margin: 0">
              <template #file>
                <div class="file flex-box flex-direction-c">
                  <UploadFileMul
                    v-model:list="state.table.data"
                    class="mt10"
                    :text="'上传附件'"
                    :limit="Infinity"
                    :accept="'.doc,.docx,.pdf,.txt,.xls,.xlsx,.ppt,pptx,.png,.jpeg,.jpg,.zip,.rar'"
                    :insurance="1"
                    :insuranceIsView="route.query.isView"
                    :download="1"
                  ></UploadFileMul>
                </div>
              </template>
            </t-form>
          </t-layout-page-item>
        </t-layout-page>
      </div>
      <div v-if="!route.query.isView" class="flex-box flex-ver-h mt50">
        <el-button @click="submit" type="primary">保存</el-button>
        <el-button @click="cancel" type="default">取消</el-button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import {
  carInsuranceInfo,
  carInsuranceAdd,
  carInsuranceEdit,
  carInsuranceCarList,
  carMaintenanceCooperateCompanyList
} from "@/api/workbench/useCarManage";
import UploadFileMul from "@/components/uploadOne/UploadFileMul.vue";
import breadcrumb from "@/components/breadcrumb/index.vue";
// import { parseTime } from "@/utils";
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
  { name: "保险信息", path: "" }
]);
const tabBack = () => {
  router.push(breadcrumbList.value[1].path);
};

const headFormRef: any = ref(null);
const formOptsHead: any = reactive({
  ref: null,
  formData: {},
  fieldList: [
    {
      label: "车牌号",
      value: "carId",
      slotName: "carId"
    }
  ],
  rules: {
    carId: [{ required: true, message: "请选择车辆", trigger: "change" }]
  }
});
const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {},
  fieldList: [
    {
      label: "保险公司",
      value: "cooperateCompanyId",
      slotName: "cooperateCompanyId"
    },
    {
      label: "投保日期",
      value: "insuranceDate",
      slotName: "insuranceDate"
    },
    {
      label: "商业险费用",
      value: "commercial",
      slotName: "commercial"
    },
    {
      label: "交强险费用",
      value: "compulsoryTraffic",
      slotName: "compulsoryTraffic"
    },
    {
      label: "车船税费用",
      value: "vehicleAndVesselTax",
      slotName: "vehicleAndVesselTax"
    },
    {
      label: "其他费用",
      value: "otherExpenses",
      slotName: "otherExpenses"
    },
    {
      label: "投保金额合计",
      value: "totalExpenses",
      slotName: "totalExpenses"
    },
    {
      label: "实际支付费用",
      value: "actualPaid",
      slotName: "actualPaid"
    },
    {
      label: "生效日期",
      value: "effectiveTime",
      slotName: "effectiveTime"
    },
    {
      label: "到期日期",
      value: "expirationTime",
      slotName: "expirationTime"
    }
  ],
  rules: {
    cooperateCompanyId: [{ required: true, message: "请输入保险公司", trigger: "blur" }],
    insuranceDate: [{ required: true, message: "请选择投保日期", trigger: "change" }],
    commercial: [{ required: true, message: "请输入商业险费用", trigger: "blur" }],
    compulsoryTraffic: [{ required: true, message: "请输入交强险费用", trigger: "blur" }],
    totalExpenses: [{ required: true, message: "请输入费用合计", trigger: "blur" }],
    effectiveTime: [{ required: true, message: "请选择生效日期", trigger: "change" }],
    expirationTime: [{ required: true, message: "请选择到期日期", trigger: "change" }]
  }
});
const fileFormRef: any = ref<HTMLElement | null>(null);
const formOptsFile: any = reactive({
  ref: null,
  formData: {
    attachment: []
  },
  fieldList: [
    {
      label: "",
      value: "file",
      slotName: "file",
      widthSize: 1
    }
  ]
});

const totalExpenses = ref(0);
const calculateTotalExpenses = () => {
  const commercial = parseFloat(formOpts.formData.commercial) || 0;
  const compulsoryTraffic = parseFloat(formOpts.formData.compulsoryTraffic) || 0;
  const vehicleAndVesselTax = parseFloat(formOpts.formData.vehicleAndVesselTax) || 0;
  const otherExpenses = parseFloat(formOpts.formData.otherExpenses) || 0;
  totalExpenses.value = commercial + compulsoryTraffic + vehicleAndVesselTax + otherExpenses;
  formOpts.formData.totalExpenses = totalExpenses.value.toFixed(2);
};

// 查看附件
const tableView = (row: any) => {
  if (row.url) {
    window.open(row.url, "_blank");
  }
};
// 删除行
const tableDel = (item: any, index: any, row: any) => {
  row.splice(index, 1);
};
let state: any = reactive({
  table: {
    data: [],
    firstColumn: { type: "index", fixed: true },
    columns: [
      { prop: "name", label: "附件名称", minWidth: "180" },
      { prop: "suffix", label: "格式类型", minWidth: "180" },
      {
        prop: "fileSize",
        label: "附件大小",
        minWidth: "180",
        render: (row: any) => {
          return h("div", {}, { default: () => (row / 1024 / 1024).toFixed(2) });
        }
      }
    ],
    operator: [
      {
        text: "查看",
        fun: tableView
      },
      {
        text: "删除",
        fun: tableDel,
        noshow: [{ key: "isView", val: [1] }]
      }
    ],
    operatorConfig: {
      width: "120",
      label: "操作"
    }
  }
});

const submit = async () => {
  formOptsHead.ref.validate((validHead: any) => {
    if (!validHead) return;
    formOpts.ref.validate(async (validForm: any) => {
      if (!validForm) return;

      let params = {
        ...formOptsHead.formData,
        ...formOpts.formData,
        attachment: state.table.data
      };

      if (route.query.carInsuranceId) {
        params.carInsuranceId = route.query.carInsuranceId;
        let res = await carInsuranceEdit(params);
        if (res.code === 20000) {
          $ElMessage.success({ message: "编辑成功" });
          tabBack();
        }
      } else {
        let res = await carInsuranceAdd(params);
        if (res.code === 20000) {
          $ElMessage.success({ message: "新增成功" });
          tabBack();
        }
      }
    });
  });
};
const cancel = async () => {
  tabBack();
};
const carList = ref();
const getCarList: any = async () => {
  let res = await carInsuranceCarList();
  if (res.code === 20000) {
    carList.value = res.data.array;
  }
};
const getInfo = async () => {
  formOpts.formData = {};
  formOptsHead.formData = {};
  state.table.data = [];
  if (route.query.carInsuranceId) {
    let params = {
      carInsuranceId: route.query.carInsuranceId
    };
    let res = await carInsuranceInfo(params);
    if (res.code === 20000) {
      formOptsHead.formData = res.data;
      formOpts.formData = res.data;
      formOpts.formData.cooperateCompanyId = Number(res.data.cooperateCompanyId);
      if (res.data.attachment) {
        state.table.data = res.data?.attachment;
        if (route.query.isView) {
          state.table.data.map((item: any) => {
            item.isView = 1;
          });
        }
      }
    }
  }
};
// 合作公司列表
const cooperateCompanyList = ref();
const getCompanyList = async () => {
  let res = await carMaintenanceCooperateCompanyList();
  if (res.code === 20000) {
    cooperateCompanyList.value = res.data.array.filter((item: any) => {
      const types = item.cooperateTypes;
      return types.includes(104);
    });
  }
};
onMounted(() => {
  getInfo();
  getCarList();
  getCompanyList();
});
</script>

<style scoped lang="scss">
:deep(.t-table) {
  padding-left: 40px;
}
.file:deep(.t-table) {
  width: 100%;
  padding: 0;
  .el-select__selected-item .el-select__placeholder {
    margin-left: 10px;
  }
}
.insuranceInfo {
  padding: 0 20px 20px 20px;
  width: 100%;
  height: 100%;
  background-color: #fff;
  overflow: hidden;
  border-radius: 6px;
  .content {
    overflow-y: auto;
    height: 100%;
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
