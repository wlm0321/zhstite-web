<template>
  <div class="file">
    <div class="flex-box">
      <form action="/" class="search">
        <van-search v-model="title" placeholder="请输入标题" @search="onSearch" @cancel="onCancel" @clear="onClear" />
      </form>
      <div class="organizes">
        <div class="organize-box flex-box flex-between" @click="changeOrganize">
          <div class="organize-name text-ellipsis">{{ organizeName }}</div>
          <img src="https://test-bucket.zhihanyun.com/portal/1712559864171_h5fileSelect.png" alt="" />
        </div>
      </div>
      <van-popup v-model:show="show" round position="bottom" :style="{ height: '50%' }"
        ><van-picker
          :columns="organizeList"
          @confirm="confirmSupplier"
          @cancel="cancelSupplier"
          :columns-field-names="supplierNameFormat"
        />
      </van-popup>
    </div>
    <van-tabs class="tabs" v-model:active="active" color="#004a9a" title-active-color="#004a9a" @click-tab="onClickTab">
      <van-tab title="全部"></van-tab>
      <van-tab title="文件"></van-tab>
      <van-tab title="通知"></van-tab>
      <van-tab title="党群"></van-tab>
    </van-tabs>
    <div class="content" v-if="list.length > 0" @touchmove="handleTouch">
      <div class="scrollBox">
        <mobileSlippableList
          ref="mobileSlippableListRef"
          :backTopType="{ backTop: true, customBack: true }"
          @on-refresh="onRefresh"
          id="scrollBoxRef"
          ><el-watermark :content="config.content" :font="config.font">
            <van-list
              :offset="50"
              :immediate-check="false"
              v-model:loading="listLoading"
              :finished="finished"
              finished-text="没有更多了"
              @load="onLoad"
            >
              <div class="list" v-for="(item, index) in list" :key="item.fileNoticeId + index" @click="toDetail(item)">
                <div class="flex-box flex-ver-v con-h">
                  <img v-if="item.top === 1" class="top" src="@/assets/H5/top.png" />
                  <div :class="item.top === 1 ? 'title color-blue' : 'title'">{{ item.title }}</div>
                </div>
                <div class="flex-box flex-ver-v con-b">
                  <div v-if="item.organizeNames && item.organizeNames?.length" class="tags">{{ item.organizeNames[0] }}</div>
                  <div class="publishTime color-999 ml10">{{ parseTime(item.publishTime, "{y}-{m}-{d}") }}</div>
                </div>
              </div>
            </van-list>
          </el-watermark>
        </mobileSlippableList>
      </div>
    </div>
    <van-empty v-else class="h100p" description="暂无数据" />
    <!-- 新增一行 -->
    <!-- <div></div> -->
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
import { h5FileNoticeList } from "@/api/H5/file";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { myVisiblePortalAndAllParentList } from "@/api/home";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);
interface supplierListData {
  shortName: string;
  organizeId: any;
}
const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const listLoading = ref(false);
const finished = ref(false);
const show = ref(false);
const title = ref("");
const organizeName = ref("全部");
const organizeId = ref("");
const organizeList = ref<supplierListData[]>([]);
const router = useRouter();

const fileNoticeType = ref();
const onSearch = (val: any) => {
  onCancel(val);
};
const onLoad = (val: number) => {
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      list.value = [];
      mobileSlippableListRef.value.loading = false;
      geth5fileList();
      return;
    }
    if (page.value * pageSize.value < totalSize.value && listLoading.value) {
      page.value = val ? val : ++page.value;
      listLoading.value = true;
      geth5fileList();
    } else {
      finished.value = true;
    }
  }, 600);
};
const onCancel = async (val: any) => {
  page.value = 1;
  title.value = val || "";
  await handleScroll();
};
const onClear = async () => {
  page.value = 1;
  title.value = "";
  await handleScroll();
};
const supplierNameFormat = {
  text: "shortName",
  value: "id"
};
interface fileList {
  fileNoticeId: number;
  publishTime: string | number;
  introduction: string;
  title: string;
  content: string;
  top: number;
  organizeNames: string[] | null | undefined;
}
const list = ref<fileList[]>([]);
const active = ref(0);
const toDetail = (item: any) => {
  router.push({
    path: "/h5/fileMessage/info",
    query: {
      fileNoticeId: item.fileNoticeId
    }
  });
};
const changeOrganize = () => {
  show.value = true;
};
const cancelSupplier = () => {
  show.value = false;
};
const confirmSupplier = (a: any) => {
  page.value = 1;
  organizeName.value = a.selectedOptions[0].shortName;
  organizeId.value = a.selectedOptions[0].id;
  show.value = false;
  geth5fileList();
};
const onClickTab = (res: any) => {
  page.value = 1;
  pageSize.value = 10;
  totalSize.value = 1;
  list.value = [];
  switch (res.title) {
    case "全部":
      fileNoticeType.value = "";
      break;
    case "文件":
      fileNoticeType.value = 101;
      break;
    case "通知":
      fileNoticeType.value = 102;
      break;
    case "党群":
      fileNoticeType.value = 103;
      break;
    default:
      break;
  }
  geth5fileList();
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const geth5fileList = () => {
  finished.value = false;
  if (page.value === 1) {
    list.value = [];
  }
  h5FileNoticeList({
    organizeId: organizeId.value,
    title: title.value,
    fileNoticeType: fileNoticeType.value,
    size: pageSize.value,
    page: page.value,
    status: 101
  }).then((res: any) => {
    if (page.value !== 1) {
      list.value.push(...res.data.array);
    } else {
      list.value = res.data.array;
      if (res.data.totalSize < pageSize.value) {
        finished.value = true;
      }
    }
    listLoading.value = false;
    totalSize.value = res.data.totalSize;
  });
};
const getH5OrganizeList = () => {
  myVisiblePortalAndAllParentList().then((res: any) => {
    organizeList.value = res.data.array;
    organizeList.value.unshift({ shortName: "全部", organizeId: "" });
  });
};
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const onRefresh = async () => {
  page.value = 1;
  await onLoad(page.value);
};
const handleScroll = () => {
  let parents: any = document.getElementById("scrollBoxRef");
  nextTick(() => {
    parents &&
      parents?.scrollTo({
        top: 0,
        behavior: "smooth" // 可选，使滚动平滑});
      });
  });
  setTimeout(() => {
    geth5fileList();
  }, 500);
};
//解决 h5滑不动问题
const toachScroll = () => {
  let scrollBox: any = document.querySelector(".scrollBox");
  console.log(scrollBox, "scrollBox");
  scrollBox?.addEventListener("touchmove", (e: any) => e.stopPropagation(), false);
  let list: any = document.querySelector(".list");
  console.log(list, "list");
  list?.addEventListener("touchmove", (e: any) => e.stopPropagation(), false);
};
onMounted(() => {
  geth5fileList();
  getH5OrganizeList();
  nextTick(() => {
    toachScroll();
  });
});
</script>

<style scoped lang="scss">
.file {
  height: 100vh;
  background: #f2f2f5;
  display: flex;
  flex-direction: column;
  overflow: hidden;

  ::-webkit-scrollbar {
    display: none;
  }
  .organizes {
    margin-left: -20px;
    width: 45%;
    background: #ffffff;
    display: flex;
    align-items: center;
    .organize-box {
      width: 100%;
      border-left: 1px solid #e6e6e6;
      display: flex;
      padding-right: 30px;
      align-items: center;
      height: 45px;
      .organize-name {
        padding-left: 20px;
        min-width: 160px;
        // height: 32px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 32px;
        color: #333333;
        text-align: center;
        font-style: normal;
      }
      img {
        height: 22px;
        width: 22px;
      }
    }
  }
  .header {
    display: flex;
    width: 100%;
  }

  .tabs-active {
    color: $primary-color !important;
  }

  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }

  .tabs {
    font-size: 32px;
    color: #333;
  }

  .content {
    display: flex;
    width: 100%;
    background: #fff;
    margin-top: 10px;
    padding: 0px 40px;
    flex: 1;
    overflow: hidden;

    .list {
      overflow: auto;
      -webkit-overflow-scrolling: touch;
      border-bottom: 1px solid #e5e5e5;

      .con-h {
        height: 32px;
        margin-top: 30px;
        margin-bottom: 20px;
        display: flex;
        align-items: center;
      }

      .con-b {
        margin-bottom: 20px;
      }

      .top {
        height: 54px;
        width: 54px;
        margin-right: 12px;
      }

      .title {
        height: 32px;
        line-height: 32px;
        width: 100%;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
        font-size: 32px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: #333333;
      }

      .introduction {
        font-size: 32px;
        color: #666666;
      }

      .color-blue {
        color: $primary-color;
      }

      .tags {
        line-height: 24px;
        height: 36px;
        font-size: 24px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #2e65df;
        background: #dfe9ff;
        padding: 6px 12px;
        border-radius: 8px;
      }

      .publishTime {
        height: 28px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 28px;
        color: #999999;
        line-height: 28px;
        text-align: left;
        font-style: normal;
      }
    }
  }

  .scrollBox {
    overflow: scroll;
    display: flex;
    flex: 1;
  }
}

:deep(.van-tab__text--ellipsis) {
  height: 32px;
  font-family: PingFangSC, PingFang SC;
  font-weight: 400;
  font-size: 32px;
  line-height: 32px;
  text-align: center;
  font-style: normal;
}
</style>
