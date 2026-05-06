<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-08 09:01:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-18 09:13:35
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\commission\components\policy.vue
 * 
-->
<template>
  <div class="policy">
    <homeHeader title="管理制度" :identifying="'trendsLeft'" @even-more="evenMore"></homeHeader>
    <div v-if="list.length > 0">
      <div v-for="(item, index) in list" :key="index">
        <div class="policy-head" v-if="index === 0">
          <div class="important-title">控股集团制度和流程列表</div>
          <div class="important-file mt5 mb10">2021-09-26.pdf</div>
        </div>
        <div v-if="index > 0" class="policy-line flex-box flex-ver-v">
          <img src="@/assets/workbench/commission/pdf.png" class="pdf-img ml10 mr10" />
          <div class="color-333 font14">{{ item.name }}</div>
        </div>
      </div>
    </div>
    <el-empty
      v-else
      class="no-padding"
      image="https://oss.zhihanyun.com/1698975037106_noData.png"
      description="暂无数据"
      :image-size="160"
    />
  </div>
</template>

<script setup lang="ts">
import homeHeader from "@/views/companyPortal/home/components/header.vue";

const list = reactive([
  { name: "控股集团制度和流程列表", a: "中天建设集团有限公司会计业务指导书（2020年版" },
  { name: "控股集团管理制度", a: "2021-09-26.pdf" },
  { name: "控股集团管理流程", a: "中天建设集团有限公司会计业务指导书（2020年版" },
  { name: "其他管理规定", a: "中天建设集团有限公司会计业务指导书（2020年版" }
]);
const evenMore = () => {};
</script>

<style scoped lang="scss">
.policy {
  width: 620px;
  height: 248px;
  background: #fff;
  border-radius: 6px;
  padding: 10px 20px;
  .important-title {
    font-size: 20px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
  }
  .important-file {
    font-size: 14px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
  }
  .policy-line {
    border-radius: 6px;
    width: 100%;
    height: 40px;
    margin-top: 6px;
    background: #f8faff;
    .pdf-img {
      width: 24px;
      height: 24px;
    }
  }
  .policy-line:hover {
    cursor: pointer;
    background: #e8eefd;
  }
  .policy-head:hover {
    cursor: pointer;
    .important-title {
      color: #2e65df;
    }
    .important-file {
      color: #2e65df;
    }
  }
}
</style>
