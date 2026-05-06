<template>
  <div class="manageSystem flex-box">
    <drogFlex>
      <template #left>
        <div>
          <div class="tree flex-box flex-direction-c">
            <div class="tree-title mb14 ml14">{{ treeTitle }}</div>
            <el-tree
              :data="treeData"
              ref="treeRef"
              :props="defaultProps"
              node-key="id"
              highlight-current
              @node-click="treeClick"
              :load="load"
              lazy
              :current-node-key="currentNodeKey"
              :default-expanded-keys="defaultExpandedKeys"
            >
              <template #default="{ node }">
                <img src="@/assets/workbench/file.png" class="file-img" />
                <span class="custom-tree-node">
                  <span>{{ node.label }}</span>
                </span>
              </template>
            </el-tree>
          </div>
        </div>
      </template>
      <template #right>
        <div class="rightBox flex-box flex-direction-c">
          <div class="rightBox-head flex-box flex-between">
            <div class="breadcrumb flex-box flex-ver-v">
              <div v-if="breadcrumbList?.length">
                <el-breadcrumb v-if="!searchResView" :separator-icon="ArrowRight">
                  <el-breadcrumb-item v-for="(item, index) in breadcrumbList" :key="index" @click="toList(item)">
                    {{ item.name }}
                  </el-breadcrumb-item>
                </el-breadcrumb>
              </div>
              <span v-else class="right-title mb14 ml14">文件</span>
            </div>
            <div class="flex-box flex-ver-v">
              <div class="mr20">
                <el-radio-group v-model="listType">
                  <el-radio-button value="102" class="flex-box flex-ver">
                    <svgIcon icon-class="icon-shitu2" class="img"></svgIcon>
                  </el-radio-button>
                  <el-radio-button value="101" class="flex-box flex-ver">
                    <svgIcon icon-class="icon-shitu1" class="img"></svgIcon>
                  </el-radio-button>
                </el-radio-group>
              </div>
              <el-input
                class="mr10 search-border"
                v-model="searchTitle"
                style="width: 228px"
                clearable
                @clear="onClear"
                placeholder="请输入关键字"
                @keyup.enter="search('firstSearch')"
              >
                <template #prefix>
                  <el-icon color="#004A9A">
                    <Search />
                  </el-icon>
                </template>
              </el-input>
              <el-button @click="search('firstSearch')" type="primary">搜索</el-button>
              <div v-if="stringOperator('982853')" round class="right-button font12" @click="toBackend">
                <el-icon class="icon" size="16">
                  <Setting />
                </el-icon>
                <span class="ml4">管理后台</span>
              </div>
            </div>
          </div>
          <div class="flex1 flex-box overhidden">
            <div v-if="searchResView" class="searchNum">
              <span>{{ searchTitView }}</span> 搜索结果 <span>{{ searchNum }}</span> 个
            </div>
            <div v-if="listType == 101" class="files">
              <div v-for="(item, index) in fileList" :key="index">
                <div class="file mr50" @click="toDetail(item.managementSystemId)">
                  <img
                    v-if="isWordFile(item.managementSystemFile.suffix)"
                    class="file-img"
                    src="@/assets/manageSystem/word.png"
                  />
                  <img
                    v-else-if="isPPTFile(item.managementSystemFile.suffix)"
                    class="file-img"
                    src="@/assets/manageSystem/ppt.png"
                  />
                  <img
                    v-else-if="isPDFFile(item.managementSystemFile.suffix)"
                    class="file-img"
                    src="@/assets/manageSystem/pdf.png"
                  />
                  <!-- <div class="file-name">{{ truncateFileName(item.title, 24) }}</div> -->
                  <div class="file-name">{{ item.title }}</div>
                  <div class="file-num mt6">{{ parseTime(item.createTime, "{y}/{m}/{d}") }}</div>
                </div>
              </div>
            </div>
            <div v-else class="line-files flex-box flex-direction-c flex1">
              <div v-for="(item, index) in fileList" :key="index" class="w100">
                <div class="line-box flex-box flex-between flex-ver-v" @click="toDetail(item.managementSystemId)">
                  <div class="line-name flex-box flex-ver-v">
                    <img
                      v-if="isWordFile(item.managementSystemFile.suffix)"
                      class="line-img"
                      src="@/assets/manageSystem/line-word.png"
                    />
                    <img
                      v-else-if="isPPTFile(item.managementSystemFile.suffix)"
                      class="line-img"
                      src="@/assets/manageSystem/line-ppt.png"
                    />
                    <img
                      v-else-if="isPDFFile(item.managementSystemFile.suffix)"
                      class="line-img"
                      src="@/assets/manageSystem/line-pdf.png"
                    />
                    <span class="line-name">{{ item.title }}</span>
                  </div>
                  <div class="line-time flex-box flex-between mr20">
                    <div style="min-width: 150px">制度编号: {{ item.code }}</div>
                    <span class="ml20">{{ parseTime(item.createTime, "{y}/{m}/{d}") }}</span>
                  </div>
                </div>
              </div>
            </div>
            <el-pagination
              v-if="fileList?.length"
              class="pagination"
              :current-page="post.table.currentPage"
              :page-size="post.table.pageSize"
              :page-sizes="[10, 20, 50, 100]"
              :total="Number(post.table.total)"
              layout="total, sizes,prev, pager, next, jumper"
              @current-change="handlesCurrentChange"
              @size-change="handlesSizeChange"
            >
            </el-pagination>
            <noData v-if="fileList?.length == 0"></noData>
          </div>
        </div>
      </template>
    </drogFlex>
  </div>
</template>

<script setup lang="ts" name="manageSystem">
import { Search, ArrowRight } from "@element-plus/icons-vue";
import drogFlex from "@/components/dragFlex/index.vue";
import noData from "@/components/noData/index.vue";
import { parseTime, stringOperator, filterTreeArray, calculateNum } from "@/utils";
import { managementSystemCatalogList, homePageList, homePageSearchList } from "@/api/workbench/manageSystem";
import { myVisiblePortalAndAllParentList } from "@/api/home";
// import { myPortalAndRootOrganizes } from "@/api/workbench/news";
import { useRouter } from "vue-router";
const router = useRouter();

let searchResView = false;
const currentNodeKey = ref(); // 选中节点
const listType = ref(102);
const post = reactive({
  table: {
    total: 0,
    currentPage: 1,
    pageSize: 20
  }
});
const handlesCurrentChange = (val: number) => {
  post.table.currentPage = val;

  if (searchResView == true) {
    search("");
  } else {
    let postData = {
      managementSystemCatalogId: checkedId.value
    };
    getFileList(postData);
  }
};
const handlesSizeChange = (val: number) => {
  post.table.pageSize = val;
  if (searchResView == true) {
    search("");
  } else {
    let postData = {
      managementSystemCatalogId: checkedId.value
    };
    getFileList(postData);
  }
};
const treeTitle = ref("制度目录");
const organizeId = ref();
const toBackend = () => {
  router.push({
    path: "/workbench/manageSystem/fileBackend"
  });
};
const toDetail = (data: any) => {
  router.push({
    path: "/workbench/manageSystem/fileDetail",
    query: { managementSystemId: data }
  });
};
const treeRef = ref();
const treeData: any = ref([]);
const lazyData = ref();
// 树懒加载
const load = async (node: any, resolve: any) => {
  if (!node.level) return getHomePageTree("");
  if (node.level !== 0) {
    nextTick(async () => {
      await getHomePageTree(node);
      resolve(lazyData.value);
    });
  }
};
const defaultProps = {
  children: "children",
  label: "shortName"
};
let defaultExpandedKeys: any = ref([]); // 默认展开
const getHomePageTree = async (val: any) => {
  if (!val) {
    // 对result 数组中的每个元素，创建一个nodeTree
    let data = await myVisiblePortalAndAllParentList(); // 我所在门户列表（包含集团)
    let result = data.data?.array;
    if (result && result?.length) {
      organizeId.value = result[0]?.organizeId; // 集团organizeId
      result.map((item: any) => {
        let nodeTree = { ...item, isTop: 1, newId: item.id, id: calculateNum(Number(item.id * -1)) };
        item.name = item.name;
        if (item.organizeId === 1) {
          // 集团
          nextTick(() => {
            getHomePageTree({ level: 1, data: { organizeId: item.organizeId, isTop: false }, node: nodeTree });
            defaultExpandedKeys.value = [item.id];
          });
        }
      });
    }
    treeData.value = result;
  } else {
    // 如果 val.level 为 1，则会在延时后执行一些操作，包括设置 currentNodeKey、获取当前节点并调用 treeClick 方法。
    let res: any;
    if (val.level == 1) {
      res = await managementSystemCatalogList({ organizeId: val.data.organizeId }); // 门户下的3个默认文件夹
      setTimeout(() => {
        res.data.array?.length && (currentNodeKey.value = res.data.array[0].id);
        let treeNode = treeRef.value?.getCurrentNode();
        // 判断 是否有node 重新获取
        treeNode &&
          treeClick(
            {
              organizeId: val.data.organizeId,
              managementSystemCatalogId: treeNode?.managementSystemCatalogId,
              leaf: treeNode.leaf
            },
            treeRef.value.store.currentNode
          );
      }, 350);
    } else {
      res = await managementSystemCatalogList({ organizeId: val.data.organizeId, parentId: val.data.managementSystemCatalogId }); // 3个默认文件夹下的文件夹
    }
    // res.data.array 数组中的每个元素，将 item.leaf 的值进行转换，将1转换为false，其他转换为true。将转换后的数组赋值给 lazyData。
    if (res.data.array?.length) {
      res.data.array.forEach((item: any) => {
        // 二级及以下目录 请求的接口无 label字段
        item.shortName = item.name;
        item.leaf = item.leaf === 1 ? false : true;
      });
    }
    lazyData.value = res.data.array;
  }
};
let checkedId: any = ref();
// 点击左侧树
const treeClick = async (data: any, node: any) => {
  searchTitle.value = "";
  post.table.currentPage = 1;
  organizeId.value = data.organizeId;
  if (data.leaf === true) {
    let dataData = filterTreeArray(node);
    breadcrumbList.value = dataData;
    fileList.value = [];
    checkedId.value = data.managementSystemCatalogId;
    getFileList(data);
  }
  return;
};

interface breadcrumbType {
  name: any;
  id: number;
  parentId: number;
  managementSystemCatalogId: number;
}
const breadcrumbList = ref<breadcrumbType[]>([]);
// 点击面包屑
const toList = async (data: any) => {
  if (!data.isTop) {
    if (data.managementSystemCatalogId) {
      post.table.currentPage = 1;
      const index = breadcrumbList.value.findIndex(item => item.managementSystemCatalogId === data.managementSystemCatalogId);
      breadcrumbList.value = breadcrumbList.value.slice(0, index + 1);
      currentNodeKey.value = data.id;
      getFileList(data);
    }
  }
};

interface fileLists {
  managementSystemId: number;
  managementSystemFile: any;
  title: string;
  createTime: number;
}
const fileList: any = ref<fileLists[]>([]);

const getFileList = async (data: any) => {
  let postData = {
    managementSystemCatalogId: data.managementSystemCatalogId,
    page: post.table.currentPage,
    size: post.table.pageSize
  };
  let res = await homePageList(postData);
  fileList.value = res.data.array;
  post.table.total = res.data.totalSize;
  searchResView = false;
};

const searchTitle = ref(); // 搜索内容
let searchTitView = "";
const searchNum = ref();
const search = async (message: any) => {
  if (message == "firstSearch") {
    post.table.currentPage = 1;
  }
  if (searchTitle.value) {
    searchTitView = searchTitle.value;
    let queryData = {
      organizeId: organizeId.value,
      title: searchTitle.value,
      page: post.table.currentPage,
      size: post.table.pageSize
    };
    let res = await homePageSearchList(queryData);
    fileList.value = res.data.array;
    searchNum.value = res.data.totalSize;
    post.table.total = res.data.totalSize;
    searchResView = true;
  } else {
    return;
    // $ElMessage.warning({
    //   message: "请输入内容"
    // });
  }
};
const onClear = async () => {
  post.table.currentPage = 1;
  let postData = {
    managementSystemCatalogId: checkedId.value
    // organizeId: organizeId.value
  };
  getFileList(postData);
  searchResView = false;
};
// 文件名+...
// const truncateFileName = (fileName: any, maxLength: any) => {
//   if (typeof fileName === "string" && typeof maxLength === "number") {
//     if (fileName.length <= maxLength) {
//       return fileName;
//     } else {
//       return fileName.slice(0, maxLength - 3) + "...";
//     }
//   }
// };
// 判断文件后缀
//#region
const isWordFile = (suffix: any) => {
  return [".doc", ".docx"].includes(suffix.toLowerCase());
};
const isPPTFile = (suffix: any) => {
  return [".ppt", ".pptx"].includes(suffix.toLowerCase());
};
const isPDFFile = (suffix: any) => {
  return [".pdf"].includes(suffix.toLowerCase());
};
//#endregion
onMounted(() => {});
</script>

<style scoped lang="scss">
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
:deep(.el-tree-node).is-expanded.is-current.is-focusable {
  .el-tree-node__content span {
    color: $primary-default-color;
  }
  .el-tree-node__children span {
    color: #333;
  }
}
:deep(.el-radio-group) {
  min-width: 100px;
  height: 100%;
}
:deep(.el-radio-button) {
  .el-radio-button__inner {
    height: 30px;
    width: 50px;
    display: flex;
    align-items: center;
    justify-content: center;
  }
}
:deep(.el-radio-button.is-active) {
  .el-radio-button__inner {
    background-color: var(--el-color-primary) !important;
  }
}
:deep(.el-breadcrumb__item:first-child .el-breadcrumb__inner) {
  cursor: default;
}
:deep(.el-breadcrumb__item .el-breadcrumb__inner) {
  white-space: nowrap;
}
:deep(.el-breadcrumb__item) .el-breadcrumb__inner {
  cursor: pointer;
}
:deep(.el-breadcrumb__item:last-child) .el-breadcrumb__inner,
:deep(.el-breadcrumb__item:last-child) .el-breadcrumb__inner:hover,
:deep(.el-breadcrumb__item:last-child) .el-breadcrumb__inner a,
:deep(.el-breadcrumb__item:last-child) .el-breadcrumb__inner a:hover {
  cursor: pointer;
}
.manageSystem {
  width: 100%;
  height: 100%;
  overflow: hidden;
  :deep(#silderRight) {
    overflow: hidden;
  }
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
  :deep(.el-tree-node__content:hover) {
    background: #edf3f9;
    box-shadow: inset 0px -1px 0px 0px #f0f0f0;
  }

  .tree {
    padding: 20px 0 0px 0px;
    width: auto;
    height: 100%;
    .tree-title {
      font-size: 16px;
      font-weight: 600;
      color: var(--el-menu-text-color);
    }
  }
  .rightBox {
    padding: 20px;
    height: 100%;
    width: 100%;
    background: #fff;
    border-radius: 6px;
    .el-breadcrumb {
      // width: 400px;
      overflow-x: auto;
      display: flex;
    }
    .breadcrumb {
      max-width: 40%;
      overflow-x: auto;
      // border-bottom: 1px solid#f0f0f0;
    }
    .right-title {
      height: 16px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 16px;
    }
    .right-button {
      display: flex;
      cursor: pointer;
      justify-content: center; /* 水平居中 */
      align-items: center; /* 垂直居中 */
      width: 95px;
      height: 30px;
      border-radius: 15px;
      border: 1px solid $primary-default-color;
      text-align: center;
      line-height: 26px;
      cursor: pointer;
      color: $primary-default-color;
      margin-left: 20px;
    }
    .tabs-right:hover {
      background: #e5edff;
    }
    .searchNum {
      padding-bottom: 10px;
      color: grey;
      width: 100%;
      border-bottom: 1px rgba(51, 51, 51, 0.08) solid;
      span {
        color: #333;
        font-weight: 700;
      }
    }
    .overhidden {
      overflow: hidden;
      flex-direction: column;
    }
    .w100 {
      width: 100%;
      // overflow-y: auto;
    }

    .line-files {
      overflow-y: auto;
      padding-top: 20px;
      width: 100%;
      .line-box {
        padding-left: 10px;
        width: 100%;
        height: 34px;
        background: #ffffff;
        box-shadow: inset 0px -1px 0px 0px #f0f0f0;
        .line-img {
          margin-right: 4px;
          height: 16px;
          width: 16px;
        }
        .line-name {
          max-width: 800px;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
          height: 14px;
          font-weight: 500;
          font-size: 14px;
          color: #000;
          line-height: 14px;
          text-align: left;
          font-style: normal;
          text-transform: none;
        }
        .line-name-min {
          min-width: 200px;
        }
        .line-name {
          width: 70%;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
        .line-time {
          height: 14px;
          font-weight: 400;
          font-size: 12px;
          color: #999999;
          line-height: 14px;
          text-align: left;
          font-style: normal;
        }
      }
      .line-box:hover {
        cursor: pointer;
        background: #edf3f9;
        .line-name {
          height: 14px;
          font-weight: 500;
          font-size: 14px;
          color: $primary-default-color;
          line-height: 14px;
          text-align: left;
          font-style: normal;
          text-transform: none;
        }
      }
    }
    .files {
      display: flex;
      flex: 1;
      justify-content: flex-start;
      align-content: flex-start;
      flex-wrap: wrap;
      padding-top: 20px;
      width: 100%;
      overflow: scroll;
      .file {
        width: 112px;
        height: 160px;
        border-radius: 6px;
        text-align: center;
        .file-img {
          height: 90px;
          width: 90px;
        }
        .file-name {
          width: 100%;
          color: #333333;
          font-size: 14px;
          font-weight: 600;
          line-height: 14px;
          // word-wrap: break-word;
          display: -webkit-box;
          overflow: hidden;
          -webkit-box-orient: vertical;
          -webkit-line-clamp: 2;
        }
        .file-num {
          height: 14px;
          line-height: 14px;
          font-size: 12px;
          font-weight: 400;
          color: #999999;
        }
      }
    }
    .file:hover {
      cursor: pointer;
      background: #f5f5f6;
    }
    .searchFiles {
      display: flex;
      flex-wrap: wrap;
      // padding: 30px;
      width: 100%;
      .file {
        width: 112px;
        height: 160px;
        border-radius: 6px;
        text-align: center;
        .file-img {
          height: 90px;
          width: 90px;
        }
        .file-name {
          color: #333333;
          font-size: 14px;
          font-weight: 600;
          line-height: 14px;
        }
        .file-num {
          height: 14px;
          line-height: 14px;
          font-size: 12px;
          font-weight: 400;
          color: #999999;
        }
      }
    }
  }
  .pagination {
    display: flex;
    justify-content: flex-end;
  }
}
</style>
