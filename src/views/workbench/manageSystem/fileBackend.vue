<template>
  <div class="fileBackend flex-box flex-direction-c flex1">
    <breadcrumb
      class="breadcrumb"
      :breadcrumbList="breadcrumbList"
      :breadcrumbTitle="breadcrumbTitle"
      @tab-back="tabBack"
    ></breadcrumb>
    <drogFlex class="flex1 mt10">
      <template #left>
        <div class="tree flex-box flex-direction-c">
          <div class="menuBox flex-box flex-between">
            <div class="tree-title mb14 ml14">目录</div>
            <!-- <div v-if="stringOperator('590770')" class="tree-add mr10" @click="menuAdd">
              <img class="add-img" src="@/assets/manageSystem/add.png" />
            </div> -->
          </div>
          <div class="treeBox flex1">
            <el-tree
              :data="treeData"
              :props="defaultProps"
              node-key="id"
              :load="load"
              :expand-on-click-node="false"
              @node-click="treeClick"
              lazy
            >
              <!-- :default-expanded-keys="[1]" -->
              <template #default="{ node, data }">
                <img src="@/assets/workbench/file.png" class="file-img" />
                <span v-if="!data.shortName" class="custom-tree-node">{{ node.label }}</span>
                <span v-else class="custom-tree-node">{{ data.shortName }}</span>
                <span class="flex-box">
                  <div v-if="stringOperator('590770')" class="flex-box flex-ver menuInteract mr4" :class="!data.isTop ? '' : ''">
                    <a class="tree-add" @click.stop="menuAdd(data)">
                      <img class="add-img" src="@/assets/manageSystem/add.png" />
                    </a>
                  </div>
                </span>
                <span class="flex-box">
                  <div v-if="stringOperator('685455')" class="flex-box flex-ver mr4" :class="!data.isTop ? 'menuInteract' : ''">
                    <a v-if="!data.isTop" class="" @click.stop="menuEdit(data)">
                      <img class="edit-img" src="@/assets/manageSystem/edit.png" />
                    </a>
                  </div>
                  <div v-if="stringOperator('534761')" class="flex-box flex-ver" :class="!data.isTop ? 'menuInteract' : ''">
                    <a v-if="!data.isTop" class="" @click.stop="menuDel(data, node)">
                      <img class="del-img" src="@/assets/manageSystem/del.png" />
                    </a>
                  </div>
                </span>
              </template>
            </el-tree>
          </div>
        </div>
      </template>
      <template #right>
        <div class="flex-tabl flex-box flex1 e">
          <t-adaptive-page
            :opts="opts"
            class="table"
            row-key="id"
            :table="postState.table"
            :columns="postState.table.columns"
            @size-change="handlesSizeChange"
            @page-change="handlesCurrentChange"
            height="100%"
          >
            <template #title>
              <t-query-condition :opts="opts" @submit="search"> </t-query-condition>
            </template>
            <template #toolbar>
              <div class="flex-box">
                <el-button v-if="stringOperator('524623')" type="primary" @click="add()" round
                  ><el-icon class="mr5"> <CirclePlus /> </el-icon>新增文件</el-button
                >
                <!-- <el-button v-if="stringOperator('590770')" type="primary" @click="menuAdd()" round
                  ><el-icon class="mr5"> <CirclePlus /> </el-icon>新增目录</el-button
                > -->
                <!-- <el-button v-if="stringOperator('581301')" round>报表统计</el-button> -->
              </div>
            </template>
            <template #suffix="{ scope }">
              <div>{{ scope.row.managementSystemFile.suffix }}</div>
            </template>
            <template #createTime="{ scope }">
              <div>
                <div>{{ parseTime(scope.row.managementSystemFile.createTime) }}</div>
                <div v-if="scope.row.managementSystemFile.fileSize">
                  {{ (scope.row.managementSystemFile.fileSize / 1048576).toFixed(2) + "mb" }}
                </div>
              </div>
            </template>
            <template #ver="{ scope }">
              <div>v{{ scope.row.managementSystemFile.ver }}.0</div>
            </template>
          </t-adaptive-page>
        </div>
      </template>
    </drogFlex>
    <!-- 新建目录 -->
    <dialogCom v-bind="menuDialogProps" ref="menuForm" @submit="submitMenuForm" @cancel="menuCancel" @close="closeMenuForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="menuTForm" v-model="menuFormOpts.ref" :formOpts="menuFormOpts" :labelWidth="'110px'">
            <template #tree-select>
              <el-tree-select
                v-if="dialogLazyData?.length"
                v-model="menuFormOpts.formData.id"
                :data="dialogLazyData"
                :props="defaultProps"
                node-key="id"
                :checkStrictly="true"
                show-checkbox
                :load="dialogLoad"
                lazy
              />
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <!-- 更新文件/附件 -->
    <dialogCom class="updateTForm" v-bind="updateDialogProps" ref="updateForm" @submit="submitUpdateForm">
      <t-layout-page>
        <t-layout-page-item>
          <t-form ref="updateTForm" v-model="updateFormOpts.ref" :formOpts="updateFormOpts">
            <template #file>
              <div class="flex-box">
                <div style="width: 350px">
                  <UploadFileMul
                    v-model:list="updateFormOpts.formData.file"
                    :text="'上传文件'"
                    :limit="1"
                    :accept="'.pdf,.doc,.ppt,.pptx,.docx'"
                  ></UploadFileMul>
                </div>
                <el-radio-group class="ml30" v-model="updateFormOpts.formData.download">
                  <el-radio :value="1" @click.prevent="acceptFileDownload(1)">支持下载</el-radio>
                </el-radio-group>
              </div>
            </template>
            <template #annex>
              <div class="flex-box">
                <div style="width: 350px">
                  <UploadFileMul
                    v-model:list="updateFormOpts.formData.attachments"
                    :text="'上传文件'"
                    :limit="Infinity"
                    :accept="'.pdf,.doc,.ppt,.pptx,.docx'"
                  ></UploadFileMul>
                </div>
                <el-radio-group class="ml30" v-model="updateFormOpts.formData.attachDownload">
                  <el-radio :value="1" @click.prevent="acceptAnnexDownload(1)">支持下载</el-radio>
                </el-radio-group>
              </div>
            </template>
          </t-form>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <!-- 历史版本 -->
    <dialogCom
      class="versionDialog"
      v-bind="versionDialogProps"
      ref="versionForm"
      @cancel="versionCancel"
      @close="closeVersionForm"
    >
      <t-layout-page>
        <t-layout-page-item>
          <t-table ref="versionTable" :table="versionState.table" :columns="versionState.table.columns" :isShowPagination="false">
            <template #fileSize="{ scope }">
              <div v-if="scope.row.fileSize">{{ (scope.row.fileSize / 1048576).toFixed(2) + "mb" }}</div>
            </template>
          </t-table>
        </t-layout-page-item>
      </t-layout-page>
    </dialogCom>
    <!-- 附件预览弹框 -->
    <dialogCom v-bind="docxProps" ref="docxRef">
      <vue-office-docx
        :src="priviewURL"
        style="height: 80vh"
        @rendered="renderedHandler"
        @error="errorHandler"
        v-if="priviewURL.includes('docx')"
      />
      <vue-office-excel
        v-if="priviewURL.includes('xlsx')"
        :src="priviewURL"
        :options="options"
        style="height: 80vh"
        @rendered="renderedHandler"
        @error="errorHandler"
      />
      <vue-office-pdf
        v-if="priviewURL.includes('pdf')"
        :src="priviewURL"
        style="height: 80vh"
        @rendered="renderedHandler"
        @error="errorHandler"
      />
      <img
        :src="priviewURL"
        alt=""
        style="height: 80vh; width: 100%"
        v-if="priviewURL.includes('png') || priviewURL.includes('jpg') || priviewURL.includes('jpeg')"
      />
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
//引入VueOfficeDocx组件
import VueOfficeDocx from "@vue-office/docx";
//引入相关样式
import "@vue-office/docx/lib/index.css";
//引入VueOfficeExcel组件
import VueOfficeExcel from "@vue-office/excel";
//引入相关样式
import VueOfficePdf from "@vue-office/pdf";
import breadcrumb from "@/components/breadcrumb/index.vue";
import UploadFileMul from "@/components/uploadOne/UploadFileMul.vue";
import dialogCom from "@/components/dialog/index.vue";
import drogFlex from "@/components/dragFlex/index.vue";
import { useRouter, useRoute } from "vue-router";
// import { myPortalOrganizes } from "@/api/workbench/news";
// import { myScopePortalOrganizes } from "@/api/index";
import { deepClone, downloadRes, parseTime, stringOperator } from "@/utils";
import {
  managementSystemCatalogList,
  // managementSystemCatalogTree,
  managementSystemCatalogAdd,
  managementSystemCatalogInfo,
  managementSystemCatalogEdit,
  managementSystemCatalogDel,
  managementSystemList,
  managementSystemDelete,
  managementSystemUpdate,
  managementSystemFileList,
  managementSystemFileDel,
  managementSystemFileInfo,
  managementSystemCatalogMyScopeRootList
  // managementSystemFileDownload
} from "@/api/workbench/manageSystem";
import { ElMessageBox } from "element-plus";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;

const router = useRouter();
const route = useRoute();
const routePath = ref();
routePath.value = route.path.split("/");
const breadcrumbTitle = ref("返回");
const breadcrumbList = reactive([
  { name: "管理制度", path: `/${routePath.value[1]}/manageSystem` },
  { name: "制度管理", path: "" }
]);
const tabBack = () => {
  router.push(breadcrumbList[0].path);
};

const menuForm = ref();
const menuDialogProps = { title: "新增目录", footer: true, width: "800px", footerBtnText: "创建" };

const menuAdd = async (item: any) => {
  console.log(treeData.value);

  menuFormOpts.formData = {};
  dialogLazyData.value = deepClone(treeData.value);
  if (item.isTop == 1) {
    menuFormOpts.formData.id = item.organizeId;
  } else {
    menuFormOpts.formData.id = item.managementSystemCatalogId;
  }
  menuFormOpts.formData.isTop = item.isTop;
  //第一种 点击第一级把id赋值 parentId  menuFormOpts.formData.parentId = id
  //第二种 取id字段   menuFormOpts.formData.parentId =item.id
  nextTick(async () => {
    await menuForm.value?.openDialog();
    menuTForm.value.clearValidate();
  });
};
const updateForm = ref();
const updateDialogProps = { title: "更新", footer: true, width: "800px", footerBtnText: "更新" };

const versionForm = ref();
const versionDialogProps = { title: "历史版本列表", footer: false, width: "800px", footerBtnText: "创建" };

const submitMenuForm = () => {
  menuFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = deepClone(menuFormOpts.formData);
    if (params.isEdit == true) {
      let res = await managementSystemCatalogEdit(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "编辑成功" });
        menuForm.value.dialogVisible = false;
        getCatalogList("");
      }
    } else {
      params.managementSystemCatalogId = null;
      if (params.isTop) {
        params.organizeId = params.id;
      } else {
        params.parentId = params.id;
      }
      let res = await managementSystemCatalogAdd(params);
      if (res.code === 20000) {
        $ElMessage.success({ message: "新增成功" });
        menuForm.value.dialogVisible = false;
        getCatalogList("");
      }
    }
  });
};
// 提交更新dialog
const submitUpdateForm = () => {
  updateFormOpts.ref.validate(async (valid: any) => {
    if (!valid) return;
    let params = deepClone(updateFormOpts.formData);
    params.url = params.file[0].url;
    params.suffix = params.file[0].suffix;
    params.fileSize = params.file[0].size;
    params.name = params.file[0].name;
    let res = await managementSystemUpdate(params);
    if (res.code === 20000) {
      $ElMessage.success({ message: "更新成功" });
      updateForm.value.dialogVisible = false;
      getManagementSystemList(menuFormOpts.formData.managementSystemCatalogId);
      updateFormOpts.formData.file = [];
      updateFormOpts.formData.attachments = [];
      updateFormOpts.formData = {};
    }
  });
};
// 弹窗关闭重置
// #region
const menuCancel = () => {
  menuFormOpts.formData = {};
};
const closeMenuForm = () => {
  menuFormOpts.formData = {};
};
// const updateCancel = () => {
//   updateFormOpts.formData = {};
//   updateFormOpts.formData.file = [];
//   updateFormOpts.formData.attachments = [];
// };
// const closeUpdateForm = () => {
//   updateFormOpts.formData = {};
//   updateFormOpts.formData.file = [];
//   updateFormOpts.formData.attachments = [];
// };
const versionCancel = () => {
  updateFormOpts.formData = {};
};
const closeVersionForm = () => {
  updateFormOpts.formData = {};
};
// #endregion

const docxProps = ref({ title: "文件预览", footer: false, width: "80%" });
const docxRef = ref();
const options = ref({
  xls: false, //预览xlsx文件设为false；预览xls文件设为true
  minColLength: 0, // excel最少渲染多少列，如果想实现xlsx文件内容有几列，就渲染几列，可以将此值设置为0.
  minRowLength: 0, // excel最少渲染多少行，如果想实现根据xlsx实际函数渲染，可以将此值设置为0.
  // widthOffset: 10, //如果渲染出来的结果感觉单元格宽度不够，可以在默认渲染的列表宽度上再加 Npx宽
  // heightOffset: 10, //在默认渲染的列表高度上再加 Npx高
  beforeTransformData: (workbookData: any) => {
    return workbookData;
  }, //底层通过exceljs获取excel文件内容，通过该钩子函数，可以对获取的excel文件内容进行修改，比如某个单元格的数据显示不正确，可以在此自行修改每个单元格的value值。
  transformData: (workbookData: any) => {
    return workbookData;
  } //将获取到的excel数据进行处理之后且渲染到页面之前，可通过transformData对即将渲染的数据及样式进行修改，此时每个单元格的text值就是即将渲染到页面上的内容
});
const priviewURL = ref("");
const renderedHandler = () => {};
const errorHandler = () => {
  console.log("errorHandler");
};

// 新增目录表单
const menuFormOpts: any = reactive({
  ref: null,
  formData: {
    id: null,
    name: null,
    managementSystemCatalogId: null,
    isTop: null,
    isEdit: null,
    organizeId: null
  },
  fieldList: [
    {
      label: "上级目录",
      value: "parentId",
      slotName: "tree-select",
      widthSize: 1,
      placeholder: "请选择上级目录"
    },
    {
      label: "目录名称",
      value: "name",
      type: "input",
      comp: "el-input",
      placeholder: "请输入目录名称",
      widthSize: 1
    }
  ],
  rules: {
    id: [{ required: true, message: "请选择上级目录", trigger: "change" }],
    name: [{ required: true, message: "请输入目录名称", trigger: "blur" }]
  },
  operatorList: []
});
// 更新文件
const updateTForm: any = ref<HTMLElement | null>(null);
const updateFormOpts: any = reactive({
  ref: null,
  formData: {
    managementSystemId: "",
    download: 0,
    attachDownload: 0,
    url: "",
    file: [],
    attachments: []
  },
  fieldList: [
    {
      label: "制度文件",
      value: "file",
      slotName: "file",
      widthSize: 1
    },
    {
      label: "相关附件",
      value: "attachments",
      slotName: "annex",
      widthSize: 1
    }
  ],
  rules: {
    file: [{ required: true, message: "请上传制度文件", trigger: "change" }]
  },
  operatorList: [],
  operatorConfig: {
    label: "操作"
  }
});
// 文件支持下载
const acceptFileDownload = (item: any) => {
  item === updateFormOpts.formData.download ? (updateFormOpts.formData.download = 0) : (updateFormOpts.formData.download = item);
};
// 附件支持下载
const acceptAnnexDownload = (item: any) => {
  item === updateFormOpts.formData.attachDownload
    ? (updateFormOpts.formData.attachDownload = 0)
    : (updateFormOpts.formData.attachDownload = item);
};

// const organizeList = ref();
// const getOrganize = async () => {
//   let res = await myScopePortalOrganizes({ accessCode: "737087" });
//   if (res.code === 20000) {
//     organizeList.value = res.data.array;
//   }
// };
// 添加目录懒加载
// #region
// 初始化 目录 点击弹框
const dialogTreeData: any = reactive([]);
const dialogLazyData = ref();
const dialogLoad = async (node: any, resolve: any) => {
  console.log(node);
  if (node.level > 0) {
    setTimeout(async () => {
      let data = await getDialogTree(node);
      resolve(data);
    }, 400);
  } else {
    resolve(node.data);
  }

  return false;
  await getDialogTree(node);
  console.log("dialogLoad", dialogTreeData);
  // if (!dialogTreeData.length) {
  //   const response1 = await managementSystemCatalogMyScopeRootList({ accessCode: "982853" });
  //   // const response1 = await myScopePortalOrganizes({ accessCode: "982853" });
  //   let data1 = response1.data.array;

  //   for (let i = 0; i < data1.length; i++) {
  //     data1[i].name = data1[i].shortName;
  //   }
  //   dialogTreeData.value = data1;
  //   resolve(data1);
  // } else {
  //   if (node.level > 0) {
  //     setTimeout(async () => {
  //       await getDialogTree(node);
  //       resolve(dialogLazyData.value);
  //     }, 400);
  //   }
  // }
  // console.log(node);
};
const getDialogTree = async (val: any) => {
  let res;
  if (val.level == 0) {
    res = await managementSystemCatalogList({ organizeId: val.data.organizeId });
  } else if (val.level > 0) {
    res = await managementSystemCatalogList({
      organizeId: val.data.organizeId,
      parentId: val.data.managementSystemCatalogId
    });
  }
  if (res.data.array.length) {
    res.data.array.forEach((item: { leaf: number | boolean }) => {
      item.leaf = item.leaf === 1 ? false : true;
    });
  }
  return res.data.array;
  dialogLazyData.value = res.data.array;
};
// #endregion
interface Tree {
  label: string;
  children?: Tree[];
}
const treeData = ref<Tree[]>([]);
const lazyData = ref();
const load = async (node: any, resolve: any) => {
  if (node.level !== 0) {
    setTimeout(async () => {
      await getCatalogList(node);
      node.data.children = lazyData.value;
      return resolve(lazyData.value);
    }, 400);
  }
};
const getCatalogList = async (val: any) => {
  if (!val) {
    const response1 = await managementSystemCatalogMyScopeRootList({ accessCode: "982853" });
    // const response1 = await myScopePortalOrganizes({ accessCode: "982853" });
    let data1 = response1.data.array;
    for (let i = 0; i < data1.length; i++) {
      const node = data1[i];
      node.isTop = 1;
      // node.disabled = true;
      data1[i].id = data1[i].organizeId;
    }
    treeData.value = data1;
  } else {
    let res;
    if (val.level == 1) {
      res = await managementSystemCatalogList({ organizeId: val.data.organizeId });
    } else if (val.level > 1) {
      res = await managementSystemCatalogList({
        organizeId: val.data.organizeId,
        parentId: val.data.managementSystemCatalogId
      });
    }
    if (res.data.array.length) {
      res.data.array.forEach((item: { leaf: number | boolean }) => {
        item.leaf = item.leaf === 1 ? false : true;
      });
    }
    lazyData.value = res.data.array;
  }
};
const getNodePath: any = (node: any) => {
  if (node.parent) {
    return getNodePath(node.parent) + "/" + (node.parent ? node.label : node.data.shortName);
  } else {
    return "";
  }
};
const menuPath = ref();
const catalogId = ref();
const treeClick = (data: { isTop: any; managementSystemCatalogId: any }, node: any) => {
  menuPath.value = getNodePath(node);
  console.log(node);
  console.log(getNodePath(node));
  catalogId.value = data.managementSystemCatalogId;
  postState.table.pageSize = 10;
  postState.table.currentPage = 1;
  // 不是第一级
  if (!data.isTop) {
    menuFormOpts.formData.managementSystemCatalogId = data.managementSystemCatalogId;
    getManagementSystemList(data.managementSystemCatalogId);
  }
};
const handlesSizeChange = (val: number) => {
  postState.table.pageSize = val;
  getManagementSystemList(catalogId.value);
};
const handlesCurrentChange = (val: number) => {
  postState.table.currentPage = val;
  getManagementSystemList(catalogId.value);
};
const getManagementSystemList = async (id: any) => {
  let data = {
    managementSystemCatalogId: id,
    size: postState.table.pageSize,
    page: postState.table.currentPage
  };
  let res = await managementSystemList(data);
  postState.table.data = res.data.array;
  postState.table.total = res.data.totalSize;
};
const menuTForm: any = ref<HTMLElement | null>(null);
const opts = computed(() => {
  return {
    fromTime: {
      label: "",
      value: "fromTime",
      type: "select-arr",
      comp: "el-date-picker",
      labelWidth: "80px",
      placeholder: "请选择添加时间"
    },
    title: {
      label: "",
      value: "title",
      type: "input",
      comp: "el-input",
      labelWidth: "40px",
      placeholder: "请输入标题"
    }
  };
});
const add = () => {
  if (menuFormOpts.formData.managementSystemCatalogId) {
    router.push({
      path: "/workbench/manageSystem/fileAdd",
      query: { managementSystemCatalogId: menuFormOpts.formData.managementSystemCatalogId, menuPath: menuPath.value }
    });
  } else {
    $ElMessage.warning({
      message: "请选择目录"
    });
  }
};
const search = async (data: any) => {
  if (menuFormOpts.formData.managementSystemCatalogId) {
    let queryData = {
      managementSystemCatalogId: menuFormOpts.formData.managementSystemCatalogId,
      fromTime: data.fromTime ? Date.parse(data.fromTime) : "",
      title: data.title,
      page: 1,
      size: 10
    };
    postState.table.currentPage = 1;
    postState.table.pageSize = 10;
    let res = await managementSystemList(queryData);
    postState.table.data = res.data.array;
    postState.table.total = res.data.totalSize;
  } else {
    $ElMessage.warning({
      message: "请选择目录"
    });
  }
};
// 表单操作
// #region
const edit = (row: any) => {
  router.push({
    path: "/workbench/manageSystem/fileAdd",
    query: { managementSystemId: row.managementSystemId, menuPath: menuPath.value }
  });
};
// const comment = (row: any) => {
//   router.push({
//     path: "/workbench/manageSystem/commentManage",
//     query: { managementSystemId: row.managementSystemId }
//   });
// };
const update = async (row: any) => {
  updateFormOpts.formData = {};
  updateFormOpts.formData.file = [];
  updateFormOpts.formData.attachments = [];
  await updateForm.value?.openDialog();
  updateTForm.value.clearValidate();
  updateFormOpts.formData.managementSystemId = row.managementSystemId;
};
const version = async (row: any) => {
  await versionForm.value?.openDialog();
  let res = await managementSystemFileList({ managementSystemId: row.managementSystemId });
  versionState.table.data = res.data.array;
};
const fileDel = async (row: any) => {
  try {
    await ElMessageBox.confirm("是否确认删除选中的文件？", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning"
    });
    await managementSystemDelete({ managementSystemId: row.managementSystemId });
    // $ElMessage.success({
    //   message: "删除成功"
    // });
    getManagementSystemList(null);
  } catch (error) {
    console.error(error);
  }
};
// #endregion

// 历史版本操作
// #region
const viewVersion = async (val: any) => {
  let res = await managementSystemFileInfo({ managementSystemFileId: val.managementSystemFileId });

  let suffix = [".docx", ".xlsx", ".pdf", ".png", ".jpg", ".jpeg"];
  let urlSuffix = suffix.findIndex((val: any) => val === res.data.suffix);
  if (urlSuffix > -1) {
    priviewURL.value = res.data.url;
    nextTick(() => {
      docxRef.value.openDialog();
    });
  } else {
    window.open("https://view.officeapps.live.com/op/view.aspx?src=" + encodeURIComponent(res.data.url));
  }

  // const isPDFFile = (suffix: any) => {
  //   return [".pdf"].includes(suffix.toLowerCase());
  // };
  // if (isPDFFile(res.data.suffix)) {
  //   window.open(res.data.url, "_blank");
  // } else {
  //   window.open("http://www.pfile.com.cn/api/profile/onlinePreview?url=" + encodeURIComponent(res.data.url));
  // }
};

// 历史版本下载
const downloadVersion = async (val: any) => {
  let url = val.url;
  const fileExtension = url.split(".").pop().toLowerCase();
  if (fileExtension === "pdf") {
    // const newUrl = url.replace(/\.pdf$/, ".PDF");
    // console.log(newUrl);
    // url = newUrl;
    downloadRes(url, "file.pdf");
  } else {
    downloadRes(url, val.name + val.suffix);
  }
};
// 历史版本删除
const delVersion = async (val: any) => {
  try {
    await ElMessageBox.confirm("是否确认删除选中的版本？", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning"
    });
    await managementSystemFileDel({ managementSystemFileId: val.managementSystemFileId });
    $ElMessage.success({
      message: "删除成功"
    });
    version({ managementSystemId: val.managementSystemId });
    getManagementSystemList(menuFormOpts.formData.managementSystemCatalogId);
  } catch (error) {
    console.error(error);
  }
};
// #endregion

// 目录操作
const menuEdit = async (item: any) => {
  if (item.managementSystemCatalogId) {
    menuForm.value?.openDialog();
    let res = await managementSystemCatalogInfo({ managementSystemCatalogId: item.managementSystemCatalogId });
    menuFormOpts.formData.managementSystemCatalogId = res.data.managementSystemCatalogId;
    menuFormOpts.formData.parentId = res.data.parentId;
    menuFormOpts.formData.name = res.data.name;
    menuFormOpts.formData.isEdit = true;
  }
};
const menuDel = (item: any, node: any) => {
  if (node.childNodes != 0) {
    $ElMessage.error({ message: "请删除该目录下的目录" });
  } else {
    if (item.managementSystemCatalogId) {
      ElMessageBox.confirm("是否确认删除选中的目录？", "", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      })
        .then(async () => {
          let res = await managementSystemCatalogDel({ managementSystemCatalogId: item.managementSystemCatalogId });
          if (res.code === 20000) {
            $ElMessage.success({ message: "删除成功" });
            menuForm.value.dialogVisible = false;
            getCatalogList("");
          }
        })
        .catch(() => {});
    }
  }
};

const defaultProps = {
  children: "children",
  label: "name"
};

const postState = reactive({
  firstColumn: { type: "selection", fixed: true },
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 10,
    data: [],
    // 表头数据
    columns: [
      { prop: "code", label: "编号", width: "200px" },
      { prop: "title", label: "标题" },
      { prop: "suffix", label: "格式", width: "60px", slotName: "suffix" },
      { prop: "createTime", label: "添加时间/大小", width: "180px", slotName: "createTime" },
      { prop: "creatorName", label: "创建人", width: "80px" },
      { prop: "version", label: "版本", width: "90px", slotName: "ver" }
    ],
    // 操作
    operator: [
      {
        code: "180635",
        text: "编辑",
        fun: edit
      },
      // {
      //   code: "435893",
      //   text: "评论",
      //   fun: comment
      // },
      {
        code: "180635",
        text: "更新",
        fun: update
      },
      {
        code: "052704",
        text: "历史版本",
        fun: version
      },
      {
        code: "230533",
        text: "删除",
        fun: fileDel
      }
    ],
    operatorConfig: {
      width: 240
    }
  }
});
// 历史版本
const versionTable: any = ref<HTMLElement | null>(null);
const versionState = reactive({
  table: {
    data: [],
    // 表头数据
    columns: [
      {
        prop: "ver",
        label: "版本号",
        minWidth: "100",
        render: (a: any) => {
          let label = "v" + a + ".0";
          return label;
        }
      },
      {
        prop: "fileSize",
        label: "大小",
        minWidth: "120",
        slotName: "fileSize"
      },
      {
        prop: "createTime",
        label: "上传时间",
        minWidth: "180",
        render: (a: any) => {
          let label = parseTime(a);
          return label;
        }
      }
    ],
    // 表格内操作列
    operator: [
      {
        text: "预览",
        fun: viewVersion
      },
      {
        text: "下载",
        fun: downloadVersion,
        show: { key: "download", val: [1] }
      },
      {
        text: "删除",
        fun: delVersion
      }
    ],
    // 操作列样式
    operatorConfig: {
      width: 200
    }
  }
});
onActivated(() => {
  console.log("onActivated");
  if (catalogId.value) {
    getManagementSystemList(catalogId.value);
  }
});
onMounted(() => {
  // getOrganize();
  getCatalogList("");
});
</script>

<style scoped lang="scss">
:deep(.versionDialog) {
  .header_wrap {
    display: none;
  }
}
:deep(.el-tree-node).is-expanded.is-current.is-focusable {
  .el-tree-node__content span {
    color: $primary-default-color;
  }
  .el-tree-node__children span {
    color: #333;
  }
}
:deep(.updateTForm) {
  .t-form .el-form-item {
    align-items: flex-start;
  }
}
.version {
  padding: 5px 10px;
  background: lightblue;
}

.custom-tree-node {
  // flex: 1;
  display: flex;
  align-items: center;
  // justify-content: space-between;
  font-size: 14px;
  padding-right: 4px;
}
.menuInteract {
  width: 18px;
  height: 18px;
  background: #f4f4f4;
  border-radius: 2px;
}
.menuInteract:hover {
  background: #e5edff;
}

.edit-img,
.del-img,
.add-img {
  height: 12px;
  width: 12px;
}

.breadcrumb {
  padding: 15px 0px 15px 20px;
  background: #fff;
}

.fileBackend {
  border-radius: 6px;
  width: 100%;
  height: 100%;
  overflow: hidden;

  :deep(.el-tree-node__content) {
    height: 47px;
  }

  .custom-tree-node {
    font-weight: 500;
    font-family: PingFangSC-Medium, PingFang SC;
    color: #000;
  }

  .file-img {
    width: 16px;
    height: 16px;
    margin-right: 4px;
  }

  .tree {
    padding: 13px 0 0px 0px;
    width: auto;
    height: 100%;

    .active {
      background: #e5edff;

      .organizeName {
        color: $primary-default-color;
      }
    }

    .menuBox {
      height: 47px;

      .tree-title {
        font-size: 16px;
        font-weight: 600;
        color: var(--el-menu-text-color);
      }

      .tree-add {
        font-size: 14px;
        color: $primary-default-color;
        cursor: pointer;
      }
    }

    .treeBox {
      width: 100%;
      overflow-y: scroll;
      padding-bottom: 57px;
    }

    .organize {
      padding: 16px 0 17px 29px;
      box-shadow: inset 0px -1px 0px 0px #f0f0f0;
      cursor: pointer;

      span {
        height: 14px;
        font-size: 14px;
        font-weight: 500;
        color: rgba(0, 0, 0, 0.88);
        line-height: 14px;
      }
    }

    .organize:hover {
      background: #e5edff;

      .organizeName {
        color: $primary-default-color;
      }
    }
  }

  .rightBox {
    padding: 14px 20px;
    height: 100%;
    width: auto;
    background-color: #fff;
    border-radius: 6px;
  }

  .t-query-condition.el-form {
    display: flex;
    flex: none;
  }

  .header_title {
    margin: 0;
    padding: 0;
  }

  :deep(.flex-tabl) {
    width: 100%;
    height: 100%;

    .el-form-item__label {
      padding-left: 0;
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
  }
}
</style>
