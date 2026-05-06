<template>
  <div class="mailing_address flex-box">
    <div class="post_table flex-box flex-direction-c">
      <t-layout-page class="flex-table">
        <t-layout-page-item>
          <t-table
            ref="singleTableRef"
            class="table"
            :opts="opts"
            row-key="id"
            isTree
            :table="postState.table"
            :default-expand-all="true"
            :columns="postState.table.columns"
            height="100%"
            @radio-change="radioChange"
            :rowClickRadio="true"
            highlight-current-row
            :tree-props="{ children: 'mailingAddressList' }"
            :row-class-name="tableRowClassName"
          >
            <template #title>
              <breadcrumb
                class="breadcrumb"
                :breadcrumbList="[]"
                :breadcrumbTitle="breadcrumbTitle"
                @tab-back="tabBack"
              ></breadcrumb>
              <el-input
                class="mr10"
                v-model="postState.queryData.search"
                style="width: 228px"
                clearable
                placeholder="请输入关键字"
              >
                <template #prefix>
                  <el-icon color="#2E65DF">
                    <Search />
                  </el-icon>
                </template>
              </el-input>
              <el-button @click="conditionEnter" type="primary">搜索</el-button>
              <el-button v-if="stringOperator('739455')" class="add" @click="add()">
                <el-icon class="mr5"><CirclePlus /></el-icon>
                <span>新增</span>
              </el-button>
              <el-button
                v-if="stringOperator('739455')"
                :class="currentRow && currentRow?.id ? 'edit-click' : 'edit'"
                @click="edit()"
              >
                <span>修改</span>
              </el-button>

              <el-button
                v-if="stringOperator('739455')"
                :class="currentRow && currentRow?.id ? 'del-click' : 'del'"
                @click="addressDelete()"
              >
                <span>删除</span>
              </el-button>
            </template>
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
      <dialogCom v-bind="addressDialogProps" :title="addressTitle" ref="addressDialog" :width="'630px'" @submit="submitForm">
        <div class="addressContent">
          <t-form class="tForm" ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts" :widthSize="1" labelWidth="95px">
            <template #organizeId>
              <el-input
                readonly
                style="width: 50%; cursor: pointer"
                v-model="formOpts.formData.organizeName"
                placeholder="请选择"
                @click="changeParentIdDialog"
              ></el-input>
            </template>
            <template #phone>
              <div class="flex-box flex-ver-v">
                <div class="flex-box flex-ver-v" style="width: 35%">
                  <el-input v-model="formOpts.formData.areaCode" placeholder="区号" maxlength="10" />
                  <span class="spaceCharacter" style="width: 5%">-</span>
                </div>
                <el-input style="width: 60%" v-model="formOpts.formData.landLine" placeholder="办公电话" maxlength="10" />
              </div>
            </template>
            <template #rank>
              <el-input v-model="formOpts.formData.rank" placeholder="请输入排序" />
            </template>
          </t-form>
        </div>
      </dialogCom>
    </div>
    <parentIdAddDialog @parent-name="parentName" ref="organizationRef" :type="''"></parentIdAddDialog>
    <dialogCom
      v-bind="addressDialogProps"
      ref="addressDelDialog"
      :customClass="'addressDelDialog'"
      @submit="addressDeleteSubmit"
      title="删除"
    >
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { levelList, mailingAddressAdd, mailingAddressEdit, mailingAddressDelete } from "@/api/workbench/mailingAddress";
import { cloneDeep } from "lodash";
import breadcrumb from "@/components/breadcrumb/index.vue";
import { stringOperator } from "@/utils";
// import { validatNumber10 } from "@/utils/validate";
import dialogCom from "@/components/dialog/index.vue";
import { validatInteger } from "@/utils/validate";
import parentIdAddDialog from "@/views/system/organizationFrame/components/organizationDialog.vue";
import { ElTable } from "element-plus";
import { useRouter } from "vue-router";
import { ref } from "vue";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const addressDialog = ref();
const addressTitle = ref("");
const organizationRef = ref();
const singleTableRef = ref<InstanceType<typeof ElTable>>();
const currentRow: any = ref(null); // 当前选中行
const addressDelDialog = ref();
const addressDialogProps = { footer: true };
const opts = computed(() => {
  return {};
});
const router = useRouter();
const breadcrumbTitle = ref("返回");
const tabBack = () => {
  router.go(-1);
};
// frame_table
const postState = reactive({
  queryData: {
    search: ""
  },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "name", label: "公司名称", width: 300, minWidth: 300 },
      { prop: "address", label: "地址", width: "700%", minWidth: 700 },
      { prop: "zipCode", label: "邮编", width: 100 },
      { prop: "areaCode", label: "区号", width: 100 },
      { prop: "landLine", label: "办公电话", width: 150 },
      { prop: "fax", label: "传真", width: 150 },
      { prop: "serviceHotline", label: "服务热线", width: 150 },
      { prop: "salesOfficePhoneOne", label: "售楼部电话", width: 150 },
      { prop: "salesOfficePhoneTwo", label: "售楼部电话", width: 150 }
    ]
  }
});
const validatIntegerNumber = (rule: any, value: string, callback: any) => {
  if (formOpts.formData.rank && !validatInteger(formOpts.formData.rank)) {
    callback(new Error("请输入正确的排序"));
  } else {
    callback();
  }
};
// 座机号校验 有区号 座机号必填
// const validateLandLine = (rule: any, value: string, callback: any) => {
//   console.log(formOpts.formData.areaCode, formOpts.formData.areaCode.landLine);
//   if (formOpts.formData.areaCode && !validatNumber10(formOpts.formData.areaCode)) {
//     callback(new Error("请输入正确的区号"));
//   } else if (formOpts.formData.landLine && !validatNumber10(formOpts.formData.landLine)) {
//     callback(new Error("请输入正确的座机号"));
//   } else if (formOpts.formData.areaCode && !formOpts.formData.landLine) {
//     callback(new Error("请输入座机号"));
//   } else if (!formOpts.formData.areaCode && formOpts.formData.landLine) {
//     callback(new Error("请输入区号"));
//   } else {
//     callback();
//   }
// };
const fromData = {
  organizeId: null,
  organizeName: "",
  name: "",
  address: "",
  zipCode: "",
  fax: "",
  areaCode: "",
  landLine: "",
  rank: ""
};
// from
const formOpts: any = reactive({
  ref: null,
  formData: {
    organizeId: null,
    organizeName: "",
    name: "",
    address: "",
    zipCode: "",
    fax: "",
    areaCode: "",
    landLine: "",
    rank: ""
  },
  fieldList: [
    {
      label: "上级组织:",
      value: "organizeId",
      slotName: "organizeId"
    },
    { label: "公司名称:", value: "name", bind: { maxlength: 30 }, comp: "el-input", placeholder: "请输入公司名称" },
    { label: "公司地址:", value: "address", comp: "el-input", bind: { maxlength: 100 }, placeholder: "请输入公司地址" },
    { label: "邮编:", value: "zipCode", widthSize: 2, comp: "el-input", bind: { maxlength: 30 }, placeholder: "请输入邮编" },
    { label: "传真:", value: "fax", widthSize: 2, comp: "el-input", bind: { maxlength: 30 }, placeholder: "请输入传真" },
    {
      label: "联系方式:",
      value: "areaCode",
      slotName: "phone",
      widthSize: 2
    },
    {
      label: "服务热线:",
      value: "serviceHotline",
      widthSize: 2,
      comp: "el-input",
      bind: { maxlength: 30 },
      placeholder: "请输入服务热线"
    },
    {
      label: "销售部电话1:",
      value: "salesOfficePhoneOne",
      widthSize: 2,
      comp: "el-input",
      bind: { maxlength: 30, labelWidth: "110px" },
      labelWidth: 110,
      placeholder: "请输入销售部电话1"
    },
    {
      label: "销售部电话2:",
      value: "salesOfficePhoneTwo",
      widthSize: 2,
      comp: "el-input",
      bind: { maxlength: 30 },
      placeholder: "请输入销售部电话2"
    },
    { label: "排序:", value: "rank", widthSize: 1, comp: "el-input", bind: { maxlength: 30 }, slotName: "rank" }
  ],
  rules: {
    organizeId: [{ required: true, message: "请选择上级组织", trigger: "change" }],
    name: [{ required: true, message: "请输入公司名称", trigger: "blur" }],
    address: [{ required: true, message: "请输入公司地址", trigger: "blur" }],
    zipCode: { message: "请输入邮编", trigger: "blur" },
    fax: { message: "请输入传真", trigger: "blur" },
    areaCode: { trigger: "blur" },
    // areaCode: { trigger: "blur", validator: validateLandLine },
    salesOfficePhoneOne: { message: "请输入电话", trigger: "blur" },
    salesOfficePhoneTwo: { message: "请输入电话", trigger: "blur" },
    rank: { message: "请输入排序", trigger: "blur", validator: validatIntegerNumber }
  }
});
const tableRowClassName = ({ row }: { row: any }) => {
  if (row?.multiSortNumber) {
    // 父级 不能选中
    return "cursorForbid";
  } else {
    return "cursorHover";
  }
};
//组织弹框
const changeParentIdDialog = () => {
  organizationRef.value?.openDialog();
};
const parentName = (obj: { id: number; shortName: string }) => {
  formOpts.formData.organizeId = obj.id;
  formOpts.formData.organizeName = obj.shortName;
};
const submitForm = () => {
  formOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let newData = cloneDeep(formOpts.formData);
    // 遍历 newData 的属性，检查是否为 null 或空字符串并进行处理
    for (let key in newData) {
      if (key !== "rank" && newData[key] === "") {
        newData[key] = "\u00a0";
      }
    }
    console.log(newData);
    if (addressTitle.value === "添加") {
      let res = await mailingAddressAdd(newData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "新增成功" });
        addressDialog.value.dialogVisible = false;
        getLevelList();
        currentRow.value = null; // 0819 dialog 置空问题
      }
    }
    if (addressTitle.value === "修改") {
      let res = await mailingAddressEdit(newData);
      if (res.code === 20000) {
        $ElMessage.success({ message: "修改成功" });
        addressDialog.value.dialogVisible = false;
        getLevelList();
        currentRow.value = null; // 0819 dialog 置空问题
      }
    }
  });
};
// 选择单选框
const radioChange = (val: any) => {
  if (!val.multiSortNumber) {
    // 排除 父级
    // 取消或选中
    if (currentRow.value && currentRow.value?.id === val.id) {
      currentRow.value = null;
      singleTableRef.value!.setCurrentRow(null);
    } else {
      singleTableRef.value!.setCurrentRow(val);
      currentRow.value = val;
    }
  } else {
    currentRow.value = null;
    singleTableRef.value!.setCurrentRow(null);
  }
};
/**
 * 构造树型结构数据
 * @param {*} data 数据源
 * @param {*} id id字段 默认 'id'
 * @param {*} parentId 父节点字段 默认 'parentId'
 * @param {*} children 孩子节点字段 默认 'children'
 * @param {*} rootId 根Id 默认 0
 */
const handleTree = (data: any, id: string, parentId: string = "parentId", children: string = "children", rootId: any = null) => {
  id = id || "id";
  parentId = parentId || "parentId";
  // eslint-disable-next-line @typescript-eslint/no-unused-vars
  children = children || "children";
  rootId = rootId || 0;
  //对源数据深度克隆
  const cloneData = cloneDeep(data);
  //循环所有项
  const treeData = cloneData.filter((father: { [x: string]: any; children: any }) => {
    let branchArr = cloneData.filter((child: { [x: string]: any }) => {
      //返回每一项的子级数组
      return father[id] === child[parentId];
    });
    branchArr.length > 0 ? (father.children = branchArr) : "";
    //返回第一层
    return father[parentId] === rootId;
  });
  return treeData != "" ? treeData : data;
};
// 点击查询按钮
const conditionEnter = () => {
  getLevelList();
};
const add = () => {
  addressTitle.value = "添加";
  nextTick(() => {
    formOpts.formData = cloneDeep(fromData);
    addressDialog.value?.openDialog();
  });
};
const edit = () => {
  if (currentRow.value) {
    addressTitle.value = "修改";
    nextTick(async () => {
      formOpts.fromData = cloneDeep(fromData);
      addressDialog.value?.openDialog();
      formOpts.formData = {
        ...currentRow.value
      };
    });
  }
};
const addressDelete = () => {
  if (currentRow.value) {
    addressDelDialog.value?.openDialog();
  }
};
const addressDeleteSubmit = async () => {
  let res = await mailingAddressDelete({ mailingAddressId: currentRow.value.mailingAddressId });
  if (res.code === 20000) {
    $ElMessage.success({
      message: "删除成功"
    });
    addressDelDialog.value.dialogVisible = false;
    getLevelList();
    currentRow.value = null; // 0819 dialog置空问题
  }
};
const getLevelList = async () => {
  let postData = {
    search: postState.queryData.search
  };
  let res = await levelList(postData);
  if (res.code === 20000) {
    postState.table.data = handleTree(res.data.array, "id", "organizeId", "mailingAddressList", null);
    postState.table.total = res.data.totalSize;
  }
};
onMounted(() => {
  getLevelList();
});
</script>

<style scoped lang="scss">
.mailing_address {
  height: 100%;
  width: 100%;
  padding: 10px;
  background: #fff;
  border-radius: 4px;
  :deep(.post_table) {
    width: 100%;
    height: 100%;
    .el-table__indent {
      display: none;
    }
    .cursorForbid {
      background: var(--el-fill-color-light);
    }
    .el-table [class*="el-table__row--level"] .el-table__expand-icon {
      line-height: 12px;
      height: 12px;
    }
    .breadcrumb {
      padding: 0;
      width: auto;
    }
    .name {
      font-weight: 600;
    }
    .right-button {
      width: 95px;
      height: 30px;
      border-radius: 15px;
      border: 1px solid $primary-color;
      text-align: center;
      line-height: 26px;
      cursor: pointer;
      color: $primary-color;
      margin-left: 20px;
      .icon {
        vertical-align: middle;
        margin-right: 4px;
      }
    }
    .header_title {
      margin-left: 0;
      flex: none;
      width: 80%;

      .el-form {
        width: 100%;
      }
    }

    .el-form-item__content {
      justify-content: flex-start;
    }

    .toolbar_top {
      flex: none;
      width: 20%;
    }
    .add {
      width: 80px;
      height: 30px;
      background: $primary-default-color;
      border-radius: 15px;
      border: none;
      span {
        font-weight: 400;
        color: #ffffff;
      }
    }
    .edit,
    .edit-click,
    .del,
    .del-click {
      width: 80px;
      height: 30px;
      background: #ffffff;
      border-radius: 15px;
      span {
        height: 12px;
        font-size: 14px;
        font-weight: 400;
        line-height: 12px;
      }
    }
    .edit {
      cursor: not-allowed;
      border: 1px solid #999;
      span {
        color: #999;
      }
    }
    .edit-click {
      border: 1px solid $primary-default-color;
      background: #ffffff;

      span {
        color: $primary-default-color;
      }
    }
    .del {
      cursor: not-allowed;
      border: 1px solid #999999;
      span {
        height: 12px;
        font-size: 14px;
        font-weight: 400;
        color: #999999;
        line-height: 12px;
      }
    }
    .del-click {
      border: 1px solid #f56c6c;
      span {
        height: 12px;
        font-size: 14px;
        font-weight: 400;
        color: #f56c6c;
        line-height: 12px;
      }
    }
    .post_table .add:hover {
      background: $primary-hover-color;
    }
    .cursorHover {
      cursor: pointer;
    }
  }
  .delText {
    margin: 20px;
    font-size: 16px;
  }
  .addressContent {
    border-radius: 6px;
    background: #fff;
    padding: 10px 10px 10px 0;
  }
}
</style>
