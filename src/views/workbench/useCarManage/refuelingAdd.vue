<template>
  <div class="refuelingAdd flex-box flex-direction-c">
    <div class="head-box flex-box">
      <breadcrumb
        class="breadcrumb"
        :breadcrumbList="breadcrumbList"
        :breadcrumbTitle="breadcrumbTitle"
        @tab-back="tabBack"
      ></breadcrumb>
    </div>
    <div class="content flex-box flex1 flex-direction-c mt20">
      <div>
        <t-layout-page>
          <t-layout-page-item>
            <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'">
              <template #carId>
                <el-select
                  filterable
                  v-model="formOpts.formData.carId"
                  placeholder="请选择车辆"
                  :disabled="route.query.isView ? true : false"
                  @change="carChange"
                >
                  <el-option v-for="item in carList" :key="item.carId" :label="item.carNumber" :value="item.carId" />
                </el-select>
              </template>
              <template #driver>
                <el-select
                  filterable
                  v-model="formOpts.formData.driverId"
                  placeholder="请选择司机"
                  :disabled="route.query.isView ? true : false"
                >
                  <el-option v-for="item in driverList" :key="item.driverId" :label="item.staffName" :value="item.driverId" />
                </el-select>
              </template>
              <template #refuelTime>
                <el-date-picker
                  v-model="formOpts.formData.refuelTime"
                  style="width: calc(50% - 58px)"
                  :placeholder="route.query.isView ? '' : '请选择加油日期'"
                  value-format="x"
                  clearable
                  :disabled="route.query.isView ? true : false"
                />
              </template>
              <template #refuelAddress>
                <el-input
                  v-model="formOpts.formData.refuelAddress"
                  :placeholder="route.query.isView ? '' : '请输入加油地点'"
                  :disabled="route.query.isView ? true : false"
                  maxlength="100"
                ></el-input>
              </template>
              <template #oilNumber>
                <el-input
                  v-model="formOpts.formData.oilNumber"
                  :placeholder="route.query.isView ? '' : '请输入油品'"
                  :disabled="route.query.isView ? true : false"
                  maxlength="100"
                ></el-input>
              </template>
              <template #unitPrice>
                <el-input
                  v-model="formOpts.formData.unitPrice"
                  style="width: calc(50% - 58px)"
                  :placeholder="route.query.isView ? '' : '请输入油品单价'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  maxlength="13"
                  :disabled="route.query.isView ? true : false"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #expenses>
                <el-input
                  v-model="formOpts.formData.expenses"
                  :placeholder="route.query.isView ? '' : '请输入支付金额'"
                  oninput="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3').replace(/[^\d.]/g,'')"
                  maxlength="13"
                  :disabled="route.query.isView ? true : false"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #cardNumber>
                <el-input
                  v-model="formOpts.formData.cardNumber"
                  :placeholder="route.query.isView ? '' : '请输入卡号'"
                  :disabled="route.query.isView ? true : false"
                  maxlength="100"
                ></el-input>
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
import { carRefuelInfo, carRefuelAdd, carRefuelEdit, carRefuelCarList, carRefuelDriverList } from "@/api/workbench/useCarManage";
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
  { name: "加油申请", path: "" }
]);
const tabBack = () => {
  router.push(breadcrumbList.value[1].path);
};

// 0911 车辆变化 带出司机 车辆没有司机置空
const carChange = (data: any) => {
  const selectedCarId = data;
  const selectedCar = carList.value.find((item: any) => item.carId === selectedCarId);
  if (selectedCar.driverId) {
    formOpts.formData.driverId = selectedCar?.driverId;
  } else {
    formOpts.formData.driverId = null;
  }
};

const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    carId: null,
    driverId: null,
    cardNumber: null
  },
  fieldList: [
    {
      label: "车牌号",
      value: "carId",
      slotName: "carId"
    },
    {
      label: "司机",
      value: "driverId",
      slotName: "driver"
    },
    {
      label: "交易日期",
      value: "refuelTime",
      widthSize: 1,
      slotName: "refuelTime"
    },
    {
      label: "加油地点",
      value: "refuelAddress",
      slotName: "refuelAddress"
    },
    {
      label: "油品",
      value: "oilNumber",
      slotName: "oilNumber"
    },
    {
      label: "油品单价",
      value: "unitPrice",
      widthSize: 1,
      slotName: "unitPrice"
    },
    {
      label: "支付金额",
      value: "expenses",
      slotName: "expenses"
    },
    {
      label: "卡号",
      value: "cardNumber",
      slotName: "cardNumber"
    }
  ],
  rules: {
    carId: [{ required: true, message: "请选择车辆", trigger: "change" }],
    refuelTime: [{ required: true, message: "请选择到期日期", trigger: "change" }],
    oilNumber: [{ required: true, message: "请输入油品", trigger: "blur" }],
    unitPrice: [{ required: true, message: "请输入油品单价", trigger: "blur" }],
    expenses: [{ required: true, message: "请输入支付金额", trigger: "blur" }]
  }
});

const submit = async () => {
  formOpts.ref.validate(async (validForm: any) => {
    if (!validForm) return;

    let params = {
      ...formOpts.formData
    };
    if (route.query.carRefuelId) {
      params.carRefuelId = route.query.carRefuelId;
      let res = await carRefuelEdit(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "编辑成功" });
        tabBack();
      }
    } else {
      let res = await carRefuelAdd(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "新增成功" });
        tabBack();
      }
    }
  });
};
const cancel = async () => {
  tabBack();
};
// 车辆列表
const carList = ref();
const getCarList = async () => {
  let res = await carRefuelCarList();
  if (res.code === 20000) {
    carList.value = res.data.array;
  }
};
// 司机列表
const driverList = ref();
const getDriverList = async () => {
  let res = await carRefuelDriverList();
  if (res.code === 20000) {
    driverList.value = res.data.array;
  }
};
const getInfo = async () => {
  if (route.query.carRefuelId) {
    let params = {
      carRefuelId: route.query.carRefuelId
    };
    let res = await carRefuelInfo(params);
    if (res.code === 20000) {
      formOpts.formData = res.data;
    }
  }
};
onMounted(() => {
  getInfo();
  getCarList();
  getDriverList();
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
.refuelingAdd {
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
