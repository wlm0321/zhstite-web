<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-09 14:42:37
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-10 11:22:46
 * @Description: 
 * @FilePath: \ztportal-web\src\views\companyPortal\home\components\news.vue
 * 
-->
<template>
  <div class="chairman">
    <!-- header -->
    <homeHeader title="新闻公告" :identifying="'trendsLeft'" @even-more="evenMore"></homeHeader>
    <div class="head" v-for="(item, index) in list" :key="index" @click="toDetail(item)">
      <div v-if="index === 0">
        <div class="important-title sle">{{ item.title }}</div>
      </div>
      <div v-if="index > 0" class="chairman-line flex-box flex-ver-v">
        <div class="points"></div>
        <div class="w480 color-333 font14 sle">{{ item.title }}</div>
        <div class="color-999 font12 ml10">{{ parseTime(item.publishTime, "{y}-{m}-{d}") }}</div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import homeHeader from "./header.vue";
import { homePageNewsList } from "@/api/workbench/news";
import { parseTime } from "@/utils";
import { useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { newsBulletinType } = storeToRefs(userStore);
const router = useRouter();
export interface shows {
  title: string;
  publishTime: string;
}
const list = ref<shows[]>([]);
homePageNewsList({ page: 1, size: 5 }).then((res: any) => {
  list.value = res.data.array;
});

const toDetail = (item: any) => {
  router.push({
    path: "/companyPortal/newsBulletin/newsNoticeDetail",
    query: { newsNoticeId: item.newsNoticeId, homeIndex: 1, newsBulletinType: newsBulletinType.value }
  });
};
const evenMore = () => {
  router.push({
    path: "/companyPortal/newsBulletin"
  });
};
</script>

<style scoped lang="scss">
.chairman {
  width: 100%;
  height: 248px;
  background: #fff;
  border-radius: 6px;
  padding: 10px 20px;
  .head:hover {
    cursor: pointer;
  }
  .important-title {
    font-size: 20px;
    font-family: PingFangSC-Medium, PingFang SC;
    font-weight: 500;
    color: #333333;
    margin-top: 24px;
    margin-bottom: 16px;
  }
  .chairman-line {
    width: 100%;
    height: 30px;
    margin-bottom: 5px;
    padding-left: 14px;
    position: relative;
    .points {
      width: 6px;
      height: 6px;
      background: #dcdcdc;
      border-radius: 50%;
      position: absolute;
      left: 0;
    }
  }
}
.chairman-line:hover {
  .w480 {
    cursor: pointer;
    color: #2e65df;
  }
}
.w480 {
  width: 480px;
}
</style>
