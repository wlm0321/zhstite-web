<template>
  <div class="introLeft">
    <!-- header -->
    <homeHeader title="集团简介" :identifying="'introLeft'" slotName="btnDefault">
      <template #btnDefault>
        <el-button class="btnDefault">发展历程</el-button>
      </template>
    </homeHeader>
    <!-- Main -->
    <div class="intro_main mt17 flex-box flex-between">
      <div class="example_img">
        <img :src="introImg" alt="" class="img" />
      </div>
      <div class="detail">
        <div class="headLine">真心缔造美好家园</div>
        <div class="message mt21 mb21">
          中天控股集团有限公司（简称“中天控股”）是一家以工程服务、地产置业与社区服务、新材料新能源为三大主营业务的大型企业集团，总部位于中国浙江省杭州市钱江新城。为全国质量奖单位、全国文明单位、全国守合同重信用单位、中国优秀企业公民、中华慈善奖企业，中天控股LOGO被国家工商总局认定为“中国驰名商标”。
        </div>
        <div class="btn_more">
          <el-button class="btn_more" round
            >查看全部介绍 <el-icon class="el-icon--ArrowDown"><ArrowDown /></el-icon
          ></el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts" name="introLeft">
import homeHeader from "./header.vue";
// import { defineComponent, reactive, ref } from "vue";
const introImg = ref("https://test-bucket.zhihanyun.com/portal/1701223957377_home_intro_img.png");
</script>

<style scoped lang="scss">
.introLeft {
  width: 100%;
  padding: 20px;
  .btnDefault {
    width: 80px;
    height: 26px;
    border-radius: 15px;
    border: 1px solid #e9e9e9;
    font-size: 12px;
    color: #333333;
  }
  .intro_main {
    .example_img {
      overflow: hidden;
      position: relative;
      border-radius: 6px;
      width: 219px;
      height: 249px;
      .img {
        width: 100%;
        height: 100%;
        transition: all 0.5s;
      }
      .img:hover {
        transform: scale(1.2);
      }
    }
    .detail {
      width: 718px;
      padding: 28px 23px;
      height: 249px;
      background: linear-gradient(164deg, #fcfdff 0%, #ecf2ff 100%);
      border-radius: 7px;
      .headLine {
        font-size: 20px;
        color: #c5d3f6;
        line-height: 20px;
        letter-spacing: 10px;
        font-weight: 600;
      }
      .message {
        line-height: 26px;
        width: 650px;
        height: 104px;
        font-size: 14px;
        font-weight: 400;
        color: val(--el-menu-text-color);
      }
      .btn_more {
        width: 113px;
        height: 26px;
        border-radius: 13px;
        border-color: var(--el-color-primary);
        color: var(--el-color-primary);
        font-size: 12px;
      }
    }
  }
}
</style>
