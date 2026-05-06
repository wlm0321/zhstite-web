<template>
  <div class="cooperativeCompany flex-box flex-direction-c" ref="cooperativeCompanyRef">
    <div class="flex-box flex-between search-box">
      <div class="w75Per">
        <t-query-condition
          :formOpts="postState"
          :opts="opts"
          @submit="conditionEnter"
          :isExpansion="true"
          :isShowOpen="false"
          @reset="resetForm"
        >
        </t-query-condition>
      </div>
      <div>
        <el-button v-if="stringOperator('328230')" type="primary" round @click="add()">
          <el-icon class="mr5"><CirclePlus /></el-icon>新增
        </el-button>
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
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
  </div>
  <!-- 添加dialog -->
  <dialogCom v-bind="DialogProps" ref="applyUseCarRef" @submit="submitForm" @cancel="cancel">
    <t-layout-page>
      <t-layout-page-item>
        <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts">
          <template #typeSlot>
            <el-select v-model="formOpts.formData.cooperateTypes" multiple placeholder="请选择">
              <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </template>
        </t-form>
      </t-layout-page-item>
    </t-layout-page>
  </dialogCom>
</template>

<script setup lang="ts">
import dialogCom from "@/components/dialog/index.vue";
import {
  cooperateCompanyList,
  cooperateCompanyAdd,
  cooperateCompanyDel,
  cooperateCompanyInfo,
  cooperateCompanyEdit
} from "@/api/workbench/useCarManage";
import { cloneDeep } from "lodash";
import { ElMessageBox } from "element-plus";
import { limitsOperator, stringOperator } from "@/utils";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const cooperativeCompanyRef = ref();
// 筛选条件
const opts = computed(() => {
  return {
    name: {
      label: "公司名称",
      placeholder: "请输入公司名称",
      labelWidth: "80px",
      comp: "el-input"
    }
  };
});
// 查询
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.table.formData = { ...data };
  getList();
};
// 重置
const resetForm = () => {
  postState.table.currentPage = 1;
};

// 添加dialog
const add = () => {
  formOpts.formData = {};
  applyUseCarRef.value?.openDialog();
};
const applyUseCarRef = ref();
const DialogProps = ref({ title: "公司新增", footer: true, footerBtnText: "提交" });
// 提交dialog表单
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = cloneDeep(formOpts.formData);
    // 添加
    if (!params.cooperateCompanyId) {
      let res = await cooperateCompanyAdd(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "添加成功" });
        applyUseCarRef.value.dialogVisible = false;
      }
    } else {
      // 编辑
      let res = await cooperateCompanyEdit(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "编辑成功" });
        applyUseCarRef.value.dialogVisible = false;
      }
    }
    getList();
  });
};
const cancel = () => {
  applyUseCarRef.value.dialogVisible = false;
};
const typeOptions = [
  { label: "维修", value: 101 },
  { label: "保养", value: 102 },
  { label: "加油", value: 103 },
  { label: "保险", value: 104 },
  { label: "其他", value: 105 }
];
const formOpts: any = reactive({
  ref: null,
  formData: {
    name: null, // 公司名称
    cooperateTypes: [], // 合作类型
    contactName: null,
    contactPhone: null
  },
  fieldList: [
    {
      label: "公司名称",
      value: "name",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: () => {
        return {
          maxlength: 50
        };
      }
    },
    {
      label: "合作类型",
      value: "cooperateTypes",
      widthSize: 1,
      slotName: "typeSlot"
    },
    {
      label: "联系人",
      value: "contactName",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: () => {
        return {
          maxlength: 30
        };
      }
    },
    {
      label: "联系方式",
      value: "contactPhone",
      type: "input",
      comp: "el-input",
      widthSize: 1,
      bind: () => {
        return {
          maxlength: 30
        };
      }
    }
  ],
  rules: {
    name: [{ required: true, message: "请输入公司名称", trigger: "blur" }],
    cooperateTypes: [{ required: true, message: "请选择合作类型", trigger: "change" }]
  }
});

//table
// 选择当前展示的总页码
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getList();
};
// 选择当前页码
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getList();
};
// 操作-编辑
const edit = (row: any) => {
  if (row.cooperateCompanyId) {
    getInfo(row.cooperateCompanyId);
    applyUseCarRef.value?.openDialog();
  }
};
// 操作-删除
const del = (row: any) => {
  ElMessageBox.confirm("确定删除吗?", "提示", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning"
  }).then(async () => {
    let postData = {
      cooperateCompanyId: row.cooperateCompanyId
    };
    let data = await cooperateCompanyDel(postData);
    if (data.code === 20000) {
      $ElMessage.success({
        message: "删除成功"
      });
      getList();
    }
  });
};
const postState: any = reactive({
  table: {
    total: 0,
    currentPage: 1,
    firstColumn: { type: "index", fixed: true },
    pageSize: 20,
    formData: {
      // organizeId: null,
      staffName: null
    },
    data: [],
    // 表头数据
    columns: [
      { prop: "name", label: "公司名称" },
      { prop: "contactName", label: "公司联系人" },
      { prop: "contactPhone", label: "联系方式" },
      {
        prop: "cooperateTypes",
        label: "合作类型",
        render: (row: any) => {
          const type: any = {
            101: "维修",
            102: "保养",
            103: "加油",
            104: "保险",
            105: "其他"
          };
          return h(
            "div",
            {},
            {
              default: () =>
                row
                  ?.map((item: any) => {
                    if (type[item]) {
                      return type[item];
                    }
                    return item;
                  })
                  ?.join(",")
            }
          );
        }
      }
    ],
    // 操作
    operator: [],
    operatorConfig: {
      label: "操作",
      width: 180
    }
  }
});
let operator = [
  {
    code: "328231",
    text: "编辑",
    // noshow: [{ key: "carId", val: [null] }],
    fun: edit
  },
  {
    code: "328232",
    text: "删除",
    // show: { key: "carId", val: [null] },
    fun: del
  }
];
const getInfo = async (id: any) => {
  let params = {
    cooperateCompanyId: id
  };
  let res = await cooperateCompanyInfo(params);
  if (res.code === 20000) {
    formOpts.formData = res.data;
    console.log(formOpts.formData);
  }
};
const getList = async () => {
  let postData = { ...postState.table.formData, page: postState.table.currentPage, size: postState.table.pageSize };
  let res = await cooperateCompanyList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data?.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
.cooperativeCompany {
  width: 100%;
  height: 100%;
  :deep(.search-box .el-form) {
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
}
</style>
