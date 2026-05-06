<template>
  <div class="help flex-box flex-direction-c" ref="helpRef">
    <!-- back -->
    <div class="flex-box flex-between flex-ver-v headerBox">
      <!-- <breadcrumb
        class="breadcrumb"
        :breadcrumbList="breadcrumbList"
        :breadcrumbTitle="breadcrumbTitle"
        @tab-back="tabBack"
      ></breadcrumb> -->
      <div class="headLine flex-box flex-ver">中天控股统一化门户平台操作指引</div>
      <!-- search -->
      <div class="flex-box">
        <el-input
          class="search search-border"
          clearable
          style="width: 228px"
          @keyup.enter="search"
          v-model="searchName"
          @clear="search"
          placeholder="请输入关键字"
        >
          <template #prefix>
            <el-icon color="#004A9A">
              <Search />
            </el-icon>
          </template>
        </el-input>
        <el-button class="ml8" type="primary" @click="search">搜索</el-button>
        <!-- v-if="stringOperator('')" -->
        <uploadOne
          :slotName="'trigger'"
          v-model:imgUrl="imageUrl"
          :class="'help-upload'"
          @change-img-list="addUpload"
          v-if="stringOperator('392755')"
        >
          <div class="right-button">
            <svgIcon icon-class="icon-zh_setting" class="up-icon mr4"> </svgIcon>
            <span class="font14">文档上传管理</span>
          </div>
        </uploadOne>
      </div>
    </div>
    <!-- content -->
    <div class="flex-box flex-direction-c content">
      <!-- headLine -->
      <div class="hint">请在下列附件中下载相应的操作手册</div>
      <div class="scrollList flex1 flex-box">
        <t-layout-page class="flex-table">
          <t-layout-page-item>
            <t-table
              ref="helpTableRef"
              :stripe="true"
              :table="postState.table"
              :columns="postState.table.columns"
              :row-key="getRowKey"
              @size-change="handlesSizeChange"
              @page-change="handlesCurrentChange"
            >
              <template #title="{ scope }">
                <div class="flex-box">
                  <div class="text-ellipsis">{{ scope?.row.attach?.name }}</div>
                </div>
              </template>
              <template #size="{ scope }">
                <div class="flex-box">
                  <div class="text-ellipsis">{{ filterUnit(scope?.row.attach?.fileSize || 0) }}</div>
                </div>
              </template>
              <template #createTime="{ scope }">
                <div class="flex-box">
                  <div class="text-ellipsis">
                    {{ scope?.row?.createTime ? parseTime(scope?.row.createTime, "{y}-{m}-{d}") : "" }}
                  </div>
                </div>
              </template>
            </t-table>
          </t-layout-page-item>
        </t-layout-page>
      </div>
    </div>
    <dialogCom v-bind="delDialogProps" ref="delDialog" :customClass="'delDialog'" @submit="deleteSubmit" title="删除">
      <div class="delText flx-center">是否删除？</div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { stringOperator } from "@/utils";
import dialogCom from "@/components/dialog/index.vue";
// import breadcrumb from "@/components/breadcrumb/index.vue";
import { filterUnit, parseTime, downloadRes, exportStatement } from "@/utils/index";
// import { useRouter } from "vue-router";
import { helpCenterAttachList, helpCenterAttachAdd, helpCenterAttachDelete } from "@/api/help/index";
import { limitsOperator } from "@/utils";
import uploadOne from "@/components/uploadOne/index.vue";
import { cloneDeep } from "lodash";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
// const router = useRouter();
const helpRef = ref();
// const breadcrumbList = reactive([
//   { name: "门户首页", path: "/workbench" },
//   { name: "帮助中心", path: "" }
// ]);
const searchName = ref(null);
// const breadcrumbTitle = ref("返回");
// const tabBack = (val: any) => {
//   router.push(val.path);
// };
const getRowKey = (row: any) => {
  return row.id;
};
const imageUrl = ref();
const search = () => {
  postState.table.currentPage = 1;
  getHelpCenterAttachList();
};
const deleteFile = async (row: any) => {
  if (row.helpCenterAttachId) {
    helpCenterAttachId.value = row.helpCenterAttachId;
    delDialog.value?.openDialog();
  }
};
const delDialog = ref();
const helpCenterAttachId = ref();
const delDialogProps = { footer: true };
const deleteSubmit = async () => {
  let postData = {
    helpCenterAttachId: helpCenterAttachId.value
  };
  let res = await helpCenterAttachDelete(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "删除成功" });
    helpCenterAttachId.value = null;
    delDialog.value.dialogVisible = false;
    getHelpCenterAttachList();
  }
};

const exportNotify = ref(); // Notification 通知
let exportTimer = ref(); //定时开关
// let exportLoading = ref(false);

const download = (row: any) => {
  exportNotify.value = exportStatement("提示", "warning", true, 2000, closeExport, "bottom-right", "正在下载中");
  exportTimer.value = setTimeout(async () => {
    downloadRes(row.attach.url, row.attach.name);
  }, 200);
};
const closeExport = () => {
  exportNotify.value.close();
  clearInterval(exportTimer.value);
};
const viewVersion = (val: any) => {
  let accept = [".doc", ".docx", ".txt", ".xls", ".xlsx"];
  let ifOffice: any = accept.filter((item: any) => val.attach.url.indexOf(item) !== -1);
  console.log(ifOffice, "ifOffice");
  if (ifOffice.length > 0) {
    window.open("https://view.officeapps.live.com/op/view.aspx?src=" + encodeURIComponent(val.attach.url));
  } else {
    window.open(val.attach.url, "_blank");
  }
};
// 列表数据
const postState = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20,
    data: [],
    // 表头数据
    columns: [
      { prop: "title", label: "标题", slotName: "title" },
      { prop: "size", label: "大小", width: 100, slotName: "size" },
      { prop: "createTime", label: "上传时间", width: 120, slotName: "createTime" }
    ],
    // 操作
    operator: [],
    // 操作列样式
    operatorConfig: {
      label: "操作",
      width: 140
    }
  }
});
let operator = [
  {
    code: true,
    text: "预览",
    fun: viewVersion
  },
  {
    code: true,
    text: "下载",
    fun: download
  },
  {
    text: "删除",
    code: "392755",
    fun: deleteFile
  }
];

const getHelpCenterAttachList = async () => {
  let postData = {
    name: searchName.value,
    page: postState.table.currentPage,
    size: postState.table.pageSize
  };
  let res = await helpCenterAttachList(postData);
  if (res.code === 20000) {
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
    postState.table.operator = limitsOperator(cloneDeep(operator));
  }
};
const addUpload = async (row: any) => {
  let postData = {
    attach: {
      name: row.name,
      url: row.url,
      fileSize: row.size
    }
  };
  let res = await helpCenterAttachAdd(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "上传成功" });
    getHelpCenterAttachList();
  }
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getHelpCenterAttachList;
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getHelpCenterAttachList();
};
onMounted(() => {
  getHelpCenterAttachList();
});
</script>

<style scoped lang="scss">
.help {
  width: 100%;
  margin: auto;
  padding: 5px;
  background: var(--el-color-white);
  border-radius: 6px;
  height: calc(100% - 10px);
  overflow: hidden;
  .headerBox {
    padding: 10px 20px 10px 16px;
  }
  .breadcrumb {
    padding: 0;
  }
  .headLine {
    // margin-left: 20px;
    color: #333333;
    line-height: 16px;
    height: 26px;
    font-size: 18px;
    font-weight: 700;
    // border-bottom: 1px solid #e6eef7;
  }
  .content {
    flex: 1;
    .hint {
      font-weight: 400;
      font-size: 12px;
      color: #999999;
      line-height: 12px;
      height: 12px;
      margin: 5px 0 5px 20px;
    }
  }
  .help-upload {
    width: 120px;
    margin-left: 20px;
  }
  .right-button {
    width: 120px;
    height: 30px;
    border-radius: 15px;
    border: 1px solid $primary-color;
    text-align: center;
    line-height: 30px;
    cursor: pointer;
    display: flex;
    align-items: center;
    justify-content: center;
    .up-icon {
      width: 16px;
      height: 16px;
    }
  }
  :deep(.t-table .header_wrap) {
    display: none !important;
  }
}
</style>
