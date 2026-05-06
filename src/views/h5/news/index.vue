<template>
  <div class="news">
    <div class="flex-box">
      <form action="/">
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
    <van-tabs class="tabs font" v-model:active="active" color="#004a9a" title-active-color="#004a9a" @click-tab="onClickTab">
      <van-tab title="新闻中心"></van-tab>
      <van-tab title="直击一线"></van-tab>
      <van-tab title="转型评述"></van-tab>
      <van-tab title="公示公告"></van-tab>
    </van-tabs>
    <div class="con flex-box flex1" v-if="listCon.length" @touchmove="handleTouch">
      <div class="scrollBox">
        <mobileSlippableList
          ref="mobileSlippableListRef"
          :backTopType="{ backTop: true, customBack: true }"
          @on-refresh="onRefresh"
          id="scrollBoxRef"
          ><el-watermark :content="config.content" :font="config.font">
            <van-list
              :offset="10"
              :immediate-check="false"
              v-model:loading="newListLoading"
              :finished="finished"
              finished-text="没有更多了"
              @load="onLoad"
            >
              <div class="list" v-for="item in listCon" :key="item.newsNoticeId" @click="toDetail(item)">
                <div class="flex-box flex-ver-v mtop15">
                  <img v-if="item.top === 1" class="top" src="@/assets/H5/top.png" />
                  <div :class="item.top === 1 ? 'title color-blue' : 'title'">{{ item.title }}</div>
                </div>
                <div class="flex-box flex-ver-v mbtoom20">
                  <div class="tags">{{ item.organizeName }}</div>
                  <div class="color-999 publishTime">{{ parseTime(item.publishTime, "{y}-{m}-{d}") }}</div>
                </div>
              </div>
            </van-list></el-watermark
          >
        </mobileSlippableList>
      </div>
    </div>
    <van-empty v-else class="h100p" description="暂无数据" />
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { useRouter } from "vue-router";
const router = useRouter();
import { h5NewsNoticeList } from "@/api/H5/news";
import { myVisiblePortalAndAllParentList } from "@/api/home";
import { parseTime } from "@/utils";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);
interface supplierListData {
  shortName: string;
  organizeId: any;
}
const title = ref("");
const onSearch = (val: any) => {
  onCancel(val);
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
const organizeName = ref("全部");
const organizeId = ref("");
const organizeList = ref<supplierListData[]>([]);
const show = ref(false);
const active = ref(0);
const type = ref(101);
const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const newListLoading = ref(false);
const finished = ref(false);

const onLoad = (val: number) => {
  console.log(newListLoading.value);
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      listCon.value = [];
      mobileSlippableListRef.value.loading = false;
      geth5NewsNoticeLis();
      return;
    }
    if (page.value * pageSize.value < totalSize.value && newListLoading.value) {
      page.value = val ? val : ++page.value;
      newListLoading.value = true;
      geth5NewsNoticeLis();
    } else {
      finished.value = true;
    }
  }, 600);
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const onClickTab = (res: any) => {
  page.value = 1;
  pageSize.value = 10;
  totalSize.value = 1;
  listCon.value = [];
  switch (res.title) {
    case "新闻中心":
      type.value = 101;
      break;
    case "直接一线":
      type.value = 102;
      break;
    case "转型评述":
      type.value = 103;
      break;
    case "公示公告":
      type.value = 104;
      break;
    default:
      break;
  }
  geth5NewsNoticeLis();
};
//
interface list {
  newsNoticeId: number;
  publishTime: string | number;
  introduction: string;
  title: string;
  content: string;
  top: number;
  organizeName: string;
}
const listCon = ref<list[]>([]);
const geth5NewsNoticeLis = () => {
  finished.value = false; //false是有数据
  if (page.value === 1) {
    listCon.value = [];
  }
  h5NewsNoticeList({
    organizeId: organizeId.value,
    title: title.value,
    type: type.value,
    size: pageSize.value,
    page: page.value,
    status: 101
  }).then((res: any) => {
    if (page.value !== 1) {
      listCon.value.push(...res.data.array);
    } else {
      listCon.value = res.data.array;
      if (res.data.totalSize < pageSize.value) {
        finished.value = true;
      }
    }
    newListLoading.value = false;
    totalSize.value = res.data.totalSize;
  });
};
const toDetail = (item: any) => {
  router.push({
    path: "/h5/newsBulletin/info",
    query: {
      id: item.newsNoticeId
    }
  });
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
    geth5NewsNoticeLis();
  }, 500);
};
const getH5OrganizeList = () => {
  myVisiblePortalAndAllParentList().then((res: any) => {
    organizeList.value = res.data.array;
    organizeList.value.unshift({ shortName: "全部", organizeId: "" });
  });
};
const confirmSupplier = (a: any) => {
  page.value = 1;
  organizeName.value = a.selectedOptions[0].shortName;
  organizeId.value = a.selectedOptions[0].id;
  show.value = false;
  geth5NewsNoticeLis();
};
const supplierNameFormat = {
  text: "shortName",
  value: "id"
};
const changeOrganize = () => {
  show.value = true;
};
const cancelSupplier = () => {
  show.value = false;
};
onMounted(() => {
  geth5NewsNoticeLis();
  getH5OrganizeList();
});
</script>

<style scoped lang="scss">
.news {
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
  .font {
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
  }

  .tabs {
    font-size: 32px;
    color: #333;
  }

  .con {
    width: 100%;
    background: #fff;
    margin-top: 10px;
    padding: 0px 40px;
    overflow: auto;

    .list {
      border-bottom: 1px solid #e5e5e5;

      .top {
        height: 54px;
        width: 54px;
        margin-right: 12px;
      }
      .mtop15 {
        height: 32px;
        margin-top: 30px;
        margin-bottom: 20px;
        display: flex;
        align-items: center;
      }
      .title {
        width: 100%;
        height: 32px;
        line-height: 32px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
        font-size: 32px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: #333333;
      }
      .color-blue {
        color: $primary-color;
      }
      .mbtoom20 {
        margin-bottom: 20px;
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
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        font-size: 28px;
        margin-left: 20px;
      }

      .font24 {
        font-size: 24px;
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
::-webkit-scrollbar {
  display: none;
}
</style>
