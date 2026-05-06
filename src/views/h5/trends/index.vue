<template>
  <div class="h5-trends flex-box flex-direction-c" @touchmove="handleTouch">
    <van-tabs
      class="tabs"
      v-model:active="tabsActive"
      ontouchstart=""
      color="#004A9A"
      title-active-color="#004A9A"
      @click-tab="clickTab"
    >
      <van-tab title="总部"></van-tab>
      <van-tab title="经营机构"></van-tab>
    </van-tabs>
    <div class="timePicker flex-box flex-ver">
      <div v-if="!selectTime" class="trendsHead-time" @click="showPopup">全部动态 <van-icon name="arrow-down" /></div>
      <div v-else class="trendsHead-time">
        <span @click="showPopup">{{ selectTime }} </span><van-icon style="z-index: 1" name="close" @click="cancelCheck" />
      </div>
    </div>
    <van-popup v-model:show="show" position="bottom" :style="{ height: '50%' }" round>
      <van-date-picker
        v-model="currentDate"
        @confirm="datePickerSubmit"
        @cancel="datePickerCancel"
        title="选择年月"
        :columns-type="columnsType"
      />
    </van-popup>
    <div class="flex-box flex1" style="overflow: hidden">
      <mobileSlippableList
        v-if="trendsList.length"
        ref="mobileSlippableListRef"
        :backTopType="{ backTop: true, customBack: true }"
        @on-refresh="onRefresh"
        id="scrollBoxRef"
        ><el-watermark :content="config.content" :font="config.font">
          <div class="trendsBody flex-box flex1">
            <div class="add-box flex-box flex-ver" @click="add">
              <span>添加动态</span>
            </div>
            <van-list
              :offset="20"
              :immediate-check="false"
              v-model:loading="listLoading"
              :finished="finished"
              finished-text="没有更多了"
              @load="onLoad"
            >
              <div class="trends-box">
                <div v-for="(item, index) in trendsList" :key="'trendsList' + index" class="trends-item">
                  <div class="date">{{ parseTime(item.createTime, "{m}.{d}") }}</div>
                  <div class="yearMonth" v-if="item.isExtra">
                    <div>{{ item.year }}</div>
                    <div class="flex-box flex-ver-h-right">{{ item.month }}月</div>
                  </div>
                  <div v-if="!item.isExtra" class="trends" @click="toDetail(item)">
                    <div v-if="item.isTeam === false" class="trends-head mle">{{ item.content }}</div>
                    <div v-if="item.isTeam === true" class="trends-head mle">{{ item.workContent }}</div>
                    <div v-if="item.isTeam === false" class="one-box flex-box flex-between">
                      <div class="one-line">发起部门：</div>
                      <div class="trends-con">{{ item.initiateDepartment }}</div>
                    </div>
                    <div v-if="item.isTeam === true" class="two-box flex-box flex-between">
                      <div class="two-line">动态去向：</div>
                      <div class="trends-con">{{ item.destination }}</div>
                    </div>
                    <div v-if="item.isTeam === false" class="two-box flex-box flex-between">
                      <div class="two-line">出差人：</div>
                      <div class="trends-con">{{ item.headName }}</div>
                    </div>
                    <div v-if="item.isTeam === true" class="two-box flex-box flex-between">
                      <div class="two-line">动态人员：</div>
                      <div class="trends-con">{{ item.name }}</div>
                    </div>
                    <div class="three-box flex-box flex-between">
                      <div class="three-line">出差时间：</div>
                      <div class="trends-con">
                        {{ parseTime(item.expectStartTime, "{y}-{m}-{d}") }} 至 {{ parseTime(item.expectEndTime, "{y}-{m}-{d}") }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </van-list>
          </div>
        </el-watermark>
      </mobileSlippableList>
      <div v-else class="flex-box flex-ver" style="margin: auto"><van-empty description="暂无数据" /></div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { h5businessTripList, h5businessTripTeamList } from "@/api/H5/trends";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { parseTime } from "@/utils";
// import { cloneDeep } from "lodash";
import { ref } from "vue";
import { useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const router = useRouter();
const tabsActive = ref(0);
const listType = ref(101);

const handleTouch = (e: any) => {
  e._isScroller = true;
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});

const clickTab = (res: any) => {
  page.value = 1;
  handleScroll();
  switch (res.title) {
    case "总部":
      listType.value = 101;
      getList("");
      break;
    case "经营机构":
      listType.value = 102;
      getTeamList("");
      break;
    default:
      break;
  }
  // 重置 selectTime
  selectTime.value = null;
};

const cancelCheck = () => {
  selectTime.value = null;
  handleScroll();
  if (listType.value == 101) {
    getList("");
  } else {
    getTeamList("");
  }
};

const show = ref(false);
const showPopup = () => {
  show.value = true;
};
// 默认选中当前月份
const currentDate: any = ref([new Date().getFullYear(), new Date().getMonth() + 1]);
const columnsType: any = ["year", "month"];
const selectTime = ref();
const datePickerSubmit = (res: any) => {
  handleScroll();
  page.value = 1;
  selectTime.value = res.selectedValues.join("-");
  show.value = false;
  const timeDate = new Date(selectTime.value);
  const timeOffset = timeDate.getTimezoneOffset();
  let fromStartTime = timeDate.getTime() + timeOffset * 60 * 1000;
  let data = {
    fromStartTime: fromStartTime
  };
  if (listType.value === 101) {
    getList(data);
  } else {
    getTeamList(data);
  }
};
const datePickerCancel = () => {
  show.value = false;
};
const add = () => {
  router.push({ path: "/h5/trends/add", query: { type: listType.value } });
};
const toDetail = (item: any) => {
  router.push({
    path: "/h5/trends/add",
    query: {
      type: listType.value,
      businessTripId: item.businessTripId ? item.businessTripId : item.businessTripTeamId
    }
  });
};
const trendsList: any = ref([]);
const mobileSlippableListRef = ref<InstanceType<typeof mobileSlippableList> | null>(null);

const listLoading = ref(false);
const finished = ref(false);
const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const listA: any = ref([]);
const getList = async (item: any) => {
  finished.value = false;
  h5businessTripList({
    page: page.value,
    size: pageSize.value,
    fromStartTime: item.fromStartTime
  }).then((res: any) => {
    listLoading.value = false;
    if (page.value !== 1) {
      listA.value.push(...res.data.array);
    } else {
      if (res.data.totalSize < page.value) {
        finished.value = true;
      }
      listA.value = res.data.array;
    }

    let newList: any = [];
    let currentYearMonth: any = null;
    listA.value.forEach((item: any) => {
      const yearMonth = parseTime(item.createTime, `{y}-{m}`);
      const year = parseTime(item.createTime, `{y}`);
      const month = parseTime(item.createTime, `{m}`);
      if (yearMonth !== currentYearMonth) {
        newList.push({
          year,
          month,
          isExtra: true
        });
        currentYearMonth = yearMonth;
      }
      newList.push({
        yearMonth,
        isTeam: false,
        ...item
      });
    });

    trendsList.value = newList;
    totalSize.value = res.data.totalSize;
  });
};
const getTeamList = async (item: any) => {
  finished.value = false;
  h5businessTripTeamList({
    page: page.value,
    size: pageSize.value,
    fromStartTime: item.fromStartTime
  }).then((res: any) => {
    listLoading.value = false;
    if (page.value !== 1) {
      listA.value.push(...res.data.array);
    } else {
      if (res.data.totalSize < page.value) {
        finished.value = true;
      }
      listA.value = res.data.array;
    }

    let newList: any = [];
    let currentYearMonth: any = null;
    listA.value.forEach((item: any) => {
      const yearMonth = parseTime(item.createTime, `{y}-{m}`);
      const year = parseTime(item.createTime, `{y}`);
      const month = parseTime(item.createTime, `{m}`);

      if (yearMonth !== currentYearMonth) {
        newList.push({
          year,
          month,
          isExtra: true
        });
        currentYearMonth = yearMonth;
      }

      newList.push({
        yearMonth,
        isTeam: true,
        ...item
      });
    });
    trendsList.value = newList;
    totalSize.value = res.data.totalSize;
  });
};
window.onload = function () {
  document.addEventListener("touchstart", function (event) {
    if (event.touches.length > 1) {
      event.preventDefault();
    }
  });

  document.addEventListener("gesturestart", function (event) {
    event.preventDefault();
  });
};
const onLoad = (val: number) => {
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      trendsList.value = [];
      if (listType.value == 101) {
        getList("");
      } else {
        getTeamList("");
      }
      mobileSlippableListRef.value.loading = false;
    }
    if (page.value * pageSize.value <= totalSize.value) {
      page.value = val ? val : ++page.value;
      if (listType.value == 101) {
        getList("");
      } else {
        getTeamList("");
      }
    } else {
      finished.value = true;
    }
  }, 600);
};
const onRefresh = async () => {
  page.value = 1;
  await onLoad(page.value);
  setTimeout(() => {
    mobileSlippableListRef.value?.finshReFresh();
  }, 100);
};
const handleScroll = () => {
  let parents: any = document.getElementById("scrollBoxRef");
  nextTick(() => {
    parents?.scrollTo({
      top: 0,
      behavior: "smooth" // 可选，使滚动平滑});
    });
  });
};
onMounted(() => {
  getList("");
});
</script>

<style scoped lang="scss">
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
html,
body {
  touch-action: manipulation;
  overflow: hidden;
  width: 100%;
  height: 100%;
}

body {
  position: fixed;
  zoom: 100%;
}
.slippableList {
  height: calc(100% - 90px);
  overflow-y: auto;
}
:deep(.van-back-top.van-back-top--active.cu) {
  position: absolute;
  bottom: 146px;
}
.van-list {
  width: 100%;
}
.h5-trends {
  height: 100vh;
  overflow: hidden;
  background: #f2f2f5;
  // background: #f2f2f5;
  .tabs {
    height: 90px;
    font-size: 32px;
    color: #333;
  }
  .timePicker {
    // margin-top: 20px;
    position: fixed;
    right: 20px;
    top: 110px;
    z-index: 1;
    width: 250px;
    height: 70px;
    background: #ffffff;
    box-shadow: 0px 2px 15px 0px rgba(0, 0, 0, 0.08);
    border-radius: 40px;
  }
  .trendsHead-time {
    height: 30px;
    font-family: PingFangSC, PingFang SC;
    font-weight: 500;
    font-size: 30px;
    color: #000;
    line-height: 30px;
    text-align: left;
    font-style: normal;
    span {
      margin-right: 5px;
    }
  }
  :deep(.van-row .van-pull-refresh) {
    width: 100%;
  }
  .trendsBody {
    width: 100%;
    margin-top: 10px;
    position: relative;
    padding: 20px 20px 0 24px;
    height: 100%;
    background: #f2f2f5;
    .add-box {
      z-index: 2;
      position: fixed;
      bottom: 20px;
      width: 590px;
      height: 106px;
      background: $primary-default-color;
      border-radius: 100px;
      left: 0;
      right: 0;
      margin: 0 auto;
      span {
        height: 50px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 36px;
        color: #ffffff;
        line-height: 50px;
        text-align: center;
        font-style: normal;
      }
    }
    .trends-box {
      width: 100%;
      .yearMonth {
        width: 80px;
        // height: 64px;
        font-size: 32px;
        font-weight: 700;
        color: #333333;
        line-height: 36px;
      }
      .trends-item {
        margin-bottom: 20px;
        position: relative;
        &:not(:last-child):after {
          content: "";
          position: absolute;
          left: 100px;
          top: 25px;
          height: calc(100% + 20px);
          width: 1px;
          border: 1px solid #e3e3e3;
        }
        .yearMonth {
          &::after {
            content: "";
            z-index: 1;
            position: absolute;
            left: 90px;
            top: 15px;
            width: 24px;
            height: 24px;
            background: #ffffff;
            border: 2px solid $primary-default-color;
            transform: translateY(-50%);
            border-radius: 50%;
          }
        }
        .date {
          position: absolute;
          height: 28px;
          font-size: 28px;
          font-weight: 500;
          color: #999999;
          line-height: 28px;
          &::after {
            content: "";
            z-index: 0;
            position: absolute;
            left: 92px;
            top: 15px;
            width: 20px;
            height: 20px;
            background: #d4d4d4;
            transform: translateY(-50%);
            border-radius: 50%;
          }
        }

        .trends {
          margin-left: 125px;
          padding: 30px;
          width: auto;
          background: #fff;
          min-height: 226px;
          border-radius: 12px;
          .trends-head {
            font-family: PingFangSC, PingFang SC;
            font-weight: 500;
            font-size: 30px;
            color: #000;
            line-height: 30px;
            text-align: left;
            font-style: normal;
          }
          .one-box {
            margin-top: 31px;
          }
          .two-box,
          .three-box {
            margin-top: 18px;
          }
          .one-line,
          .two-line,
          .three-line {
            overflow: hidden;
            white-space: nowrap;
            text-overflow: ellipsis;
            height: 26px;
            font-size: 26px;
            font-weight: 400;
            color: #999999;
            line-height: 26px;
          }
          .one-line span,
          .two-line span,
          .three-line span {
            height: 26px;
            font-size: 26px;
            font-weight: 400;
            color: #333333;
            line-height: 26px;
          }
          .trends-con {
            height: 26px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 400;
            font-size: 26px;
            color: #333333;
            line-height: 26px;
            text-align: right;
            font-style: normal;
          }
        }
      }
    }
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
:deep(.van-tabs__wrap) {
  height: 100%;
}
</style>
