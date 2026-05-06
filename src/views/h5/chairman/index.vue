<template>
  <div class="h5-chairman">
    <form action="/">
      <van-search
        v-model="title"
        placeholder="请输入标题"
        @search="onSearch"
        @blur="onInput"
        @cancel="onCancel"
        @clear="onClear"
      />
    </form>
    <el-scrollbar class="year-list" @touchmove="handleTouch">
      <div class="flex-box">
        <div
          v-for="(item, index) in yearList"
          :key="item.sequence"
          :class="active === index ? 'years active' : 'years'"
          @click="changeYear(item, index)"
        >
          <span>{{ item.value }}</span>
        </div>
      </div>
    </el-scrollbar>
    <div class="h5-chairman-con" v-if="listcon.length > 0" @touchmove="handleTouch">
      <div class="scrollBox">
        <mobileSlippableList
          ref="mobileSlippableListRef"
          :backTopType="{ backTop: true, customBack: true }"
          @on-refresh="onRefresh"
          id="scrollBoxRef"
          ><el-watermark :content="config.content" :font="config.font">
            <van-list
              :offset="20"
              :immediate-check="false"
              v-model:loading="listLoading"
              :finished="finished"
              finished-text="没有更多了"
              @load="onLoad"
            >
              <div v-for="item in topList" :key="item.trendsOfChairmanId" class="mb10 flex-box flex-ver" @click="toDetail(item)">
                <div class="right">
                  <div class="flex-box flex-ver-v">
                    <img v-if="item.top === 1" class="top" src="@/assets/H5/top.png" />
                    <div class="date">{{ parseTime(item.publishTime, "{m}/{d}") }}</div>
                    <div class="title color-blue">{{ item.title }}</div>
                  </div>
                </div>
              </div>
              <div
                v-for="item in contentList"
                :key="item.trendsOfChairmanId"
                class="tredns-item flex-box flex-ver-h-left"
                @click="toDetail(item)"
              >
                <div :class="item.isExtra ? 'time-header' : 'right flex-box flex-ver-v'">
                  <div class="flex-box" v-if="item.isExtra">{{ item.year }}年{{ item.month }}月</div>
                  <div class="flex-box flex-ver-v">
                    <div class="date">{{ parseTime(item.publishTime, "{m}/{d}") }}</div>
                    <div class="title">{{ item.title }}</div>
                  </div>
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
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
import { cloneDeep } from "lodash";
import { isIosOrAndroid } from "@/utils/is";

const router = useRouter();
import { chairmanH5Year, h5TrendsOfChairmanList } from "@/api/H5/chairman";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const title = ref("");
const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const currentYearMonth: any = ref(null);
const listLoading = ref(false);
const finished = ref(false);
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const onSearch = (val: any) => {
  onCancel(val);
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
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
const onLoad = (val: number) => {
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      contentList.value = [];
      topList.value = [];
      mobileSlippableListRef.value.loading = false;
      geth5TrendsOfChairmanList();
      return;
    }
    if (page.value * pageSize.value < totalSize.value && listLoading.value) {
      page.value = val ? val : ++page.value;
      listLoading.value = true;
      geth5TrendsOfChairmanList();
    } else {
      finished.value = true;
    }
  }, 600);
};
const toDetail = (item: any) => {
  if (item.trendsOfChairmanId) {
    router.push({
      path: "/h5/chairmanDynamic/info",
      query: {
        id: item.trendsOfChairmanId
      }
    });
  }
};
// 获取年份
const active = ref(0);
interface tableData {
  sequence: number;
  value: string | number;
}
const yearList = ref<tableData[]>([]);
const getYear = () => {
  chairmanH5Year().then((res: any) => {
    yearList.value = res.data.array;
    yearList.value.unshift({
      sequence: 0,
      value: "全部"
    });
  });
};
getYear();
const yearNum = ref();
const changeYear = (item: any, index: number) => {
  active.value = index;
  page.value = 1;
  pageSize.value = 10;
  totalSize.value = 1;
  listcon.value = [];
  contentList.value = [];
  topList.value = [];
  if (item.value === "全部") {
    yearNum.value = "";
  } else {
    yearNum.value = item.value;
  }
  geth5TrendsOfChairmanList();
};
// 列表
interface list {
  trendsOfChairmanId: number;
  publishTime: string | number;
  title: string;
  top: number;
  isExtra: any;
  year: any;
  month: any;
}

const listcon = ref<list[]>([]);
const topList = ref<list[]>([]);
const contentList = ref<list[]>([]);
const geth5TrendsOfChairmanList = async () => {
  finished.value = false;
  if (page.value === 1) {
    listcon.value = [];
  }
  let postData = {
    title: title.value,
    year: yearNum.value,
    page: page.value,
    size: pageSize.value
  };
  let res = await h5TrendsOfChairmanList(postData);
  if (res.code === 20000) {
    listcon.value = res.data.array;
    let cloneList = cloneDeep(res.data.array.filter((item: any) => item.top === 0));
    topList.value = res.data.array.filter((item: any) => item.top === 1);
    let addDynamicList: any = [];
    cloneList.forEach((item: any) => {
      const yearMonth = parseTime(item.publishTime, `{y}-{m}`);
      const year = parseTime(item.publishTime, `{y}`);
      const month = parseTime(item.publishTime, `{m}`);

      let result = page.value !== 1 ? contentList.value.some((x: any) => x.yearMonth === yearMonth) : false;
      //第一次
      if (yearMonth !== currentYearMonth.value && !result) {
        addDynamicList.push({
          year,
          month,
          isExtra: true
        });
        currentYearMonth.value = yearMonth;
      }

      addDynamicList.push({
        yearMonth,
        isTeam: true,
        ...item
      });
    });
    if (page.value !== 1) {
      contentList.value.push(...addDynamicList);
    } else {
      contentList.value = addDynamicList;
      if (res.data.totalSize < pageSize.value) {
        finished.value = true;
      }
    }
    listLoading.value = false;
    totalSize.value = res.data.totalSize;
  }
};
const onRefresh = async () => {
  page.value = 1;
  await onLoad(page.value);
};
const handleScroll = () => {
  let parents: any = document.getElementById("scrollBoxRef");
  //请求有数据的情况下才滚动
  parents &&
    parents?.scrollTo({
      top: 0,
      behavior: "smooth" // 可选，使滚动平滑});
    });
  setTimeout(() => {
    geth5TrendsOfChairmanList();
  }, 500);
};
// ios 点完成触发
const onInput = (event: any) => {
  console.log(event, event.key);
  let ifIosOrAndroid = isIosOrAndroid();
  console.log(ifIosOrAndroid, "ifIosOrAndroid");
  if (ifIosOrAndroid === "ios") {
    geth5TrendsOfChairmanList();
  }
};
onMounted(() => {
  geth5TrendsOfChairmanList();
});
</script>

<style scoped lang="scss">
:deep(.van-search) .van-search__content {
  border-radius: 40px;
}

.h5-chairman {
  -webkit-overflow-scrolling: touch;
  overflow: hidden;
  overflow-x: hidden;
  height: 100vh;
  display: flex;
  flex-direction: column;
  background: #f2f2f5;

  ::-webkit-scrollbar {
    display: none;
  }

  .year-list {
    height: 90px;
    min-height: 90px;
    background: #fff;
    padding: 10px 30px;

    :deep(.el-scrollbar__bar.is-horizontal) {
      height: 0;
    }

    .years {
      width: 148px;
      height: 70px;
      line-height: 70px;
      background: #f9f9f9;
      border-radius: 6px;
      color: #999;
      font-size: 32px;
      text-align: center;
      margin-right: 10px;
      flex-shrink: 0;
    }

    .active {
      background: $primary-color;
      color: #fff;
    }
  }

  .h5-chairman-con {
    display: flex;
    width: 100%;
    flex: 1;
    overflow: hidden;
    background: #fff;
    margin-top: 10px;
    padding: 30px 20px 0 20px;

    .scrollBox {
      overflow: hidden;
      display: flex;
      flex: 1;
    }

    .tredns-item {
      margin-bottom: 18px;
    }

    .yearMonth {
      height: 32px;
      font-weight: 500;
      font-size: 32px;
      color: #333333;
      line-height: 32px;
      text-align: left;
      font-style: normal;
    }

    .date {
      margin-right: 20px;
      height: 28px;
      font-weight: 500;
      font-size: 28px;
      color: #333333;
      line-height: 28px;
      text-align: left;
      font-style: normal;
    }

    .year {
      font-size: 34px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #999999;
    }

    .time-header {
      margin-top: 16px;
      margin-bottom: 12px;
      height: 32px;
      font-weight: 500;
      font-size: 32px;
      color: #333333;
      line-height: 32px;
      text-align: left;
      font-style: normal;
    }

    .right {
      width: 690px;
      height: 80px;
      flex: 1;
      background: #f8f9fd;
      border-radius: 8px;
      padding: 13px 16px;

      .top {
        height: 54px;
        width: 54px;
        margin-right: 12px;
        // min-width: 70px;
        // height: 100%;
        // background: rgb(237, 77, 61);
        // color: #fff;
        // font-size: 24px;
        // text-align: center;
        // border-radius: 12px;
        // padding: 6px;
        // margin-right: 20px;
      }

      .title {
        height: 28px;
        font-weight: 500;
        font-size: 28px;
        line-height: 28px;
        text-align: left;
        font-style: normal;
        width: 600px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
        color: #333333;
      }

      .color-blue {
        color: $primary-color;
        margin-left: 0px !important;
      }
    }
  }
}
</style>
