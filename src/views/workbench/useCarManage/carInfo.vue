<template>
  <div class="carManage flex-box flex-direction-c flex1">
    <!-- <div class="head-box">
      <div class="flex-box flex-ver-h-left">
        <div class="flex-box flex-ver-v">
          <div class="icon-back flex-box flex-ver">
            <el-icon class="back" color="#999" @click="toBack"><ArrowLeft /></el-icon>
          </div>
          <span class="ml8">车辆管理</span>
        </div>
      </div>
    </div> -->
    <div class="post_table flex-box flex1 flex-direction-c">
      <div class="flex-box flex-between">
        <div class="flex-box flex-ver-v">
          <!-- <div class="table-title mr10">车辆台账</div> -->
          <div>
            <t-query-condition
              :opts="opts"
              @submit="conditionEnter"
              :isExpansion="true"
              :isShowOpen="false"
              @reset="resetForm"
            ></t-query-condition>
          </div>
        </div>
        <div>
          <el-button type="primary" round @click="addCar()">
            <el-icon class="mr5"><CirclePlus /></el-icon>新增车辆
          </el-button>
        </div>
      </div>
      <t-layout-page class="flex-table">
        <t-layout-page-item>
          <t-table
            :table="postState.table"
            @size-change="handlesSizeChange"
            @page-change="handlesCurrentChange"
            :columns="postState.table.columns"
          >
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
    </div>
    <dialogCom v-bind="DialogProps" ref="addForm" @submit="submitForm" @cancel="cancel">
      <t-layout-page>
        <t-layout-page-item>
          <div class="info mt5 ml6">基本信息</div>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :labelWidth="'110px'">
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
              <el-select v-model="formOpts.formData.mark" placeholder="请选择" clearable>
                <el-option v-for="item in carMarkOptions" :key="item.code" :label="item.intro" :value="item.code"></el-option>
              </el-select>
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
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { enumsList, carAdd, carList, carInfo, carEdit, carDel } from "@/api/workbench/useCarManage";
import { cloneDeep } from "lodash";
import { limitsOperator } from "@/utils";
import dialogCom from "@/components/dialog/index.vue";
import uploadImg from "./components/uploadImg/index.vue";
// import { useRouter, useRoute } from "vue-router";
import { ElMessageBox } from "element-plus";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
// const router = useRouter();
// const toBack = () => {
//   router.push({ path: "/workbench/useCarManage" });
// };
// const route = useRoute();
// const routePath = ref();
// routePath.value = route.path.split("/");
// const breadcrumbTitle = ref("返回");
// const breadcrumbList = reactive([
//   { name: "我的用车", path: `/${routePath.value[1]}/useCarManage` },
//   { name: "车辆管理", path: "" }
// ]);
// const tabBack = (val: any) => {
//   router.push(val.path);
// };
const opts = computed(() => {
  return {
    carNumber: {
      label: "车牌号",
      value: "carNumber",
      comp: "el-input"
    },
    carseries: {
      label: "车系",
      value: "carseries",
      comp: "el-input"
    }
  };
});
// 查询
const conditionEnter = (data: any) => {
  let datas = cloneDeep(data);
  getList(datas);
};
// 重置
const resetForm = () => {
  postState.table.currentPage = 1;
  postState.table.pageSize = 20;
};
// 新增车辆
const addForm = ref();
const addCar = async () => {
  formOpts.formData = {};
  await addForm.value?.openDialog();
  TFormDemo.value.resetFields();
};
// 新增车辆dialog
const DialogProps = { title: "新增车辆", footer: true, width: "800px", footerBtnText: "保存" };

const filterNum = (e: any) => {
  let value = e.replace(/[^\d]/g, ""); // 只能输入数字
  value = value.replace(/^0+(\d)/, "$1"); // 第一位0开头 0后面为数字 取后面的数字
  formOpts.formData.kilometers = value;
};
const fetchEnumList = async (enumType: Number, optionsRef: any) => {
  let res = await enumsList({ enumType });
  if (res.code === 20000) {
    optionsRef.value = res.data.array;
  }
};
const carTypeOptions = ref();
const getCarTypeList = () => fetchEnumList(105, carTypeOptions);
const carColorOptions = ref();
const getCarColorList = () => fetchEnumList(103, carColorOptions);
const carMarkOptions = ref();
const getCarMarkList = () => fetchEnumList(104, carMarkOptions);

// 提交form表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;

    if (formOpts.formData.isEdit) {
      let editData = cloneDeep(formOpts.formData);
      editData.buyTime = Date.parse(formOpts.formData.buyTime);
      let res = await carEdit(editData);
      if (res.code === 20000) {
        if (res.code === 20000) {
          $ElMessage.success({ message: "修改成功" });
          addForm.value.dialogVisible = false;
        }
      }
    } else {
      let addData = cloneDeep(formOpts.formData);
      addData.buyTime = Date.parse(formOpts.formData.buyTime);
      let res = await carAdd(addData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        addForm.value.dialogVisible = false;
      }
    }
    getList(null);
  });
};
const cancel = () => {
  addForm.value.dialogVisible = false;
};
const TFormDemo: any = ref<HTMLElement | null>(null);
const formOpts: any = reactive({
  ref: null,
  formData: {
    isEdit: null,
    carId: null,
    carNumber: null, // 车牌号
    // companyId: null, // 所属组织
    type: null, // 车型
    brand: null, // 品牌
    carseries: null, // 车系
    buyTime: null, // 购入时间
    kilometers: null, // 当前公里数
    color: null, // 颜色
    mark: null, // 专车标识
    carImage: null, // 车辆照片
    drivingLicenseImage: null, // 行驶证正页照片
    drivingLicenseSonImage: null, // 行驶证副页照片
    operationImage: null // 运营证
  },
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
      label: "品牌",
      value: "brand",
      type: "input",
      comp: "el-input",
      bind: { maxlength: 10 }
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
      comp: "el-date-picker"
    },
    {
      label: "当前公里数",
      value: "kilometers",
      slotName: "kilometers"
      //   type: "input",
      //   comp: "el-input"
    },
    {
      label: "颜色",
      value: "color",
      slotName: "carColor"
    },
    {
      label: "专车标识",
      value: "mark",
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
    kilometers: [{ required: true, message: "请输入公里数", trigger: "blur" }]
  }
});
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
const edit = async (item: any) => {
  addForm.value?.openDialog();
  let res = await carInfo({ carId: item.carId });
  formOpts.formData = res.data;
  formOpts.formData.isEdit = true;
};
const del = async (item: any) => {
  try {
    await ElMessageBox.confirm("是否确认删除选中的动态？", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning"
    });
    await carDel({ carId: item.carId });
    $ElMessage.success({
      message: "删除成功"
    });
    getList(null);
  } catch (error) {
    console.error(error);
  }
};
// 表格操作
let operator = [
  {
    code: true,
    text: "编辑",
    fun: edit
  },
  {
    code: true,
    text: "删除",
    fun: del
  }
];

const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  //   getNewsList("");
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  //   getNewsList("");
};
const getList = async (a: any) => {
  let res = await carList(a);
  if ((res.code = 20000)) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
const postState = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "carNumber", label: "车牌", slotName: "" },
      { prop: "CarTypeIntro", label: "车型" },
      { prop: "carseries", label: "车系" },
      { prop: "CarColorIntro", label: "颜色" },
      { prop: "CarMarkIntro", label: "专车标识" }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作"
    }
  }
});
onMounted(() => {
  getList(null);
  getCarTypeList();
  getCarColorList();
  getCarMarkList();
});
</script>

<style scoped lang="scss">
.carManage {
  padding: 15px 20px 20px 20px;
  height: 100%;
  background: #fff;
  border-radius: 6px;
  .head-box {
    margin-bottom: 20px;
    width: 100%;
    .icon-back {
      cursor: pointer;
      width: 26px;
      height: 26px;
      background: #ffffff;
      border-radius: 4px;
      border: 1px solid #e9e9e9;
    }
    span {
      height: 16px;
      font-size: 16px;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
    }
  }
  .table-title {
    height: 16px;
    font-size: 16px;
    font-weight: 600;
    color: #333333;
    line-height: 16px;
  }
  .t-query-condition.el-form {
    display: flex;
    flex: none;
  }
  .table-title {
    height: 16px;
    font-size: 16px;
    font-weight: 600;
    color: #333333;
    line-height: 16px;
  }
  :deep(.post_table) {
    width: 100%;
    height: 100%;
    .t-table {
      margin-top: 10px;
    }
    .t-table .header_wrap {
      display: none;
    }
    .el-form-item__label {
      display: none;
    }
    .t-table .header_wrap .header_title {
      margin-left: 0;
      margin-bottom: 25px;
      padding: 0;
    }
  }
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
}
</style>
