<template>
  <div class="useCarManage flex-box flex-direction-c">
    <div class="top-box flex-box">
      <div
        class="top-content mr30"
        :class="item.show ? '' : 'noshow'"
        v-for="(item, index) in topList"
        :key="index"
        @click="toJump(item)"
      >
        <div class="flex-box flex-ver-v" v-if="item.show">
          <img :src="item.img" alt="" class="top-img" />
          <div class="color-333 font14 top-font">{{ item.name }}</div>
        </div>
      </div>
    </div>
    <div class="content-box flex-box flex1 mt10">
      <div class="left-box flex-box flex-direction-c mr10">
        <div class="today flex-box flex-between mb5">
          <span>待开始的会议</span>
        </div>
        <div v-if="leftList.length" class="noData">
          <div v-for="item in leftList" :key="item.meetingRecordId" @click="toDetail(item)">
            <div v-if="item.isExtra" class="left-monthday">
              {{ item.month }}月{{ item.day }}日
              <span v-if="item.isToday">今天</span>
              <span v-if="item.isTomorrow">明天</span>
            </div>
            <div v-if="!item.isExtra" class="list-con flex-box flex-between">
              <div class="flex-box">
                <div>
                  <img src="@/assets/workbench/metting/inline.png" class="list-img" />
                  <!-- <img src="@/assets/workbench/metting/video.png" class="list-img" /> -->
                </div>
                <div class="flex-box flex-direction-c">
                  <div class="font14 name">{{ item.title }}</div>
                  <div class="address flex-box flex1 flex-ver-v mt3">
                    {{ item.operatorName }}
                    <span v-if="item.meetingWayType === 101" class="ml5 mr10" style="color: black"> 发起的线下会议 </span>
                    <span v-if="item.meetingWayType === 102" class="ml5 mr10" style="color: black"> 发起的视频会议 </span>
                    <span v-if="item.meetingWayType === 103" class="ml5 mr10" style="color: black"> 发起的线下+视频会议 </span>
                    <!-- <span v-if="item.meetingWayType !== 102">{{ item.meetingRoom?.floor }} / {{ item.meetingRoom?.name }}</span> -->
                  </div>
                  <div class="con mt3">
                    {{ item.content }}
                  </div>
                </div>
              </div>
              <div class="w115 text-right">
                <div v-if="item.MeetingStatusIntro == '未开始'" class="address mt5" style="color: #eea038">
                  {{ item.MeetingStatusIntro }}
                </div>
                <div v-if="item.MeetingStatusIntro == '即将开始'" class="address mt5" style="color: #004a9a">
                  {{ item.MeetingStatusIntro }}
                </div>
                <div v-if="item.MeetingStatusIntro == '会议中'" class="address mt5" style="color: #56b889">
                  {{ item.MeetingStatusIntro }}
                </div>
                <div v-if="item.MeetingStatusIntro == '已结束'" class="address mt5" style="color: #999999">
                  {{ item.MeetingStatusIntro }}
                </div>
                <div class="times mt5">{{ parseTime(item.startTime, "{h}:{i}") }}-{{ parseTime(item.endTime, "{h}:{i}") }}</div>
              </div>
              <!-- <div v-if="item.meetingWayType == 102" class="joinMeeting flex-box flex-ver-v">
                <el-button class="add" @click="1 + 1">
                  <span>加入会议</span>
                </el-button>
              </div> -->
            </div>
          </div>
        </div>
        <div v-else class="flex-box flex-ver noData flex1">
          <noRecently></noRecently>
        </div>
      </div>
      <div class="right-box flex-box flex-direction-c flex1">
        <div class="today flex-box flex-between mb5">
          <span>历史会议</span>
          <div class="more flex-box flex-ver" @click="evenMore">
            查看更多<el-icon>
              <ArrowRight />
            </el-icon>
          </div>
        </div>
        <div v-if="historyList.length" class="noData">
          <div
            class="list-con flex-box flex-between"
            v-for="item in historyList"
            :key="item.meetingRecordId"
            @click="toDetail(item)"
          >
            <div class="flex-box flex-direction-c">
              <div class="font14 name">{{ item.title }}</div>
              <div class="address flex-box flex1 flex-ver-v mt3">
                {{ item.operatorName }}
                <span v-if="item.meetingWayType === 101" class="ml5 mr10" style="color: black"> 发起的线下会议 </span>
                <span v-if="item.meetingWayType === 102" class="ml5 mr10" style="color: black"> 发起的视频会议 </span>
                <span v-if="item.meetingWayType === 103" class="ml5 mr10" style="color: black"> 发起的线下+视频会议 </span>
                <!-- <span v-if="item.meetingWayType !== 102">{{ item.meetingRoom?.floor }} / {{ item.meetingRoom?.name }}</span> -->
                <!-- <span class="ml5 mr10" style="color: black"> 发起的线下会议 </span>
                {{ item.meetingRoom?.floor }}/{{ item.meetingRoom?.name }} -->
              </div>
              <div class="con-right mt3">
                {{ item.content }}
              </div>
            </div>
            <div class="w115 text-right">
              <div v-if="item.MeetingStatusIntro == '未开始'" class="address" style="color: #eea038">
                {{ item.MeetingStatusIntro }}
              </div>
              <div v-if="item.MeetingStatusIntro == '即将开始'" class="address" style="color: #004a9a">
                {{ item.MeetingStatusIntro }}
              </div>
              <div v-if="item.MeetingStatusIntro == '会议中'" class="address" style="color: #56b889">
                {{ item.MeetingStatusIntro }}
              </div>
              <div v-if="item.MeetingStatusIntro == '已结束'" class="address" style="color: #999999">
                {{ item.MeetingStatusIntro }}
              </div>
              <div class="times mt5">
                {{ parseTime(item.startTime, "{m}月{d}日") }} {{ parseTime(item.startTime, "{h}:{i}") }}-{{
                  parseTime(item.endTime, "{h}:{i}")
                }}
              </div>
            </div>
          </div>
        </div>
        <div v-else class="flex-box flex-ver flex1 noData">
          <noHistory></noHistory>
        </div>
      </div>
    </div>
    <mettingInfo ref="mettingInfoRef" :id="detailId"></mettingInfo>
  </div>
</template>

<script setup lang="ts">
import mettingInfo from "@/views/workbench/scheduleManage/mettingInfo.vue";
import { meetingRecordList } from "@/api/workbench/metting";
import { useRouter, useRoute } from "vue-router";
import { useUserStore } from "@/store/modules/user";
import noHistory from "./components/noHistory.vue";
import noRecently from "./components/noRecently.vue";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
import { parseTime } from "@/utils";
const router = useRouter();
const route = useRoute();
let topList = reactive([
  {
    name: "新建会议",
    img: new URL("@/assets/workbench/metting/huiyi.png", import.meta.url).href,
    url: "/metting/mettingAdd",
    show: true
  },
  {
    name: "我的会议",
    img: new URL("@/assets/workbench/metting/jilu.png", import.meta.url).href,
    url: "/metting/mettingRecord",
    show: true
  },
  {
    name: "会议室管理",
    img: new URL("@/assets/workbench/metting/guanl.png", import.meta.url).href,
    url: "/metting/mettingManage",
    show: userInfo.value.accessCodes?.includes("314452")
  },
  {
    name: "会议日程",
    img: new URL("@/assets/workbench/metting/shipin.png", import.meta.url).href,
    url: "/metting/schedule",
    show: userInfo.value.accessCodes?.includes("705694")
  }
]);
const leftList: any = ref([]);
const historyList: any = ref([]);
const toJump = (item: any) => {
  let full = route.path.split("/");
  if (item.url) {
    router.push(`/${full[1]}${item.url}`);
  }
};
const mettingInfoRef = ref();
const detailId = ref();
const toDetail = async (item: any) => {
  detailId.value = item.meetingRecordId;
  nextTick(() => {
    mettingInfoRef.value?.openDialog();
  });
};
const evenMore = () => {
  let routePath = route.path.split("/");
  router.push({
    path: `/${routePath[1]}/metting/mettingRecord`,
    query: {}
  });
};
const nowDate = ref();
// 将当前日期格式化为“月日”的形式
nowDate.value = parseTime(new Date().getTime(), "{m}月{d}日");
let nowTime = parseTime(new Date().getTime(), "{y}-{m}-{d}");
// 将当前日期的 00:00:00
const startTime = ref();
startTime.value = new Date(`${nowTime} 00:00:00`).getTime();
// 将当前日期的 23:59:59
const endTime = ref();
endTime.value = new Date(`${nowTime} 23:59:59`).getTime();
// 将当前日期减去一周
const startHisTime = ref();
startHisTime.value = new Date(`${nowTime} 00:00:00`).getTime() - 24 * 60 * 60 * 1000 * 7;

const getmeetingRecordList = async () => {
  let params = {
    page: 1,
    size: 9999
  };
  // 调用 meetingRecordList 函数获取会议记录数据
  let res = await meetingRecordList(params);
  // 定义有效的会议状态数组
  const validStatus = ["即将开始", "未开始", "会议中"];
  // 获取当前日期
  const now = new Date();
  const currentDate = parseTime(now.getTime(), "{y}-{m}-{d}");

  // 对获取到的会议记录数据进行筛选
  const filteredList = res.data?.array.filter((item: any) => {
    // 如果是今天，只保留即将开始和未开始状态的数据
    if (parseTime(item.startTime, "{y}-{m}-{d}") === currentDate) {
      return validStatus.includes(item.MeetingStatusIntro);
    }
    // 如果不是今天，按照原来的逻辑判断
    const meetingDate = parseTime(item.startTime, "{y}-{m}-{d}");
    return meetingDate === currentDate || validStatus.includes(item.MeetingStatusIntro);
  });

  // 对筛选后的结果按照开始时间进行排序
  const sortedList = filteredList.sort((a: any, b: any) => {
    const timeA = new Date(a.startTime).getTime();
    const timeB = new Date(b.startTime).getTime();
    return timeA - timeB;
  });

  let currentMonthDay: any = null;
  let addList: any = [];
  // 遍历排序后的会议记录列表，进行日期分组和数据整理
  sortedList.forEach((item: any) => {
    const monthDay = parseTime(item.startTime, `{m}-{d}`);
    const month = parseTime(item.startTime, `{m}`);
    const day = parseTime(item.startTime, `{d}`);
    let tomorrow: any;
    // 计算明天的日期
    tomorrow = new Date();
    tomorrow.setDate(tomorrow.getDate() + 1);
    const tomorrowMonthDay = parseTime(tomorrow, `{m}-{d}`);
    // 如果当前会议记录的月和日与上一个不同
    if (monthDay !== currentMonthDay) {
      // 如果是今天，添加一个包含今天信息且 isToday 为 true 的对象
      if (monthDay === parseTime(Date.now(), `{m}-{d}`)) {
        addList.push({
          day,
          month,
          isExtra: true,
          isToday: true
        });
      }
      // 如果是明天，添加一个包含明天信息且 isTomorrow 为 true 的对象
      else if (monthDay === tomorrowMonthDay) {
        addList.push({
          day,
          month,
          isExtra: true,
          isTomorrow: true
        });
      } else {
        // 如果既不是今天也不是明天，添加一个只包含月份和日期信息且 isExtra 为 true 的对象
        addList.push({
          day,
          month,
          isExtra: true
        });
      }
      // 更新当前月和日
      currentMonthDay = monthDay;
    }
    // 将当前会议记录对象添加到结果列表中
    addList.push({
      ...item
    });
    // 将整理后的结果赋值给 leftList.value
    leftList.value = addList;
  });
};
const getHistoryList = () => {
  let params = {
    page: 1,
    size: 9999,
    startTime: startHisTime.value,
    endTime: endTime.value
  };
  // 调用 meetingRecordList 函数并传入参数，获取会议记录数据
  meetingRecordList(params).then((res: any) => {
    // 对获取到的会议记录数据进行筛选和处理
    const filteredHistoryList = res.data?.array.filter((item: any) => {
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
.useCarManage {
  width: 100%;
  height: 100%;
  .top-box {
    width: 100%;
    height: 80px;
    background: #fff;
    border-radius: 6px;
    padding: 10px 10px;
    .top-content {
      height: 60px;
      padding: 10px;
      border-radius: 8px;
      background: #fff;
      cursor: pointer;
      .top-img {
        margin-right: 10px;
        width: 40px;
        height: 40px;
      }
      .top-font {
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
      }
    }
    .top-content:hover {
      background: #f2f4f7;
      cursor: pointer;
    }
    .noshow {
      display: none;
    }
  }
  .content-box {
    height: calc(100% - 104px);
    width: 100%;
    .left-box {
      width: 66%;
      border-radius: 6px;
      padding-bottom: 10px;
      background: #fff;
      overflow: hidden;
      ::-webkit-scrollbar {
        // width: 0px;
      }
      ::-webkit-scrollbar-thumb {
        background-color: #eee;
      }
    }
    .right-box {
      padding-bottom: 10px;
      border-radius: 6px;
      background: #fff;
      overflow: hidden;
      ::-webkit-scrollbar {
        // width: 0px;
      }
      ::-webkit-scrollbar-thumb {
        background-color: #eee;
      }
      .more {
        width: 77px;
        height: 24px;
        background: #f9f9f9;
        border-radius: 12px;
        color: var(--el-color-info);
        font-size: 12px;
        cursor: pointer;
      }
      .more:hover {
        background: #f1f1f1;
      }
    }
    .noData {
      width: 100%;
      overflow-y: auto;
    }
    .left-monthday {
      position: relative;
      margin-top: 15px;
      padding: 0 20px;
      padding-bottom: 5px;
      font-size: 16px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      // border-bottom: 1px solid #f0f0f0;
    }
    .left-monthday::after {
      content: "";
      width: calc(100% - 40px);
      height: 1px;
      background: rgba(240, 240, 240, 0.4);
      // border-bottom: 1px solid #f0f0f0;
      position: absolute;
      bottom: 0px;
      left: 50%;
      transform: translateX(-50%);
    }
    .today {
      position: relative;
      margin-top: 15px;
      padding: 0 20px;
      font-size: 16px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
    }
    .today:before {
      content: "";
      position: absolute;
      left: 0;
      top: 2px;
      width: 4px;
      height: 18px;
      background: #2e65df;
      border-radius: 2px;
    }
    .list-con {
      position: relative;
      width: 100%;
      min-height: 90px;
      padding: 16px 20px;
      .list-img {
        width: 40px;
        height: 40px;
        margin-right: 20px;
      }
      .name {
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        font-size: 14px;
        color: #333333;
        line-height: 14px;
        font-style: normal;
      }
      .address {
        font-size: 12px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: $primary-default-color;
        // color: #2e65df;
      }
      .con {
        width: 375px;
        font-size: 12px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #666666;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
      .con-right {
        width: 300px;
        font-size: 12px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #666666;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
      .w115 {
        min-width: 140px;
      }
      .times {
        font-size: 12px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #666666;
      }
      .joinMeeting {
        .add {
          width: 80px;
          height: 30px;
          background: $primary-default-color;
          border-radius: 15px;
          border: none;
          span {
            height: 12px;
            font-family: PingFangSC, PingFang SC;
            font-weight: 400;
            font-size: 12px;
            color: #ffffff;
            line-height: 12px;
            text-align: center;
            font-style: normal;
          }
        }
        .add:hover {
          background: $primary-hover-color;
        }
      }
    }
    .list-con::after {
      content: "";
      width: calc(100% - 40px);
      height: 1px;
      background: rgba(240, 240, 240, 0.4);
      position: absolute;
      bottom: 0px;
      left: 50%;
      transform: translateX(-50%);
    }
    .list-con:hover {
      cursor: pointer;
      background: #f6f7fb;
    }
  }
}
</style>
