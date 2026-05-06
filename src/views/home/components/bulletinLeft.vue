<template>
  <div class="bulletinMain">
    <!-- header -->
    <homeHeader title="新闻公告" :identifying="'newBulletin'" @even-more="evenMore"></homeHeader>
    <!-- content -->
    <div class="bulletin_content flex-box flex-between mt23">
      <!-- content Message -->
      <div class="content_message">
        <div class="message_time flex-box flex-ver">{{ time }}</div>
        <div class="message_headline mt27">{{ headerLine }}</div>
        <div class="messaga_detail mt20 mle">{{ detail }}</div>
        <div class="message_icon">
          <el-icon>
            <Right></Right>
          </el-icon>
        </div>
      </div>
      <!-- content More-->
      <div class="content_more">
        <div
          class="more_data flex-box flex-between flex-ver-v mb16"
          v-for="(morI, morJ) in moreData.moreData"
          :key="morJ + 'data'"
        >
          <div class="more_flex flex-box flex-ver-v">
            <div class="more_sign mr11" :class="morI.idNew === 1 ? 'more_ligngSign' : 'more_graySign'"></div>
            <div class="more_message over-nowrap flex-box" :class="morI.idNew === 1 ? 'more_newMessage' : ''">
              <span>{{ morI.message }}</span>
              <div v-if="morI.idNew === 1" class="icon-new mt3 ml5 flex-box flex-ver"><span>NEW</span></div>
            </div>
          </div>
          <div class="more_date">{{ parseTime(morI.date, "{y}.{m}.{d}") }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts" name="bulletinLeft">
import homeHeader from "./header.vue";
import { ref, reactive } from "vue";
import { parseTime } from "@/utils";

let time: string | object = ref(parseTime(new Date().getTime(), "{y}-{m}-{d}"));
let headerLine = ref("控股集团召开四届五次董事会") || null;
let detail =
  ref(
    "9月18日，中天控股集团有限公司四届五次董事会在集团总部召开。全体董事会成员、特邀专家出席本次会议，监事会主席、建设集团董事长、董党办副主任列席会议。会议由楼永良董事长主持。"
  ) || null;
let moreData = reactive({
  moreData: [
    {
      idNew: 1,
      message: "控股集团召开双主体本地化发展研讨会",
      date: 1694966400000
    },
    {
      idNew: 2,
      message: "楼永良董事长到中天九建了解风险资产处置情况",
      date: 1694707200000
    },
    {
      idNew: 3,
      message: "楼永良董事长到东方氟硅了解情况",
      date: 1694448000000
    },
    {
      idNew: 4,
      message: "集团总部召开2023年9月工作推进会",
      date: 1693497600000
    },
    {
      idNew: 5,
      message: "中天二建宁波新一中心裙楼顺利封顶",
      date: 1695052800000
    },
    {
      idNew: 6,
      message: "中天海外总经理朱志锋一行到贝宁开展高温慰问检查",
      date: 1694966400000
    }
  ]
});
const evenMore = () => {
  console.log();
};
</script>

<style scoped lang="scss">
.bulletinMain {
  padding: 20px 20px 30px 20px;

  .bulletin_content {
    width: 100%;
    .content_message {
      width: 323px;
      height: 242px;
      background: linear-gradient(180deg, #e4efff 0%, #ffffff 100%);
      box-shadow: 0px 22px 24px 0px rgba(0, 0, 0, 0.12);
      border-radius: 6px;
      margin-right: 10px;
      padding: 15px 17px;
      position: relative;
      transition: all 0.5s;
      .message_time {
        width: 102px;
        height: 27px;
        background: #dce6fb;
        border-radius: 14px;
        color: $primary-color;
        font-size: 14px;
        font-weight: 700;
      }

      .message_headline {
        font-weight: 900;
        overflow: hidden;
        text-overflow: ellipsis;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
        display: -webkit-box;
        width: 287px;
        height: 48px;
        font-size: 18px;
        line-height: 24px;
        color: var(--el-color-black);
      }

      .messaga_detail {
        color: #666666;
        font-size: 13px;
        line-height: 20px;
      }

      .message_icon {
        position: absolute;
        left: 19px;
        bottom: 20px;
        font-size: 14px;
        cursor: pointer;
      }
    }
    .content_message:hover {
      cursor: pointer;
      transform: translateY(-10px);
    }
    .content_more {
      width: 624px;
      height: 242px;
      background: #f9f9f9;
      border-radius: 6px;
      padding: 20px;
      flex-wrap: wrap;
      .more_data {
        line-height: 22px;
        height: 22px;
        font-size: 14px;
        .more_sign {
          width: 6px;
          height: 6px;
          border-radius: 50%;
        }
        .more_ligngSign {
          background: #faa100;
        }
        .more_graySign {
          background: $color-light-grey;
        }
        .more_message {
          width: 385px;
          // color: $color-mediuum-grey;
          cursor: pointer;
        }
        .more_newMessage {
          font-weight: 700;
        }
        .more_message:hover {
          color: #2e65df;
        }
        .more_date {
          font-size: 12px;
          color: $color-high-grey;
        }
        .icon-new {
          width: 32px;
          height: 16px;
          background: #ff5851;
          border-radius: 3px;
          span {
            font-size: 9px;
            font-family: PingFangSC-Regular, PingFang SC;
            font-weight: 400;
            color: #ffffff;
            line-height: 13px;
          }
        }
      }
    }
  }
}
</style>
