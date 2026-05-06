<template>
  <div class="news-detail flex-box">
    <div id="left" class="flex-box flex-direction-c" ref="left">
      <el-watermark style="flex: 1" :content="config.content" :font="config.font">
        <div class="new-title text-c mb10">{{ info.title }}</div>
        <div class="mb10 flex-ver flex-box">
          <span class="tags">{{ info.type }}</span>
        </div>
        <div style="word-break: break-all; padding: 0 20px; text-align: justify" v-html="info.content"></div>
        <div class="text-right new-intro">
          <div>{{ info.organizeName }}</div>
          <div>{{ parseTime(info.createTime, "{y}-{m}-{d}") }}</div>
        </div>
      </el-watermark>
    </div>
    <!-- 右侧列表 -->
    <div class="right flex-box flex-direction-c">
      <div class="title ml16 mt15 mb12">{{ info.organizeName }}</div>
      <div class="content" v-if="rightList.length > 0">
        <div class="right-list" v-for="(item, index) in rightList" :key="index" @click="toDetail(item.groupInformationId)">
          <div class="flex-box flex-ver-v">
            <div class="title mle">{{ item.title }}</div>
          </div>
          <div v-html="item.content" class="font12 color-666 mle"></div>
          <div class="flex-box flex-ver-v mb10 mt10">
            <div v-if="item.type" class="tags">{{ item.type }}</div>
            <div class="color-999 font12 ml10">{{ parseTime(item.createTime, "{y}-{m}-{d}") }}</div>
          </div>
        </div>
      </div>
      <div v-else class="ml20 font8 color-999">近一个月暂无信息</div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRoute } from "vue-router";
// const router = useRouter();
const route = useRoute();

import { parseTime } from "@/utils";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);

const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});

const groupInformationId = ref();
const organizeId = ref();
groupInformationId.value = route.query.groupInformationId;
organizeId.value = route.query.organizeId;
import { infoGroupInformation } from "@/api/workbench/groupInformation";
import { groupInformation } from "@/api/workbench/groupInformation";
let info = ref({
  title: "",
  type: "",
  content: "",
  organizeName: "",
  createTime: ""
});
const getInfo = () => {
  infoGroupInformation({ groupInformationId: groupInformationId.value }).then((res: any) => {
    organizeId.value = res.data.organizeId;
    info.value = res.data;
  });
};
getInfo();
// 右侧
interface list {
  groupInformationId: Number;
  title: string;
  content: any;
  createTime: string;
  type: string;
}
const rightList = ref<list[]>([]);
// const rightList = ref();
const getNewsList = () => {
  groupInformation({ organizeId: organizeId.value }).then((res: any) => {
    const currentDate = new Date();
    const currentYear = currentDate.getFullYear();
    const currentMonth = currentDate.getMonth() + 1;
    const currentMonthContent = res.data.array.filter((item: any) => {
      const itemDate = new Date(item.createTime);
      const itemYear = itemDate.getFullYear();
      const itemMonth = itemDate.getMonth() + 1;
      return itemYear === currentYear && itemMonth === currentMonth;
    });
    rightList.value = currentMonthContent;
  });
};

// 点击进入详情
const toDetail = (item: any) => {
  groupInformationId.value = item;
  // router.replace({ path: "/newsBulletin/newsNoticeDetail", query: { groupInformationId: item } });
  getInfo();
};
onMounted(() => {
  getNewsList();
});
</script>

<style scoped lang="scss">
* {
  user-select: none;
}
.news-detail {
  width: 100%;
  height: 100%;
  .icon-back {
    width: 26px;
    height: 26px;
    background: #ffffff;
    border-radius: 4px;
    border: 1px solid #e9e9e9;
    cursor: pointer;
  }
  #left {
    width: 80%;
    height: 100%;
    background: #fff;
    border-radius: 6px;
    padding: 20px;
    overflow-y: auto;
    overflow-x: hidden;
    .back {
      width: 18px;
      height: 18px;
      margin-right: 5px;
    }
    .new-title {
      font-size: 24px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      line-height: 34px;
      text-align: center;
      margin-top: 6px;
    }
    .tags {
      text-align: center;
      background: #edf3f9;
      color: #004a9a;
      padding: 3px;
      font-size: 12px;
      border-radius: 4px;
    }
    .new-intro {
      font-size: 14px;
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
      color: #333333;
      margin-top: 25px;
      margin-right: 20px;
    }
  }
  .right {
    width: 20%;
    height: 100%;
    background: #fff;
    border-radius: 6px;
    margin-left: 10px;
    ::-webkit-scrollbar {
      width: 0;
    }
    .title {
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
    }
    .content {
      overflow-y: auto;
      height: 100%;
      .right-list {
        width: 300px;
        // height: 118px;
        border-bottom: 1px solid #f0f0f0;
        padding-top: 12px;
        padding-left: 16px;
        &:hover {
          background: #f6f7fb;
        }
        .title {
          font-size: 14px;
          font-family: PingFangSC-Medium, PingFang SC;
          font-weight: 500;
        }
        .w260 {
          width: 260px;
        }
        .tags {
          background: #edf3f9;
          color: #004a9a;
          padding: 3px;
          font-size: 12px;
          border-radius: 4px;
        }
      }
    }
  }
}
</style>
