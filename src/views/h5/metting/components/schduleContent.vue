<template>
  <div class="schduleContent flex-box" @touchmove="handleTouch">
    <div class="scrollBox">
      <mobileSlippableList
        ref="mobileSlippableListRef"
        :backTopType="{ backTop: true, customBack: true }"
        @on-refresh="onRefresh"
        id="scrollBoxRef"
      >
        <van-list
          :offset="50"
          :immediate-check="false"
          v-model:loading="listLoading"
          :finished="finished"
          finished-text="没有更多了"
          @load="onLoad"
        >
          <div class="list" v-for="(item, index) in list.data" :key="item?.id + index">
            <div class="schduleBox flex-box" v-if="!!item.meetingScheduleDateList.length">
              <!-- 展示选中天的数据 meetingScheduleDateList对应周一到周日 [index] 指定索引-->
              <div
                v-for="(meetI, meetJ) in item.meetingScheduleDateList"
                :key="meetJ + 'meetingScheduleDateList'"
                class="meetingScheduleDateList"
                v-show="equalityDate(meetI)"
              >
                <!-- 名称只展示一条 -->
                <div class="schduleRoom" v-if="meetI.meetingRecordList.length > 0">{{ item.floor }}-{{ item.name }}</div>
                <div
                  v-for="(metRI, metRJ) in meetI.meetingRecordList"
                  :key="metRJ + 'meetingRecordList'"
                  class="meetingRecordList"
                  @click="toDetail(metRI)"
                >
                  <div class="room">{{ metRI.title }}</div>
                  <div class="flex-box detail">
                    <div class="time">{{ parseTime(metRI.startTime, " {h}:{i}") }} 开始</div>
                    <div class="MeetingStatusIntro" :class="STSTEMENTTIME_TYPE[metRI.status]">{{ metRI.MeetingStatusIntro }}</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </van-list>
      </mobileSlippableList>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import moment from "moment";
import { meetingRecordh5Schedule } from "@/api/H5/metting";
import { parseTime } from "@/utils";
import { STSTEMENTTIME_TYPE } from "@/utils/enums";
import { useRouter } from "vue-router";
const router = useRouter();
const emits = defineEmits<{
  (e: "onChangeCalendarDot", calendarDot: number[]): void;
}>();
const props = defineProps<{ form: any; selectDay: string }>();
const listLoading = ref(false);
const finished = ref(false);
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);
const list: any = reactive({
  total: 0,
  page: 1,
  size: 20,
  data: [],
  columns: []
});
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const onRefresh = async () => {
  list.page = 1;
  await onLoad(list.page);
};
const onLoad = (val: number) => {
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      list.data = [];
      mobileSlippableListRef.value.loading = false;
      getMeetingRecordSchedule();
      return;
    }
    if (list.page * list.size < list.totalSize && listLoading.value) {
      list.page = val ? val : ++list.page;
      listLoading.value = true;
      getMeetingRecordSchedule();
    } else {
      finished.value = true;
    }
  }, 600);
};
const getMeetingRecordSchedule = async () => {
  finished.value = false;
  if (list.page === 1) {
    list.data = [];
  }
  let postData = {
    ...props.form,
    page: list.page,
    size: list.size
  };
  let res = await meetingRecordh5Schedule(postData);
  if (res.code === 20000) {
    if (list.page !== 1) {
      list.data.push(...res.data.array);
    } else {
      list.data = res.data.array;
      if (res.data.totalSize < list.size * list.page) {
        finished.value = true;
      }
    }
    // 回显周的点   meetingScheduleDateList 一周日期
    let calendarDot: number[] = []; //  有会议的 索引
    res.data.array.map((item: any) => {
      item.meetingScheduleDateList.map((metI: any, metJ: number) => {
        if (metI.meetingRecordList.length > 0) {
          // 1101 过滤已撤销的数据
          metI.meetingRecordList = metI.meetingRecordList.filter((item: any) => {
            return item.MeetingStatusIntro !== "已撤销";
          });
          !calendarDot.includes(metJ) ? calendarDot.push(metJ) : "";
        }
      });
    });
    // res.data.array.map((item: any) => {
    //   item.meetingScheduleDateList.map((metI: any, metJ: number) => {
    //     if (metI.meetingRecordList.length > 0) {
    //       !calendarDot.includes(metJ) ? calendarDot.push(metJ) : "";
    //     }
    //   });
    // });
    emits("onChangeCalendarDot", calendarDot);
    listLoading.value = false;
    list.total = res.data.totalSize;
  }
};
/**
 *
 * @param date 后端 数据 props.selectDay 当前选中的日期 相同 展示
 */
const equalityDate = (date: any) => {
  let dataDate = moment(date.date).format("YYYY-MM-DD");
  return dataDate === props.selectDay && date.meetingRecordList.length > 0;
};
const toDetail = (item: any) => {
  router.push({
    path: "/h5/metting/mettingRecordInfo",
    query: {
      id: item.meetingRecordId
    }
  });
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
    getMeetingRecordSchedule();
  }, 500);
};
onMounted(() => {});
defineExpose({ getMeetingRecordSchedule, list, handleScroll });
</script>

<style scoped lang="scss">
.schduleContent {
  background: #f2f2f5;
  flex-direction: column;
  flex: 1;
  overflow: hidden;
  .scrollBox {
    overflow: hidden;
    display: flex;
    flex: 1;
  }
  .list {
    // margin: 0 20px 20px 20px;
    // background: #fff;
    // border-radius: 14px;
    .schduleBox {
      flex-direction: column;
      .schduleRoom {
        font-size: 32px;
        color: #333333;
        line-height: 32px;
        height: 32px;
      }
      .meetingScheduleDateList {
        margin: 0 20px 20px 20px;
        background: #fff;
        border-radius: 14px;
        padding: 30px 30px 37px 30px;
        .meetingRecordList {
          margin-top: 40px;
          border-bottom: 1px solid #e5e5e5;
          font-size: 28px;
          padding-bottom: 30px;
          .room {
            color: #333333;
            // height: 28px;
            height: auto;
            line-height: 32px;
          }
          .detail {
            height: 28px;
            line-height: 28px;
            justify-content: space-between;
            margin-top: 20px;
          }
          .time {
            color: #666666;
          }
          .MeetingStatusIntro {
            font-weight: 400;
          }
          .started {
            color: #fda914;
          }
          .begin {
            color: #2e65df;
          }
          .underway {
            color: #4cab57;
          }
          .finished {
            color: #868080;
          }
          .revocation {
            color: #f06c6c;
          }
        }
        .meetingRecordList:last-child {
          border-bottom: 0;
          padding-bottom: 0;
        }
      }
    }
  }
}
</style>
