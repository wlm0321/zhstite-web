<template>
  <div class="otherApplicationsAdd flex-box flex-direction-c">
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
                  clearable
                  v-model="formOpts.formData.driverId"
                  placeholder="请选择司机"
                  :disabled="route.query.isView ? true : false"
                >
                  <el-option v-for="item in driverList" :key="item.driverId" :label="item.staffName" :value="item.driverId" />
                </el-select>
              </template>
              <template #content>
                <el-input
                  v-model="formOpts.formData.content"
                  type="textarea"
                  :autosize="{ minRows: 2 }"
                  :placeholder="route.query.isView ? '' : '请输入项目内容'"
                  :disabled="route.query.isView ? true : false"
                  maxlength="200"
                ></el-input>
              </template>
              <template #time>
                <el-date-picker
                  v-model="formOpts.formData.time"
                  :placeholder="route.query.isView ? '' : '请选择时间'"
                  value-format="x"
                  clearable
                  :disabled="route.query.isView ? true : false"
                />
              </template>
              <template #expenses>
                <el-input
                  v-model="formOpts.formData.expenses"
                  :placeholder="route.query.isView ? '' : '请输入产生费用'"
                  oninput="value=value.replace(/^(\-)*(\d{0,10})\.(\d{0,2}).*$/,'$1$2.$3').replace(/[^\d\.]/g,'')"
                  :disabled="route.query.isView ? true : false"
                  maxlength="13"
                >
                  <template #suffix>
                    <span>元</span>
                  </template></el-input
                >
              </template>
              <template #note>
                <el-input
                  v-model="formOpts.formData.note"
                  type="textarea"
                  :autosize="{ minRows: 2 }"
                  :placeholder="route.query.isView ? '' : '请输入备注'"
                  :disabled="route.query.isView ? true : false"
                  maxlength="200"
                ></el-input>
              </template>
              <template #file>
                <div class="file flex-box flex-direction-c">
                  <UploadFileMul
                    v-model:list="state.table.data"
                    class="mt10"
                    :text="'上传附件'"
                    :limit="Infinity"
                    :size="50"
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
  carOtherItemAdd,
  carOtherItemCarList,
  carOtherItemDriverList,
  carOtherItemInfo,
  carOtherItemEdit
} from "@/api/workbench/useCarManage";
import breadcrumb from "@/components/breadcrumb/index.vue";
import UploadFileMul from "@/components/uploadOne/UploadFileMul.vue";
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
  { name: "其他申请", path: "" }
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
    note: null,
    attachment: []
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
      label: "项目内容",
      value: "content",
      slotName: "content",
      widthSize: 1
    },
    {
      label: "时间",
      value: "time",
      slotName: "time"
    },
    {
      label: "产生费用",
      value: "expenses",
      slotName: "expenses"
    },
    {
      label: "备注",
      value: "note",
      widthSize: 1,
      slotName: "note"
    },
    {
      label: "",
      value: "file",
      slotName: "file",
      widthSize: 1
    }
  ],
  rules: {
    carId: [{ required: true, message: "请选择车辆", trigger: "change" }],
    content: [{ required: true, message: "请输入项目内容", trigger: "blur" }],
    time: [{ required: true, message: "请选择维修日期", trigger: "change" }],
    expenses: [{ required: true, message: "请输入实际支付费用", trigger: "blur" }]
  }
});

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
  formOpts.ref.validate(async (validForm: any) => {
    if (!validForm) return;
    let params = {
      ...formOpts.formData,
      attachment: state.table.data
    };
    if (route.query.carOtherItemId) {
      params.carOtherItemId = route.query.carOtherItemId;
      let res = await carOtherItemEdit(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "编辑成功" });
        tabBack();
      }
    } else {
      let res = await carOtherItemAdd(params);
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
  let res = await carOtherItemCarList();
  if (res.code === 20000) {
    carList.value = res.data.array;
  }
};
// 司机列表
const driverList = ref();
const getDriverList = async () => {
  let res = await carOtherItemDriverList();
  if (res.code === 20000) {
    driverList.value = res.data.array;
  }
};
const getInfo = async () => {
  if (route.query.carOtherItemId) {
    let params = {
      carOtherItemId: route.query.carOtherItemId
    };
    let res = await carOtherItemInfo(params);
    if (res.code === 20000) {
      formOpts.formData = res.data;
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
:deep(.el-textarea .el-textarea__inner) {
  resize: none; // 文本域禁止拉伸
}
.otherApplicationsAdd {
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
