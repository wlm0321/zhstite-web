<template>
  <div class="h5-institutionalFile flex-box flex-direction-c">
    <form action="/" class="search-box">
      <van-search v-model="title" shape="round" placeholder="请输入标题" @search="onSearch" @cancel="onCancel" @clear="onClear" />
    </form>
    <div class="breadCrumb-box flex-box flex-ver-v" v-if="!searchList.value">
      <el-breadcrumb class="breadCrumb" :separator-icon="ArrowRight">
        <el-breadcrumb-item v-for="(item, index) in breadcrumbList" :key="index" @click="toList(item)">
          {{ item.name }}
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div ref="scrollBoxRef" class="content" @touchmove="handleTouch">
      <div class="scrollBox">
        <mobileSlippableList
          ref="mobileSlippableListRef"
          :backTopType="{ backTop: true, customBack: true }"
          @on-refresh="onRefresh"
          id="scrollBoxRef"
        >
          <div class="typePicker flex-box flex-ver">
            <div class="trendsHead-time flex-box flex-ver" @click="changeShowType">
              <svgIcon v-if="showType == 101" icon-class="icon-shitu1" class="img"></svgIcon>
              <svgIcon v-else icon-class="icon-shitu2" class="img"></svgIcon>
            </div>
          </div>
          <div class="searchRes-box flex-box flex-ver-v" v-if="searchList.value">
            <span>搜索结果: {{ searchList.value.length }}条</span>
          </div>
          <van-list
            :offset="10"
            :immediate-check="false"
            v-model:loading="listLoading"
            :finished="finished"
            finished-text="没有更多了"
            @load="onLoad"
          >
            <div v-if="showType == 101" class="list flex-box flex1">
              <!-- 文件夹list -->
              <div
                class="con-item-type1"
                :class="!searchList.value ? '' : 'hidden'"
                v-for="(item, index) in folderList.value"
                :key="index"
                @click="toNewFileList(item)"
              >
                <img src="@/assets/H5/institutional/file.png" alt="" />
                <div class="tit">{{ item.name }}</div>
              </div>
              <!-- 文件list -->
              <div
                class="con-item-type1"
                :class="!searchList.value ? '' : 'hidden'"
                v-for="(item, index) in fileList.value"
                :key="index"
                @click="toFile(item)"
              >
                <img v-if="isWordFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/WORD.png" />
                <img v-else-if="isPPTFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PPT.png" />
                <img v-else-if="isPDFFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PDF.png" />
                <div class="tit">{{ truncateFileName(item.title, 16) + item.managementSystemFile.suffix }}</div>
                <div class="time">{{ parseTime(item.managementSystemFile.updateTime, "{m}-{d} {h}:{i}") }}</div>
              </div>
              <!-- 搜索list -->
              <div class="con-item-type1" v-for="(item, index) in searchList.value" :key="index" @click="toFile(item)">
                <img v-if="isWordFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/WORD.png" />
                <img v-else-if="isPPTFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PPT.png" />
                <img v-else-if="isPDFFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PDF.png" />
                <div class="tit">{{ truncateFileName(item.title, 16) + item.managementSystemFile.suffix }}</div>
                <div class="time">{{ parseTime(item.managementSystemFile.updateTime, "{m}-{d} {h}:{i}") }}</div>
              </div>
            </div>
            <div v-else class="list flex-box flex1">
              <!-- 文件夹list -->
              <div
                class="con-item-type2 flex-box flex-ver-v"
                :class="!searchList.value ? '' : 'hidden'"
                v-for="(item, index) in folderList.value"
                :key="index"
                @click="toNewFileList(item)"
              >
                <img src="@/assets/H5/institutional/file.png" alt="" />
                <div class="tit">{{ item.name }}</div>
              </div>
              <!-- 文件list -->
              <div
                class="con-item-type2 flex-box flex-ver-v"
                :class="!searchList.value ? '' : 'hidden'"
                v-for="(item, index) in fileList.value"
                :key="index"
                @click="toFile(item)"
              >
                <img v-if="isWordFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/WORD.png" />
                <img v-else-if="isPPTFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PPT.png" />
                <img v-else-if="isPDFFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PDF.png" />
                <div>
                  <div class="tit">{{ item.title }}</div>
                  <div class="time">{{ parseTime(item.managementSystemFile.updateTime, "{m}-{d} {h}:{i}") }}</div>
                </div>
              </div>
              <!-- 搜索list -->
              <div class="con-item-type2" v-for="(item, index) in searchList.value" :key="index" @click="toFile(item)">
                <img v-if="isWordFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/WORD.png" />
                <img v-else-if="isPPTFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PPT.png" />
                <img v-else-if="isPDFFile(item.managementSystemFile.suffix)" src="@/assets/H5/institutional/PDF.png" />
                <div>
                  <div class="tit">{{ item.title }}</div>
                  <div class="time">{{ parseTime(item.managementSystemFile.updateTime, "{m}-{d} {h}:{i}") }}</div>
                </div>
              </div>
            </div>
          </van-list>
          <div
            v-if="(fileList?.value?.length === 0 && folderList?.value?.length === 0) || searchList?.value?.length === 0"
            class="flex-box flex-ver"
            style="height: 100%"
          >
            <van-empty description="暂无数据" />
          </div>
        </mobileSlippableList>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import {
  h5ManagementSystemHomePageList,
  h5ManagementSystemHomePageSearchList,
  h5managementSystemCatalogList
} from "@/api/H5/institutional";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { showToast } from "vant";
import { ArrowRight } from "@element-plus/icons-vue";
import { parseTime } from "@/utils";
import { useRoute, useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const router = useRouter();
const route = useRoute();
const listLoading = ref(false);
const finished = ref(false);
const title = ref();
const searchList: any = reactive([]);
const homeId = route.query.managementSystemCatalogId;
const newId = ref(); // 选中文件夹id
const homeName = route.query.name;

const handleTouch = (e: any) => {
  e._isScroller = true;
};

const { showType } = storeToRefs(userStore);
const changeShowType = () => {
  if (showType.value == 101) {
    userStore.setUserState("showType", 102);
  } else {
    userStore.setUserState("showType", 101);
  }
};

// const organizeId = route.query.organizeId;
const managementSystemCatalogId = ref(route.query.managementSystemCatalogId);
const onSearch = async () => {
  page.value = 1;
  folderList.value = [];
  folderPage.value = 1;
  handleScroll("search");
};
const onCancel = async () => {
  folderPage.value = 1;
  finished.value = false;
  handleScroll("onCancel");
};
const onClear = () => {
  onCancel();
};
const handleScroll = (val: any) => {
  let parents: any = document.getElementById("scrollBoxRef");
  //请求有数据的情况下才滚动
  parents &&
    parents?.scrollTo({
      top: 0,
      behavior: "smooth" // 可选，使滚动平滑});
    });
  setTimeout(async () => {
    if (val === "search") {
      finished.value = false;
      let searchData = {
        organizeId: route.query.organizeId,
        managementSystemCatalogId: managementSystemCatalogId.value,
        title: title.value,
        page: page.value,
        size: pageSize.value
      };
      let res = await h5ManagementSystemHomePageSearchList(searchData);
      if (res.code === 20000) {
        fileList.value = res.data.array;
        if (res.data.totalSize < pageSize.value) {
          // finished.value = true;
        }
      }
    } else {
      // initBreadcrumb(); // 重新初始化面包屑
      if (newId.value) {
        getFolderList(newId.value);
      } else {
        getFolderList(homeId);
      }
      managementSystemCatalogId.value = homeId;
    }
  }, 500);
};
// 判断文件后缀是否为Word
const isWordFile = (suffix: any) => {
  return [".doc", ".docx"].includes(suffix.toLowerCase());
};
// 判断文件后缀是否为PPT
const isPPTFile = (suffix: any) => {
  return [".ppt", ".pptx"].includes(suffix.toLowerCase());
};
// 判断文件后缀是否为PDF
const isPDFFile = (suffix: any) => {
  return [".pdf"].includes(suffix.toLowerCase());
};
const truncateFileName = (fileName: any, maxLength: any) => {
  if (fileName.length <= maxLength) {
    return fileName;
  } else {
    return fileName.slice(0, maxLength - 3) + "...";
  }
};

const folderList: any = reactive([]);
const fileList: any = reactive([]);
const mobileSlippableListRef = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const folderPage = ref(1);
const folderResultShow = ref(true); // onload文件夹请求判断
const folderPageSize = ref(10);
// const foldertotalSoze = ref(1);
const getFileList = async (id: any) => {
  finished.value = false;
  let postData = {
    page: page.value,
    size: pageSize.value,
    managementSystemCatalogId: id
  };
  let result = await h5ManagementSystemHomePageList(postData);
  if (result.code === 20000) {
    if (page.value !== 1) {
      fileList.value.push(...result.data.array);
    } else {
      fileList.value = result.data.array;
      if (result.data.totalSize < pageSize.value * page.value) {
        finished.value = true;
      } else {
        folderResultShow.value = false;
      }
    }
    listLoading.value = false;
    totalSize.value = result.data.totalSize;
  }
};
const getFolderList = async (id: any) => {
  finished.value = false;
  console.log(folderPage.value);
  if (folderPage.value === 1) {
    page.value = 1;
    searchList.value = null;
    folderList.value = [];
    fileList.value = [];
  }
  let postData = {
    page: folderPage.value,
    size: folderPageSize.value,
    parentId: id,
    organizeId: route.query.organizeId
  };
  let res = await h5managementSystemCatalogList(postData);
  if (res.code === 20000) {
    // 第一页
    if (folderPage.value === 1) {
      folderList.value = res.data.array;
      if (res.data.totalSize < folderPageSize.value) {
        finished.value = true;
      } else {
      }
    } else {
      folderList.value.push(...res.data.array);
    }
    // 判断是否有下页
    //  当前请求数量 > 总数据量
    if (folderPage.value * folderPageSize.value > res.data.totalSize) {
      // 没有下页
      folderResultShow.value = false;
      //请求 文件接口
      page.value = 1;
      getFileList(id);
    }
  }
};

interface breadcrumbType {
  name: any;
  id: number;
}
const initBreadcrumb = () => {
  breadcrumbList.value = []; // 清空面包屑数组
  let firstBreadCrumb = { name: homeName, id: Number(homeId) };
  breadcrumbList.value.push(firstBreadCrumb);
};
// 点击面包屑
const toList = async (item: any) => {
  const index = breadcrumbList.value.findIndex((item: any) => item.id === item.id);
  if (index !== -1) {
    breadcrumbList.value.splice(index + 1);
  }
  page.value = 1;
  folderPage.value = 1;
  finished.value = false;
  listLoading.value = true;
  getFolderList(item.id);
  // getFileList(item.id);
  // await onLoad(page.value);
  // let res = await h5ManagementSystemHomePageList({
  //   managementSystemCatalogId: item.id
  // });
};

const breadcrumbList = ref<breadcrumbType[]>([]);
// 打开文件夹
const toNewFileList = async (item: any) => {
  newId.value = item.managementSystemCatalogId;
  let firstBreadCrumb = { name: item.name, id: item.managementSystemCatalogId };
  breadcrumbList.value.push(firstBreadCrumb);
  fileList.value = [];
  folderList.value = [];
  managementSystemCatalogId.value = item.managementSystemCatalogId;
  getFolderList(item.managementSystemCatalogId);
  // let res = await h5ManagementSystemHomePageList({
  //   managementSystemCatalogId: item.managementSystemCatalogId
  // });
  // folderList.value = res.data.children;
  // fileList.value = res.data.array;
};
// 进入文件详情
const toFile = async (item: any) => {
  if (item.managementSystemFile.suffix == ".pdf") {
    router.push({ path: "/h5/institutional/fileInfo", query: { managementSystemId: item.managementSystemId } });
  } else if (item.managementSystemFile.suffix == ".pptx" || item.managementSystemFile.suffix == ".ppt") {
    showToast("暂不支持预览该类型，请更换电脑端查看");
  } else {
    // window.open("https://view.officeapps.live.com/op/embed.aspx?src=" + item.managementSystemFile.url);
    window.open(
      "https://view.officeapps.live.com/op/embed.aspx?src=" + encodeURIComponent(item.managementSystemFile.url) + "&wdStartOn=1"
    );
    // window.open("https://view.officeapps.live.com/op/view.aspx?src=" + item.managementSystemFile.url);
  }
};
const onRefresh = async () => {
  page.value = 1;
  // folderPage.value = 1;
  // finished.value = false;
  // listLoading.value = true;
  await onLoad(page.value);
  // getFolderList(homeId);
  // setTimeout(() => {
  //   mobileSlippableListRef.value?.finshReFresh();
  // }, 100);
};
const onLoad = (val: number) => {
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      console.log(123);

      // 下拉刷新触发
      fileList.value = [];
      folderList.value = [];
      mobileSlippableListRef.value.loading = false;
      if (newId.value) {
        getFolderList(newId.value);
      } else {
        getFolderList(homeId);
      }
      return;
    }
    if (folderResultShow.value) {
      // 有下页
      // 文件夹
      folderPage.value = val ? val : ++folderPage.value;
      if (newId.value) {
        getFolderList(newId.value);
      } else {
        getFolderList(homeId);
      }
    } else {
      // 文件 ｜｜ 没有下一页
      if (page.value * pageSize.value < totalSize.value && listLoading.value) {
        page.value = val ? val : ++page.value;
        listLoading.value = true;
        getFileList(homeId);
      } else {
        finished.value = true;
      }
    }
  }, 600);
};
onMounted(async () => {
  initBreadcrumb();
  await getFolderList(homeId);
});
</script>

<style scoped lang="scss">
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
// :deep(.van-row) {
//   height: calc(100vh - 200px);
// }

.hidden {
  display: none;
}

:deep(.van-col--24) {
  height: calc(100% - 300px);
}
.content {
  width: 100%;
  background: #fff;
  overflow: scroll;
  display: flex;
  flex: 1;
}
.scrollBox {
  overflow: scroll;
  display: flex;
  flex: 1;
}

.h5-institutionalFile {
  height: 100%;
  background: #fff;
  .typePicker {
    position: fixed;
    right: 25px;
    top: 125px;
    z-index: 30;
    width: 70px;
    height: 70px;
    background: #fff;
    box-shadow: 0px 2px 15px 0px rgba(0, 0, 0, 0.08);
    border-radius: 40px;
  }
  .search-box {
    width: 100%;
    position: fixed;
    top: 0;
    left: 0;
    z-index: 999;
  }
  :deep(.el-breadcrumb__item .el-breadcrumb__inner) {
    white-space: nowrap;
  }

  :deep(.el-breadcrumb__item .el-breadcrumb__inner) {
    height: 32px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 32px;
    color: #999999;
    line-height: 32px;
    text-align: left;
    font-style: normal;
    text-decoration: none;
  }

  :deep(.el-breadcrumb__item:last-child .el-breadcrumb__inner) {
    height: 32px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 400;
    font-size: 32px;
    color: $primary-default-color;
    line-height: 32px;
    text-align: left;
    font-style: normal;
  }

  .breadCrumb-box {
    margin-top: 100px;
    // overflow: hidden;
    width: 90%;
    padding: 0 40px;
    padding-top: 34px;
    height: 100px;

    .breadCrumb {
      display: flex;
      width: 100%;
      overflow-x: scroll;
    }
  }

  .searchRes-box {
    width: 100%;
    padding: 0 40px;
    height: 100px;

    span {
      height: 32px;
      line-height: 32px;
      font-size: 32px;
    }
  }

  :deep(.van-row) .van-pull-refresh {
    width: 100%;
  }

  .list {
    overflow-y: auto;
    flex-wrap: wrap;
    width: 100%;
    align-content: flex-start;
    .con-item-type1 {
      margin-top: 40px;
      padding: 0 20px;
      text-align: center;
      width: 33.33%;
      height: 290px;
      img {
        width: 140px;
        height: 140px;
      }

      .tit {
        margin-top: 5px;
        display: -webkit-box;
        -webkit-box-orient: vertical;
        overflow: hidden;
        -webkit-line-clamp: 2;
        word-wrap: break-word;
        height: 76px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 30px;
        color: #333333;
        line-height: 38px;
        font-style: normal;
      }

      .time {
        margin-top: 20px;
        height: 28px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 28px;
        color: #999999;
        line-height: 28px;
        text-align: center;
        font-style: normal;
      }
    }
    .con-item-type2 {
      padding: 30px 40px;
      width: 100%;
      img {
        margin-right: 16px;
        width: 64px;
        height: 64px;
      }
      .tit {
        width: 500px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
        height: 30px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 30px;
        color: #333333;
        line-height: 30px;
        font-style: normal;
      }
      .time {
        margin-top: 20px;
        height: 26px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 26px;
        color: #999999;
        line-height: 26px;
        text-align: left;
        font-style: normal;
      }
    }
  }
}
</style>
