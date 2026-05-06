<template>
  <div class="trendsLeft">
    <!-- header -->
    <homeHeader title="董事长动态" :identifying="'trendsLeft'" @even-more="evenMore"></homeHeader>
    <!-- Main -->
    <div class="trends_main mt20">
      <!-- 行程 -->
      <div class="journey flx-just-start">
        <div class="journey_text flex-box flex-direction-c">
          <!-- <div class="time">{{ parseTime(new Date().getTime(), "{y}-{m}-{d}") }}</div> -->
          <div class="time">9月14日-16日行程</div>
          <div class="text mt15 over-nowrap">{{ journeyText }}</div>
        </div>
      </div>
      <!-- data -->
      <div class="trends_data">
        <div
          class="data flex-box flex-between flex-ver-v mb16"
          v-for="(morI, morJ) in trendsData.moreData"
          :key="morJ + 'trendsData'"
        >
          <div class="more_flex flex-box flex-ver-v">
            <div class="more_sign mr11 more_graySign"></div>
            <div class="more_message over-nowrap">{{ morI.message }}</div>
          </div>
          <div class="more_date">{{ parseTime(morI.date, "{y}.{m}.{d}") }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts" class="trendsLeft">
import homeHeader from "./header.vue";
import { parseTime } from "@/utils";
const journeyText = ref("坚定技术强企，练就过冬本领 ——楼永良董事长在2023年下半年项目管理现场会（技术专题）上的讲话");
let trendsData = reactive({
  moreData: [
    {
      idNew: 1,
      message: "坚定技术强企，练就过冬本领 ——楼永良董事长在2023年下半年项目管理现场会（技术专题）上的讲话（2023.09.04）",
      date: 1693843200000
    },
    {
      idNew: 2,
      message: "要活下去，更要有新活法（2023.07.31）",
      date: 1690732800000
    },
    {
      idNew: 3,
      message: "企业经营30年感怀(2023.06.30)",
      date: 1688054400000
    },
    {
      idNew: 4,
      message: "科技进步、精益管理、机制优化——楼永良董事长在新材料新能源板块2023年年中经营分析推进会上的讲话(2023.06.20)",
      date: 1687276800000
    }
  ]
});
const evenMore = () => {
  console.log();
};
</script>

<style scoped lang="scss">
.trendsLeft {
  padding: 18px 20px;

  .trends_main {
    background: var(--el-color-white);
    .journey {
      border-radius: 6px;
      background: #f9f9f9;
      padding: 10px;
      height: 90px;
    }
    .journey:hover {
      background: #e8eefd;
      cursor: pointer;
      .text {
        color: #2e65df;
      }
    }
    // .journey_img {
    //   width: 138px;
    //   height: 70px;
    //   border-radius: 6px;

    //   .img {
    //     width: 100%;
    //     height: 100%;
    //   }
    // }
    .journey_text {
      .time {
        font-weight: 500;
        color: var(--el-color-primary);
        line-height: 14px;
        font-size: 14px;
        font-weight: 700;
      }
      .text {
        font-weight: 900;
        width: 600px;
        height: 18px;
        font-size: 18px;
        line-height: 18px;
        color: var(--el-text-color-primary);
      }
    }
    .trends_data {
      width: 100%;
      height: 122px;
      border-radius: 6px;
      padding: 20px 0;
      flex-wrap: wrap;
      .data {
        line-height: 22px;
        height: 22px;
        font-size: 14px;
        .more_sign {
          width: 6px;
          height: 6px;
          border-radius: 50%;
        }
        // .more_ligngSign {
        //   background: #faa100;
        // }
        .more_graySign {
          background: $color-light-grey;
        }
        .more_message {
          width: 500px;
          color: $color-mediuum-grey;
        }
        .more_message:hover {
          color: #2e65df;
          cursor: pointer;
        }
        .more_date {
          font-size: 12px;
          color: $color-high-grey;
        }
      }
    }
  }
}
</style>
