<template>
  <div class="updateList">
    <div class="content" v-if="listcon.length > 0" @touchmove="handleTouch">
      <div class="scrollBox">
        <mobileSlippableList
          ref="mobileSlippableListRef"
          :backTopType="{ backTop: true, customBack: true }"
          @on-refresh="onRefresh"
          id="scrollBoxRef"
        >
          <van-list
            :offset="20"
            :immediate-check="false"
            v-model:loading="listLoading"
            :finished="finished"
            finished-text="没有更多了"
            @load="onLoad"
          >
            <div v-for="item in contentList" :key="item.versionUpdateId" class="flex-box flex-ver-h-left" @click="toDetail(item)">
              <div :class="item.isExtra ? 'time-header' : 'update-con flex-box flex-ver-v'">
                <div class="flex-box" v-if="item.isExtra">{{ item.year }}年</div>
                <div v-else class="flex-box" style="width: 100%">
                  <div class="date">{{ parseTime(item.releaseTime, "{m}-{d}") }}</div>
                  <div class="title">{{ item.title }}</div>
                </div>
              </div>
            </div>
          </van-list>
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

const router = useRouter();
import { h5VersionUpdateList } from "@/api/H5/update";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const page = ref(1);
const pageSize = ref(15);
const totalSize = ref(1);
const currentYearMonth: any = ref(null);
const listLoading = ref(false);
const finished = ref(false);
const handleTouch = (e: any) => {
  e._isScroller = true;
};
// const onSearch = (val: any) => {
//   onCancel(val);
// };
const onLoad = (val: number) => {
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      contentList.value = [];
      mobileSlippableListRef.value.loading = false;
      getList();
      return;
    }
    if (page.value * pageSize.value < totalSize.value && listLoading.value) {
      page.value = val ? val : ++page.value;
      listLoading.value = true;
      getList();
    } else {
      finished.value = true;
    }
  }, 600);
};
const toDetail = (item: any) => {
  if (item.versionUpdateId) {
    router.push({
      path: "/h5/updateCenter/updateInfo",
      query: {
        id: item.versionUpdateId
      }
    });
  }
};
// 列表
interface list {
  versionUpdateId: number;
  releaseTime: string | number;
  title: string;
  isExtra: any;
  year: any;
  month: any;
}

const listcon = ref<list[]>([]);
const contentList = ref<list[]>([]);
const getList = async () => {
  // 将 finished 的值设为 false，表示列表获取未完成
  finished.value = false;
  // 如果当前页码是 1，则将列表容器清空
  if (page.value === 1) {
    listcon.value = [];
  }
  // 创建请求数据对象，包含当前页码和每页显示的数量
  let postData = {
    page: page.value,
    size: pageSize.value
  };
  //   let res = await h5VersionUpdateList(postData);
  let res = await h5VersionUpdateList(postData);
  if (res.code === 20000) {
    // 将获取到的数据赋值给列表容器
    listcon.value = res.data.array;
    // 用于存储动态添加的列表项
    let addDynamicList: any = [];
    // 遍历克隆后的列表
    listcon.value.forEach((item: any) => {
      // 解析发布时间，获取年和月的格式
      const yearMonth = parseTime(item.releaseTime, `{y}`);
      const year = parseTime(item.releaseTime, `{y}`);

      // 判断当前年-月是否已存在于 contentList 中，第一次获取列表时直接设为 false
      let result = page.value !== 1 ? contentList.value.some((x: any) => x.yearMonth === yearMonth) : false;
      // 如果年-月与当前年-月不同且不在 contentList 中
      if (yearMonth !== currentYearMonth.value && !result) {
        // 添加带有年份、月份和 isExtra 标志的对象到动态列表中
        addDynamicList.push({
          year,
          isExtra: true
        });
        // 更新当前年-月的值
        currentYearMonth.value = yearMonth;
      }

      // 添加带有年-月、isTeam 标志和原始数据项的对象到动态列表中
      addDynamicList.push({
        yearMonth,
        isTeam: true,
        ...item
      });
    });
    // 如果不是第一页 将动态列表添加到 contentList 中
    if (page.value !== 1) {
      contentList.value.push(...addDynamicList);
    } else {
      // 如果是第一页 直接将动态列表赋值给 contentList
      contentList.value = addDynamicList;
      if (res.data.totalSize < pageSize.value) {
        finished.value = true;
      }
    }
    // 加载完成
    listLoading.value = false;
    totalSize.value = res.data.totalSize;
  }
};
const onRefresh = async () => {
  page.value = 1;
  await onLoad(page.value);
};
// const handleScroll = () => {
//   let parents: any = document.getElementById("scrollBoxRef");
//   //请求有数据的情况下才滚动
//   parents &&
//     parents?.scrollTo({
//       top: 0,
//       behavior: "smooth" // 可选，使滚动平滑});
//     });
//   setTimeout(() => {
//     getList();
//   }, 500);
// };
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
:deep(.van-search) .van-search__content {
  border-radius: 40px;
}

.updateList {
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

  .content {
    display: flex;
    width: 100%;
    flex: 1;
    overflow: hidden;
    background: #fff;
    padding: 30px 20px 0 20px;

    .scrollBox {
      overflow: hidden;
      display: flex;
      flex: 1;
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

    .update-con {
      margin-bottom: 16px;
      width: 100%;
      min-height: 80px;
      flex: 1;
      padding: 0 16px;

      .title {
        width: 85%;
        background: #f8f9fd;
        border-radius: 8px;
        padding: 20px 16px;
        font-weight: 500;
        font-size: 28px;
        line-height: 32px;
        text-align: left;
        font-style: normal;
        color: #333333;
      }
      .date {
        padding-top: 20px;
        width: 15%;
        margin-right: 20px;
        height: 28px;
        font-weight: 500;
        font-size: 28px;
        color: #333333;
        line-height: 28px;
        text-align: left;
        font-style: normal;
      }

      .color-blue {
        color: $primary-color;
        margin-left: 0px !important;
      }
    }
  }
}
</style>
