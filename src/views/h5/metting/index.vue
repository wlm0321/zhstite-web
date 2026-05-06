<template>
  <div class="h5-metting" @touchmove="handleTouch">
    <div class="top flex-box">
      <div class="content" v-for="(item, index) in leftList" :key="index" @click="toJump(item)">
        <div v-if="item.show">
          <svgIcon v-if="!item.img" icon-class="icon-schedule" class="left-img"></svgIcon>
          <img v-else :src="item.img" alt="" class="left-img" />
          <div class="color-333 font14 left-font">{{ item.name }}</div>
        </div>
      </div>
    </div>
    <div class="bottom flex1 flex-box">
      <div class="h50">
        <div class="today">待开始的会议</div>
        <div v-if="rightList?.length" class="noData">
          <div class="list-con flex-box" v-for="item in rightList" :key="item.meetingRecordId" @click="toDetail(item)">
            <div class="flex-box w100p">
              <div>
                <img v-if="item.meetingWayType !== 101" src="@/assets/H5/metting/video.png" class="list-img" />
                <img v-else src="@/assets/H5/metting/metting.png" class="list-img" />
              </div>
              <div class="w85p">
                <div class="name over-nowrap">{{ item.title }}</div>
                <div class="flex-box flex-between">
                  <div class="times">{{ parseTime(item.startTime, "{h}:{i}") }} - {{ parseTime(item.endTime, "{h}:{i}") }}</div>
                  <div class="statusintro times">{{ item.MeetingStatusIntro }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div v-else class="noData flex-box flex-ver">
          <div class="color-999">暂无数据</div>
        </div>
      </div>
      <div class="h50 mtop10">
        <div class="today">历史会议</div>
        <div v-if="historyList?.length" class="noData">
          <div class="list-con flex-box" v-for="item in historyList" :key="item.meetingRecordId" @click="toDetail(item)">
            <div class="flex-box w100p">
              <div><img src="@/assets/H5/metting/metting.png" class="list-img" /></div>
              <div class="w85p">
                <div class="name over-nowrap">{{ item.title }}</div>
                <div class="flex-box flex-between">
                  <div class="times">
                    {{ parseTime(item.startTime, "{m}-{d} {h}:{i}") }} - {{ parseTime(item.endTime, "{m}-{d} {h}:{i}") }}
                  </div>
                  <div class="statusintro times">{{ item.MeetingStatusIntro }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div v-else class="noData flex-box flex-ver">
          <div class="color-999">暂无数据</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { meetingh5RecordList } from "@/api/H5/metting";
import { useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";
const router = useRouter();
import { parseTime } from "@/utils";
import moment from "moment";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const handleTouch = (e: any) => {
  e._isScroller = true;
};

let leftList: any = reactive([
  {
    name: "新建会议",
    img: new URL("@/assets/workbench/metting/huiyi.png", import.meta.url).href,
    url: "/h5/metting/mettingAdd",
    show: true
  },
  {
    name: "会议记录",
    img: new URL("@/assets/workbench/metting/jilu.png", import.meta.url).href,
    url: "/h5/metting/mettingRecord",
    show: true
  },
  {
    name: "会议日程",
    url: "/h5/metting/mettingSchdule",
    show: userInfo.value.accessCodes?.includes("705694")
  }
]);

const toJump = (item: any) => {
  if (item.url) {
    router.push(`${item.url}`);
  }
};
const toDetail = (item: any) => {
  router.push(`/h5/metting/mettingRecordInfo?id=${item.meetingRecordId}`);
};
const nowDate = ref();
nowDate.value = parseTime(new Date().getTime(), "{m}月{d}日");

interface rightListType {
  title: string;
  meetingRecordId: number;
  startTime: string;
  endTime: string;
  MeetingStatusIntro: string;
}
const rightList: any = ref<rightListType[]>([]);
const historyList: any = ref<rightListType[]>([]);

const getmeetingRecordList = () => {
  let params = {
    page: 1,
    size: 9999
    // startTime: moment().startOf("day").valueOf() // 去除时间限制
    // endTime: moment().endOf("day").valueOf() // 去除时间限制
  };
  meetingh5RecordList(params).then((res: any) => {
    // rightList.value = res.data?.array;

    // 对获取到的会议记录数据进行筛选和处理
    const filteredRightList = res?.data?.array.filter((item: any) => {
      // 如果是今天，只保留会议中、已结束状态的数据
      return (
        item.MeetingStatusIntro === "即将开始" || item.MeetingStatusIntro === "未开始" || item.MeetingStatusIntro === "会议中"
      );
      // 如果不是今天，不做特殊筛选，照常保留数据
    });
    // 将处理后的结果赋值给 historyList.value
    rightList.value = filteredRightList;
  });
};
const getHistoryList = () => {
  let params = {
    page: 1,
    size: 9999,
    startTime: moment(new Date()).subtract(7, "days").valueOf(),
    endTime: moment().endOf("day").valueOf()
  };
  // 调用 meetingRecordList 函数并传入参数，获取会议记录数据
  meetingh5RecordList(params).then((res: any) => {
    // 对获取到的会议记录数据进行筛选和处理
    const filteredHistoryList = res?.data?.array.filter((item: any) => {
      // 只保留已结束状态的数据
      return item.MeetingStatusIntro === "已结束";
    });
    // 将处理后的结果赋值给 historyList.value
    historyList.value = filteredHistoryList;
  });
};
onMounted(() => {
  getmeetingRecordList();
  getHistoryList();
});
</script>

<style scoped lang="scss">
.h5-metting {
  height: 100vh;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  .top {
    width: 100%;
    height: 216px;
    background: #f2f2f5;
    .content {
      width: 50%;
      text-align: center;
      cursor: pointer;
      height: 216px;
      display: flex;
      align-items: center;
      justify-content: center;
      .left-img {
        width: 90px;
        height: 90px;
      }
      .left-font {
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        margin-top: 5px;
      }
    }
  }
  .bottom {
    padding: 40px 30px;
    flex-direction: column;
    overflow: hidden;
    .w100p {
      width: 100%;
    }
    .w85p {
      width: 85%;
    }
    .h50 {
      width: 100%;
      height: 50%;
      // background: red;
      .noData {
        width: 100%;
        height: calc(100% - 100px);
        overflow-y: auto;
        // background: blue;
        .list-con {
          width: 100%;
          height: 90px;
          margin-bottom: 30px;
          .list-img {
            width: 90px;
            height: 90px;
            margin-right: 26px;
          }
          .name {
            font-size: 28px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 500;
            color: #333333;
          }
          .times {
            font-size: 28px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 400;
            color: #666666;
            margin-top: 10px;
          }
        }
      }
    }
    .mtop10 {
      margin-top: 10px;
    }
    .today {
      font-size: 32px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      margin-bottom: 50px;
    }
  }
}
</style>
