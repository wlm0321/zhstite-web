<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-28 15:22:06
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-08-28 15:47:43
 * @Description: 
 * @FilePath: \ztportal-web\src\views\home\components\IntroRight.vue
 * 
-->
<template>
  <div class="introRight">
    <!-- header -->
    <homeHeader title="党群" :identifying="'IntroRight'" @even-more="evenMore"></homeHeader>
    <!-- Main -->
    <div class="Intro_main mt16">
      <div class="headLine">{{ headLine }}</div>
      <div class="content_data mt30">
        <div
          class="data flex-box flex-between flex-ver-v mb21"
          v-for="(morI, morJ) in IntroData.moreData"
          :key="morJ + 'IntroData'"
        >
          <div class="more_flex flex-box flex-ver-v">
            <div class="more_sign mr10 more_graySign"></div>
            <div class="more_message over-nowrap">{{ morI.message }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import homeHeader from "./header.vue";
const headLine = ref("关于表彰2022年度先进党组织和优秀共产党员的决定");
let IntroData = reactive({
  moreData: [
    {
      idNew: 1,
      message: "关于表彰2022年度先进党组织和优秀共产党员的决定"
    },
    {
      idNew: 2,
      message: "关于开展2022年度党建评先评优工作的通知"
    },
    {
      idNew: 3,
      message: "关于同意成立中共中天控股集团有限公司美好生活服务集团支部委员会的批复"
    },
    {
      idNew: 4,
      message: "关于发布2023年度党建工作计划的通知"
    },
    {
      idNew: 5,
      message: "关于召开集团2023年度党建工作会议的通知"
    }
  ]
});
const evenMore = () => {
  console.log();
};
</script>

<style scoped lang="scss">
.introRight {
  width: 100%;
  padding: 22px 20px;

  .Intro_main {
    .headLine {
      font-weight: 900;
      width: 340px;
      height: 60px;
      font-size: 20px;
      line-height: 30px;
      // color: var(--el-menu-text-color);
      color: #333;
    }
    .headLine:hover {
      color: #2e65df;
      cursor: pointer;
    }
    .content_data {
      width: 100%;
      height: 146px;
      flex-wrap: wrap;
      .data {
        line-height: 14px;
        height: 14px;
        font-size: 14px;
        .more_sign {
          width: 6px;
          height: 6px;
          border-radius: 50%;
        }
        .more_graySign {
          background: $color-light-grey;
        }
        .more_message {
          width: 300px;
          color: $color-mediuum-grey;
        }
        .more_message:hover {
          color: #2e65df;
          cursor: pointer;
        }
      }
    }
  }
}
</style>
