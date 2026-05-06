<template>
  <dialogCom v-bind="DialogProps" :title="props.title" ref="addForm" @submit="submitForm" @cancel="cancel">
    <t-layout-page>
      <t-layout-page-item>
        <div class="info mt5 ml6">基本信息</div>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'" :widthSize="2">
          <template #kilometers>
            <el-input v-model="formOpts.formData.kilometers" placeholder="请输入公里数" @input="filterNum" clearable />
          </template>
          <template #carType>
            <el-select v-model="formOpts.formData.type" placeholder="请选择车型" clearable>
              <el-option v-for="item in carTypeOptions" :key="item.code" :label="item.intro" :value="item.code"></el-option>
            </el-select>
          </template>
          <template #carColor>
            <el-select v-model="formOpts.formData.color" placeholder="请选择颜色" clearable>
              <el-option v-for="item in carColorOptions" :key="item.code" :label="item.intro" :value="item.code"></el-option>
            </el-select>
          </template>
          <template #mark>
            <el-radio-group v-model="formOpts.formData.mark" class="radioGroup flex-box w100Per">
              <el-radio :value="101">公车</el-radio>
              <el-radio :value="102">专车</el-radio>
              <el-input
                v-if="formOpts.formData.mark === 102"
                @click="changePersonChargeIdDialog"
                style="width: 45%"
                readonly
                v-model="formOpts.formData.specialCarStaffName"
                placeholder="请选择专车领导"
              ></el-input>
            </el-radio-group>
          </template>
          <template #title2>
            <span class="carInfo">车辆证件</span>
            <div class="carInfo-box flex-box flex-around">
              <div v-for="(item, index) in uploadList" :key="index" class="carInfo-list">
                <!-- <img src="@/assets/workbench/useCarManage/carImg.png" /> -->
                <div class="carInfo-item">
                  <uploadImg v-model:imgUrl="formOpts.formData[item.name]"></uploadImg>
                  <div class="upload-title">{{ item.title }}</div>
                </div>
              </div>
            </div>
          </template>
        </t-form>
        <!-- <div class="info">车辆证件</div> -->
        <!-- <t-form ref="TFormDemo1" v-model="formOpts1.ref" :formOpts="formOpts1" :labelWidth="'110px'"></t-form> -->
      </t-layout-page-item>
    </t-layout-page>
    <personAddDialog
      :code="328530"
      @staffinfo="staffInfo"
      v-model:personList="personList"
      ref="personAddRef"
      firstColumnType="radio"
      @refresh="refresh"
    ></personAddDialog>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import personAddDialog from "@/views/workbench/chairmanDynamic/components/personAddDialog.vue";
import dialogCom from "@/components/dialog/index.vue";
import uploadImg from "../uploadImg/index.vue";
import { cloneDeep } from "lodash";
import { carEdit, enumsList, carAdd } from "@/api/workbench/useCarManage";
const props = withDefaults(defineProps<{ title: string; currentRow: any }>(), {
  title: "新增车辆",
  currentRow: () => ({})
});
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const addForm = ref();
const DialogProps = { footer: true, width: "800px", footerBtnText: "保存" };
const filterNum = (e: any) => {
  let value = e.replace(/[^\d]/g, ""); // 只能输入数字
  value = value.replace(/^0+(\d)/, "$1"); // 第一位0开头 0后面为数字 取后面的数字
  formOpts.formData.kilometers = value;
};
const carTypeOptions = ref();
const carColorOptions = ref();
const carMarkOptions = ref();
const validatorMark = (rule: any, value: string | number, callback: any) => {
  if (Number(value) === 101) {
    callback();
  } else if (Number(value) === 102 && !formOpts.formData.specialCarStaffId) {
    callback(new Error("请选择专车领导"));
  } else {
    callback();
  }
};
// const defaultObj = {
//   carId: null,
//   carNumber: null, // 车牌号
//   // companyId: null, // 所属组织
//   type: null, // 车型
//   // brand: null, // 品牌
//   carseries: null, // 车系
//   buyTime: null, // 购入时间
//   kilometers: null, // 当前公里数
//   color: null, // 颜色
//   mark: 101, // 专车标识 //默认公车
//   specialCarStaffId: null,
//   specialCarStaffName: "", // 专车标识 name
//   carImage: null, // 车辆照片
//   drivingLicenseImage: null, // 行驶证正页照片
//   drivingLicenseSonImage: null, // 行驶证副页照片
//   operationImage: null // 运营证
// };
const formOpts: any = reactive({
  ref: null,
  formData: {},
  fieldList: [
    {
      label: "车牌号",
      value: "carNumber",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 10 }
    },
    {
      label: "车型",
      value: "type",
      slotName: "carType"
    },
    {
      label: "车系",
      value: "carseries",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 10 }
    },
    {
      label: "购入时间",
      value: "buyTime",
      type: "date",
      comp: "el-date-picker",
      bind: {
        valueFormat: "x"
      }
    },
    {
      label: "当前公里数",
      value: "kilometers",
      slotName: "kilometers"
    },
    {
      label: "颜色",
      value: "color",
      slotName: "carColor"
    },
    {
      type: "number",
      label: "专车标识",
      value: "mark",
      widthSize: 1,
      slotName: "mark"
    },
    {
      slotName: "title2",
      widthSize: 1
    }
  ],
  rules: {
    carNumber: [{ required: true, message: "请输入车牌号", trigger: "blur" }],
    type: [{ required: true, message: "请选择车型", trigger: "change" }],
    buyTime: [{ required: true, message: "请选择购入时间", trigger: "change" }],
    kilometers: [{ required: true, message: "请输入公里数", trigger: "blur" }],
    mark: [{ required: true, message: "请选择类型", trigger: "change", validator: validatorMark }]
  }
});
//人员弹框
const personList: any = ref([]); // 详情 name staffId 组成
const personAddRef = ref();
const changePersonChargeIdDialog = () => {
  if (formOpts.formData.specialCarStaffId) {
    personList.value = [{ name: formOpts.formData.specialCarStaffName, staffId: formOpts.formData.specialCarStaffId }];
  } else {
    personList.value = [];
  }
  nextTick(() => {
    personAddRef.value?.openDialog();
  });
};
const staffInfo = (val: any) => {
  formOpts.formData.specialCarStaffName = val.value.map((v: any) => v.name).join("");
  formOpts.formData.specialCarStaffId = val.value.map((v: any) => v.staffId).join("");
};
const refresh = () => {
  //刷新
};
const uploadList = reactive([
  {
    id: 1,
    title: "车辆照片",
    name: "carImage"
  },
  {
    id: 2,
    title: "行驶证照片",
    name: "drivingLicenseImage"
  },
  {
    id: 3,
    title: "行驶证副页",
    name: "drivingLicenseSonImage"
  },
  {
    id: 4,
    title: "运营证照片",
    name: "operationImage"
  }
]);
const emits = defineEmits(["updateData"]);

// 提交form表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    if (props.title === "编辑车辆信息") {
      let editData = cloneDeep(formOpts.formData);
      //   editData.buyTime = Date.parse(formOpts.formData.buyTime);
      if (editData.mark === 101) {
        editData.specialCarStaffId = null;
        editData.specialCarStaffName = null;
      }
      let res = await carEdit(editData);
      if (res.code === 20000) {
        if (res.code === 20000) {
          $ElMessage.success({ message: "修改成功" });
          addForm.value.dialogVisible = false;
          emits("updateData");
        }
      }
    } else {
      let addData = cloneDeep(formOpts.formData);
      //   addData.buyTime = Date.parse(formOpts.formData.buyTime);
      if (addData.mark === 101) {
        addData.specialCarStaffId = null;
        addData.specialCarStaffName = null;
      }
      let res = await carAdd(addData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        addForm.value.dialogVisible = false;
        emits("updateData");
      }
    }
  });
};
const TFormDemo = ref();
const openDialog = () => {
  // formOpts.formData = defaultObj; //新增
  formOpts.formData = {}; // 清空表单数据
  formOpts.formData.mark = 101; // 默认公车
  if (props.title === "编辑车辆信息") {
    formOpts.formData = { ...props.currentRow };
  }
  nextTick(async () => {
    await addForm.value?.openDialog();
    TFormDemo.value.clearValidate();
  });
};
const cancel = () => {
  addForm.value.dialogVisible = false;
};
const getEnums = async () => {
  let enums = [105, 103, 104]; // 枚举数据类型,可用值:102:验证码类型,103:汽车颜色,104:专车标识,105:汽车类型,106:车辆状态,110:派车类型,111:派车状态,112:审批配置等级,113:派车任务详情状态
  Object.keys(enums).forEach(async (item: any) => {
    let res = await enumsList({ enumType: enums[item] });
    if (enums[item] === 105) {
      carTypeOptions.value = res.data.array;
    }
    if (enums[item] === 103) {
      carColorOptions.value = res.data.array;
    }
    if (enums[item] === 104) {
      carMarkOptions.value = res.data.array;
    }
  });
};
onMounted(() => {
  getEnums();
});
defineExpose({ openDialog, cancel });
</script>

<style scoped lang="scss">
.info {
  margin-bottom: 20px;
  height: 12px;
  font-size: 12px;
  font-weight: 700;
  color: #333333;
  line-height: 12px;
}
.carInfo {
  position: relative;
  left: -104px;
  margin-bottom: 20px;
  height: 12px;
  font-size: 12px;
  font-weight: 700;
  color: #333333;
  line-height: 12px;
}
.carInfo-box {
  width: 100%;
  position: relative;
  left: -50px;
  .carInfo-list {
    .carInfo-item {
      text-align: center;
      .upload-title {
        height: 14px;
        font-size: 14px;
        font-weight: 400;
        color: #333333;
        line-height: 14px;
      }
    }
  }
}
</style>
