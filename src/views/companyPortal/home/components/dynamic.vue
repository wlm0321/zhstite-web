<template>
  <div class="dynamic">
    <!-- header -->
    <homeHeader title="董事长动态" :identifying="'trendsLeft'" @even-more="evenMore"></homeHeader>
    <!-- Main -->
    <div class="trends_main mt26">
      <!-- data -->
      <div class="trends_data">
        <div v-for="(morI, morJ) in list" :key="morJ + 'trendsData'">
          <div v-if="morJ === 0" @click="toDetail(morI)" class="journey flx-just-start">
            <div class="journey_text flex-box flex-direction-c">
              <div class="time over-nowrap">{{ morI.title }}</div>
              <div class="text mt5 over-nowrap">{{ morI.introduction }}</div>
            </div>
          </div>
          <div v-if="morJ > 0" @click="toDetail(morI)" class="data flex-box flex-between flex-ver-v mb12">
            <div class="more_flex flex-box flex-ver-v">
              <div class="more_sign mr11 more_graySign"></div>
              <div class="more_message over-nowrap">{{ morI.title }}</div>
            </div>
            <div class="more_date">{{ parseTime(morI.publishTime, "{y}.{m}.{d}") }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts" class="trendsLeft">
import homeHeader from "./header.vue";
import { parseTime } from "@/utils";
import { chairmanList } from "@/api/chairman";
import { useRouter } from "vue-router";
const router = useRouter();
export interface shows {
  title: string;
  publishTime: string;
  introduction: string;
}
const list = ref<shows[]>([]);
const getChairmanList = () => {
  chairmanList({ page: 1, size: 4 }).then((res: any) => {
    list.value = res.data.array;
  });
};
getChairmanList();
const toDetail = (item: any) => {
  router.push({
    path: "/companyPortal/chairmanDynamic/dynamicInfo",
    query: { trendsOfChairmanId: item.trendsOfChairmanId, homeIndex: 1 }
  });
};
const evenMore = () => {
  router.push({
    path: "/companyPortal/chairmanDynamic"
  });
};
</script>

<style scoped lang="scss">
.dynamic {
  width: 620px;
  height: 248px;
  border-radius: 6px;
  padding: 10px 20px;
  background: var(--el-color-white);
  .trends_main {
    background: var(--el-color-white);
    .journey {
      margin-bottom: 26px;
    }
    .journey_text {
      width: 100%;
      .time {
        // color: var(--el-color-primary);
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: #333;
        font-size: 20px;
      }
      .text {
        font-size: 14px;
        font-family: PingFangSC-Medium, PingFang SC;
        font-weight: 500;
        color: #333333;
      }
    }
    .trends_data {
      width: 100%;
      border-radius: 6px;
      flex-wrap: wrap;
      .data {
        line-height: 22px;
        height: 22px;
        font-size: 13px;
        .more_sign {
          width: 6px;
          height: 6px;
          border-radius: 50%;
        }
        .more_graySign {
          background: $color-light-grey;
        }
        .more_message {
          width: 480px;
          color: $color-mediuum-grey;
        }
        .more_date {
          font-size: 12px;
          color: $color-high-grey;
        }
      }
      .data:hover {
        cursor: pointer;
        .more_message {
          color: #2e65df;
        }
      }
    }
  }
}
</style>
