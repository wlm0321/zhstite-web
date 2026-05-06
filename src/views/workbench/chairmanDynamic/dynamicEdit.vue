<template>
  <div class="dynamic flex-box flex-direction-c">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <div class="post_table flex-box flex-between">
      <div class="w80Per">
        <t-query-condition
          :opts="opts"
          @submit="conditionEnter"
          @keyup.enter="conditionEnter"
          @reset="resetFrom"
          :isExpansion="true"
          :isShowOpen="false"
        ></t-query-condition>
      </div>

      <div>
        <el-button round type="primary" @click="toAdd" v-if="stringOperator('042806')"
          ><el-icon class="mr5"><CirclePlus /></el-icon>新增</el-button
        >
      </div>
    </div>
    <div class="flex-box flex-between">
      <div class="radioBox">
        <radio-button v-model:btnDefault="btnDefault" :radioGroupList="radioGroupList" @change-btn="changeBtn"></radio-button>
      </div>
      <div class="flex-box flex-ver">
        <div v-if="stringOperator('874906')" round class="right-button mt24 copyBtn flex-box flex-ver" @click="openCopyDialog()">
          <span class="font14">复制权限配置</span>
        </div>

        <div
          round
          :class="chosenIds.length > 0 ? 'true-button mt24' : 'right-button mt24'"
          @click="openHide()"
          v-if="stringOperator('641247')"
        >
          <span class="font14 flex-box flex-ver">批量隐藏</span>
        </div>
      </div>
    </div>
    <t-layout-page class="flex-table">
      <t-layout-page-item>
        <t-table
          ref="dynamicEdit"
          :stripe="true"
          :table="postState.table"
          @size-change="handlesSizeChange"
          @page-change="handlesCurrentChange"
          :columns="postState.table.columns"
          @selection-change="selectionChange"
          :row-key="getRowKey"
        >
          <template #title="{ scope }">
            <div class="flex-box">
              <div v-if="scope?.row.top === 1" class="top flex-box flex-ver">置顶</div>
              <div class="text-ellipsis">{{ scope?.row.title }}</div>
            </div>
          </template>
        </t-table>
      </t-layout-page-item>
    </t-layout-page>
    <dialogCom v-bind="DialogProps" ref="hideForm" class="hide" @submit="submitForm" @cancel="cancel" @close="closeForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="TFormDemo" v-model="formOpts.ref" :formOpts="formOpts">
            <template #changeHide>
              <div>
                <el-radio-group v-model="formOpts.formData.hide" class="ml10" @change="empty">
                  <el-radio :value="0" size="large">显示</el-radio>
                  <el-radio :value="1" size="large">隐藏</el-radio>
                </el-radio-group>
              </div>
            </template>
            <template #changePerson>
              <el-input
                style="width: 60%"
                class="ml10"
                v-model="formOpts.formData.publishStaffName"
                readonly
                placeholder="请选择"
                :disabled="formOpts.formData.hide === 0"
                @click="openDialog"
              ></el-input>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <personAddDialog :code="124489" @staffinfo="staffInfo" :personList="personList" ref="personAddRef"></personAddDialog>
    <!-- 复制权限弹框 -->
    <copyDialog ref="copyDialogRef" title="复制权限配置" dialogType="董事长动态" :copy-data="CopyData"> </copyDialog>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>
<script setup lang="ts">
import { useRouter, useRoute } from "vue-router";
import breadcrumb from "@/components/breadcrumb/index.vue";
import dialogCom from "@/components/dialog/index.vue";
import radioButton from "@/components/radioButton/index.vue";
import personAddDialog from "./components/personAddDialog.vue";
import moment from "moment";
import { limitsOperator, stringOperator } from "@/utils";
import {
  trendsOfChairman,
  ChairmanPublish,
  ChairmanDelete,
  ChairmanUnPublish,
  ChairmanRecover,
  batchHide,
  configPrivilegeInfo
} from "@/api/chairman";
import copyDialog from "./components/copyDialog.vue";
import { cloneDeep } from "lodash";
import { parseTime } from "@/utils";
const route = useRoute();
const routePath = ref();
const hideForm = ref();
const chosenIds = ref("");
const dynamicEdit: any = ref<HTMLElement | null>(null);
routePath.value = route.path.split("/");
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const router = useRouter();
const personList: any = ref([]);
const personAddRef = ref();
const TFormDemo: any = ref<HTMLElement | null>(null);
//复制权限配置
const copyDialogRef = ref();
const CopyData: any = ref();
const openCopyDialog = async () => {
  let res = await configPrivilegeInfo();
  if (res.code === 20000) {
    CopyData.value = res.data;
    nextTick(() => {
      copyDialogRef.value.openDialog();
    });
  }
};
// 预览
const preview = (item: any) => {
  const url = router.resolve({
    path: `/${routePath.value[1]}/chairmanDynamic/dynamicInfo`,
    query: { trendsOfChairmanId: item.trendsOfChairmanId }
  });
  window.open(url.href, "_blank");
};
// 编辑
const edit = (item: any) => {
  router.push({
    path: `/${routePath.value[1]}/chairmanDynamic/dynamicAdd`,
    query: { trendsOfChairmanId: item.trendsOfChairmanId }
  });
};
// 发布
const release = (item: any) => {
  ChairmanPublish({ trendsOfChairmanId: item.trendsOfChairmanId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "发布成功" });
      getTrendsOfChairman("");
    }
  });
};
// 取消发布
const cancelRelease = (item: any) => {
  ChairmanUnPublish({ trendsOfChairmanId: item.trendsOfChairmanId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "取消成功" });
      getTrendsOfChairman("");
    }
  });
};
const del = (item: any) => {
  if (item.trendsOfChairmanId) {
    trendsOfChairmanId.value = item.trendsOfChairmanId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const trendsOfChairmanId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    trendsOfChairmanId: trendsOfChairmanId.value
  };
  let res = await ChairmanDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    trendsOfChairmanId.value = null;
    delDialog.value.dialogVisible = false;
    getTrendsOfChairman("");
  }
};

// 恢复
const restore = (item: any) => {
  ChairmanRecover({ trendsOfChairmanId: item.trendsOfChairmanId }).then((res: any) => {
    if (res.code === 20000) {
      $ElMessage.success({ message: "恢复成功" });
      getTrendsOfChairman("");
    }
  });
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getTrendsOfChairman("");
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getTrendsOfChairman("");
};

const formOpts: any = reactive({
  ref: null,
  formData: {
    hide: 0,
    openStaffIds: ""
  },
  fieldList: [
    {
      label: "显示/隐藏",
      value: "hide",
      widthSize: 1,
      slotName: "changeHide"
    },
    {
      label: "显示人",
      value: "publishStaffName",
      widthSize: 1,
      slotName: "changePerson"
    }
  ],
  operatorList: [],
  rules: {
    hide: [{ required: true, message: "请选择", trigger: "change" }]
  },
  // 相关列表
  listTypeInfo: {}
});
// 显示/隐藏弹框
const openHide = () => {
  if (chosenIds.value.length > 0) {
    hideForm.value?.openDialog();
    formOpts.formData.hide = 0;
    formOpts.formData.openStaffIds = "";
    formOpts.formData.publishStaffName = "";
  } else {
    $ElMessage.warning({ message: "请选择隐藏数据" });
  }
};
const staffInfo = (val: any) => {
  formOpts.formData.publishStaffName = val.value.map((v: any) => v.name);
  formOpts.formData.openStaffIds = val.value.map((v: any) => v.staffId);
};
const openDialog = () => {
  personAddRef.value?.openDialog();
};
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "董事长动态", path: `/${routePath.value[1]}/chairmanDynamic` },
  { name: "董事长动态管理", path: "" }
]);
const btnDefault = ref("全部");
// 状态
const radioGroupList = reactive([
  { label: "全部", value: "" },
  { label: "已发布" },
  { label: "待发布" },
  { label: "草稿" },
  { label: "回收站" }
]);
const trendsOfChairmanStatus = ref<number | string>("");
const DialogProps = computed(() => {
  return {
    title: "显示/隐藏",
    footer: true,
    width: "500px",
    footerBtnText: "确认"
  };
});
// 提交隐藏
const submitForm = async () => {
  formOpts.ref.validate(async (valid: any) => {
    console.log(valid);
    if (!valid) return;
    console.log("人员", formOpts.formData.openStaffIds, "显示", formOpts.formData.hide, "动态id", chosenIds.value);
    let params = {
      openStaffIds: formOpts.formData.openStaffIds,
      hide: formOpts.formData.hide,
      trendsOfChairmanIds: chosenIds.value
    };
    let res = await batchHide(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "修改成功" });
      formOpts.formData = {};
      hideForm.value.dialogVisible = false;
      dynamicEdit.value.clearSelection();
      chosenIds.value = "";
      // formOpts.formData.hide = 0;
      TFormDemo.value.clearValidate();
      getTrendsOfChairman("");
    }
  });
};
const cancel = async () => {
  // formOpts.formData.hide = "";
  // formOpts.formData.openStaffIds = "";
  formOpts.formData.hide = 0;
  formOpts.formData.openStaffIds = "";
  formOpts.formData.publishStaffName = "";
  if (formOpts.formData.hide !== "") {
    await TFormDemo.value.clearValidate();
  }
};
const empty = () => {
  if (formOpts.formData.hide === 0) {
    formOpts.formData.openStaffIds = "";
    formOpts.formData.publishStaffName = "";
  }
};
const closeForm = async () => {
  formOpts.formData.hide = 0;
  formOpts.formData.openStaffIds = "";
  formOpts.formData.publishStaffName = "";
  if (formOpts.formData.hide !== "") {
    await TFormDemo.value.clearValidate();
  }
};
const tabBack = (val: any) => {
  router.push(val.path);
};
// 动态状态
const changeBtn = (accept: any) => {
  switch (accept) {
    case "全部":
      trendsOfChairmanStatus.value = "";
      break;
    case "已发布":
      trendsOfChairmanStatus.value = 103;
      break;
    case "待发布":
      trendsOfChairmanStatus.value = 102;
      break;
    case "草稿":
      trendsOfChairmanStatus.value = 101;
      break;
    case "回收站":
      trendsOfChairmanStatus.value = 104;
      break;
  }
  postState.table.currentPage = 1;
  getTrendsOfChairman(postState.queryData);
};
// 操作
let operator = [
  {
    text: "预览",
    code: true,
    fun: preview
  },
  {
    text: "编辑",
    code: "002132",
    fun: edit,
    noshow: [{ key: "TrendsOfChairmanStatusIntro", val: ["已发布", "已删除"] }]
  },
  {
    text: "发布",
    code: "202079",
    fun: release,
    noshow: [{ key: "TrendsOfChairmanStatusIntro", val: ["已发布", "草稿", "已删除"] }]
  },
  {
    text: "删除",
    fun: del,
    type: "danger",
    code: "209211",
    noshow: [{ key: "TrendsOfChairmanStatusIntro", val: ["已发布", "已删除"] }]
  },
  {
    text: "取消发布",
    code: "678742",
    fun: cancelRelease,
    noshow: [{ key: "TrendsOfChairmanStatusIntro", val: ["草稿", "已删除", "待发布"] }]
  },
  {
    text: "恢复",
    code: "335909",
    fun: restore,
    noshow: [{ key: "TrendsOfChairmanStatusIntro", val: ["已发布", "草稿", "待发布"] }]
  }
];
// 列表数据
const postState = reactive({
  queryData: {
    fromTime: null, // 时间
    title: null // 标题
  },
  table: {
    firstColumn: { type: "selection", isPaging: true, fixed: true },
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "title", label: "标题", slotName: "title" },
      { prop: "publishStaffName", label: "创建人", width: 100 },
      { prop: "createTime", label: "添加时间" },
      { prop: "publishTime", label: "发布时间" },
      { prop: "PortalTypeIntro", label: "发布范围", width: 100 },
      { prop: "TrendsOfChairmanStatusIntro", label: "状态", width: 100 },
      { prop: "hide", label: "显示/隐藏" }
    ],
    // 操作
    operator: [],
    // 操作列样式
    operatorConfig: {
      label: "操作"
    }
  }
});

const opts = computed(() => {
  return {
    fromTime: {
      label: "",
      placeholder: "请选择日期",
      comp: "el-date-picker",
      labelWidth: "80px"
    },
    title: {
      label: "",
      comp: "el-input",
      placeholder: "请输入关键词",
      labelWidth: "0px"
    }
  };
});
// 批量选择
const selectionChange = (val: any) => {
  chosenIds.value = val.map((item: any) => item.trendsOfChairmanId);
};
const getRowKey = (row: any) => {
  return row.id;
};
const toAdd = () => {
  router.push(`/${routePath.value[1]}/chairmanDynamic/dynamicAdd`);
};
const resetFrom = () => {
  postState.table.currentPage = 1;
  postState.table.pageSize = 10;
};
// 点击查询按钮
const conditionEnter = (data: any) => {
  postState.table.currentPage = 1;
  postState.queryData = { ...data, fromTime: Date.parse(data.fromTime) };
  getTrendsOfChairman(data);
};
// 获取列表
const getTrendsOfChairman = (data: any) => {
  let params = {
    ...data,
    fromTime: postState.queryData.fromTime || null,
    toTime: postState.queryData.fromTime ? moment(postState.queryData.fromTime).endOf("day").valueOf() : null,
    page: postState.table.currentPage,
    size: postState.table.pageSize,
    trendsOfChairmanStatus: trendsOfChairmanStatus.value
  };
  console.log(params);
  trendsOfChairman(params).then((res: any) => {
    const aList = res.data?.array.map((item: any) => {
      return {
        ...item,
        publishTime: parseTime(item.publishTime, "{y}-{m}-{d}"),
        createTime: parseTime(item.createTime, "{y}-{m}-{d} {h}:{i}"),
        hide: item.hide === 0 ? "显示" : "隐藏"
      };
    });
    postState.table.data = aList;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  });
};
onActivated(() => {
  getTrendsOfChairman(postState.queryData);
});
</script>

<style scoped lang="scss">
.breadcrumb {
  padding: 20px 0px 0px 0px;
}
.dynamic {
  height: 100%;
  position: relative;
  background: #fff;
  padding: 0px 20px 20px 20px;
  border-radius: 6px;

  .top {
    border-radius: 3px;
    width: 30px;
    height: 20px;
    background: #ff3b30;
    color: #fff;
    font-size: 12px;
    margin-right: 5px;
    min-width: 28px;
  }

  // 导航栏添加
  .add-pic {
    position: relative;
    width: 16px;
    height: 16px;
  }

  .t-query-condition.el-form {
    flex: none;
  }

  .header_title {
    margin: 0;
    padding: 0;
  }

  .add-box {
    position: absolute;
    right: 20px;
    top: 18px;
  }

  :deep(.post_table) {
    width: 100%;
    margin-top: 16px;
    .btn {
      margin-left: 2px;
    }

    .t-table .header_wrap {
      margin-bottom: 35px;
    }
  }
}
:deep(.t_layout_page) {
  .header_wrap {
    display: none;
  }
  .el-table {
    margin-top: 14px;
  }
}
.radioBox {
  .radioButton {
    padding-left: 0;
  }
}
.true-button {
  width: 95px;
  height: 30px;
  border-radius: 15px;
  border: 1px solid $primary-color;
  text-align: center;
  line-height: 26px;
  cursor: pointer;
  background: $primary-color;
  color: #fff;
  margin-left: 20px;
}
.right-button {
  width: 95px;
  height: 30px;
  border-radius: 15px;
  border: 1px solid $primary-color;
  text-align: center;
  line-height: 30px;
  cursor: pointer;
  margin-left: 20px;
}
.copyBtn {
  width: 110px;
}
.hide {
  .hide-c {
    background: #fff;
    padding: 10px 20px 20px 20px;
  }
}
:deep(.el-form-item__error) {
  margin-left: 15px;
}
</style>
