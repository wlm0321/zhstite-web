<template>
  <div class="h5-mettingRecord">
    <div v-if="rightList.length" class="noData flex-box flex1" @touchmove="handleTouch">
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
              <div class="list-con" v-for="item in rightList" :key="item.meetingRecordId" @click="toDetail(item)">
                <div class="flex-box w100p">
                  <div>
                    <img v-if="item.meetingWayType !== 101" src="@/assets/H5/metting/video.png" class="list-img" />
                    <img v-else src="@/assets/H5/metting/metting.png" class="list-img" />
                  </div>
                  <div class="right-box flex-box flex-direction-c">
                    <div class="flex-box">
                      <div class="name">
                        {{ item.title }}
                      </div>
                      <div v-if="item.createType === 101" class="flex-box flex-ver createType101">
                        <span>自建</span>
                      </div>
                      <div v-if="item.createType === 102" class="flex-box flex-ver createType102">
                        <span>同步</span>
                      </div>
                      <div v-if="item.createType === 103" class="flex-box flex-ver createType103">
                        <span>参会</span>
                      </div>
                    </div>
                    <div class="flex-box flex-between">
                      <div class="times">{{ parseTime(item.startTime, "{h}:{i}") }}-{{ parseTime(item.endTime, "{h}:{i}") }}</div>
                      <div class="statusintro times">{{ item.MeetingStatusIntro }}</div>
                    </div>
                  </div>
                </div>
              </div>
            </van-list></el-watermark
          >
        </mobileSlippableList>
      </div>
    </div>
    <div v-else class="noData flex-box flex1 flex-ver">
      <div class="color-999">暂无数据</div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { meetingh5RecordList } from "@/api/H5/metting";
import { useRouter } from "vue-router";
import mobileSlippableList from "@/components/mobileSlippableList/index.vue";
import { useUserStore } from "@/store/modules/user";
import { parseTime } from "@/utils";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const mobileSlippableListRef: any = ref<InstanceType<typeof mobileSlippableList> | null>(null);

interface rightListType {
  title: string;
  meetingRecordId: number;
  startTime: string;
  endTime: string;
  MeetingStatusIntro: string;
}
const router = useRouter();
const rightList: any = ref<rightListType[]>([]);
// const rightListTotal = ref(0);
const page = ref(1);
const pageSize = ref(10);
const totalSize = ref(1);
const listLoading = ref(false);
const finished = ref(false);
const handleTouch = (e: any) => {
  e._isScroller = true;
};
//水印
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
//分页
const onLoad = (val: number) => {
  console.log("onLoad", val);
  setTimeout(() => {
    if (mobileSlippableListRef.value?.loading) {
      // 下拉刷新触发
      rightList.value = [];
      mobileSlippableListRef.value.loading = false;
      getmeetingRecordList();
      return;
    }
    if (page.value * pageSize.value < totalSize.value && listLoading.value) {
      page.value = val ? val : ++page.value;
      listLoading.value = true;
      getmeetingRecordList();
    } else {
      finished.value = true;
    }
  }, 600);
};
//上来刷新
const onRefresh = async () => {
  page.value = 1;
  await onLoad(page.value);
};
const getmeetingRecordList = () => {
  finished.value = false;
  let params = {
    page: page.value,
    size: 12
  };
  meetingh5RecordList(params).then((res: any) => {
    if (page.value !== 1) {
      rightList.value.push(...res.data.array);
    } else {
      rightList.value = res.data.array;
      if (res.data.totalSize < pageSize.value) {
        finished.value = true;
      }
    }
    listLoading.value = false;
    totalSize.value = res.data.totalSize;
  });
};

const toDetail = (item: any) => {
  router.push(`/h5/metting/mettingRecordInfo?id=${item.meetingRecordId}`);
};
onMounted(() => {
  getmeetingRecordList();
});
</script>

<style scoped lang="scss">
.h5-mettingRecord {
  background: #f2f2f5;
  height: 100vh;
  display: flex;
  overflow: hidden;
  flex-direction: column;
  padding: 20px 30px;
  .scrollBox {
    overflow: scroll;
    display: flex;
    flex: 1;
  }
  ::-webkit-scrollbar {
    display: none;
  }
  .w100p {
    width: 100%;
  }
  .createType101 {
    font-size: 20px;
    margin-left: 15px;
    min-width: 50px;
    height: 30px;
    background: #ebf4ff;
    border-radius: 4px;
    color: #4c9dff;
  }
  .createType102 {
    font-size: 20px;
    margin-left: 15px;
    min-width: 50px;
    height: 30px;
    background: #e5faf0;
    border-radius: 4px;
    color: #56b889;
  }
  .createType103 {
    font-size: 20px;
    margin-left: 15px;
    min-width: 50px;
    height: 30px;
    background: #ffeded;
    border-radius: 4px;
    color: #ff4c4c;
  }
  .right-box {
    width: calc(100% - 116px);
  }
  .noData {
    flex-direction: column;
    overflow: auto;
    width: 100%;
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
        max-width: calc(100% - 70px);
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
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
</style>
