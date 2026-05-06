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
            <el-icon class="mr5"><CirclePlus /></el-icon>添加司机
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
  </div>
</template>

<script setup lang="ts">
import { cloneDeep } from "lodash";
import { limitsOperator } from "@/utils";
// import { useRouter, useRoute } from "vue-router";
// import { ElMessageBox } from "element-plus";
// const { proxy } = getCurrentInstance() as any;
// const $ElMessage = proxy.$ElMessage;

// const router = useRouter();
// const route = useRoute();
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
const conditionEnter = () => {
  console.log("search");
  // let datas = cloneDeep(data);
  // getList(datas);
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

// const filterNum = (e: any) => {
//   let value = e.replace(/[^\d]/g, ""); // 只能输入数字
//   value = value.replace(/^0+(\d)/, "$1"); // 第一位0开头 0后面为数字 取后面的数字
//   formOpts.formData.kilometers = value;
// };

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
    mark: null // 专车标识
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

const edit = async () => {
  // addForm.value?.openDialog();
  // let res = await carInfo({ carId: item.carId });
  // formOpts.formData = res.data;
  // formOpts.formData.isEdit = true;
};
const del = async () => {
  // try {
  //   await ElMessageBox.confirm("是否确认删除选中的动态？", {
  //     confirmButtonText: "确定",
  //     cancelButtonText: "取消",
  //     type: "warning"
  //   });
  //   await carDel({ carId: item.carId });
  //   $ElMessage.success({
  //     message: "删除成功"
  //   });
  //   getList(null);
  // } catch (error) {
  //   console.error(error);
  // }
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
const getList = async () => {
  // let res = await carList(a);
  // if ((res.code = 20000)) {
  //   postState.table.data = res.data.array;
  //   postState.table.total = res.data?.totalSize;
  postState.table.operator = limitsOperator(cloneDeep(operator));
  // }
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
  getList();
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
