<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-16 11:37:27
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-24 10:42:06
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\news\detail.vue
 * 
-->
<template>
  <div class="chairman-detail">
    <div class="con" @touchmove="handleTouch">
      <el-watermark style="flex: 1" :content="config.content" :font="config.font">
        <div class="font32 color-333 font">{{ detailCon?.title }}</div>
        <div class="flex-box flex-ver-v tagsBox">
          <div class="tags">{{ detailCon?.publishOrganizeName }}</div>
          <div class="font14 color-999 publishTime">{{ parseTime(detailCon?.publishTime, "{y}-{m}-{d}") }}</div>
        </div>
        <div v-html="detailCon?.content" class="h5ContentHtml" ref="h5ContentHtml" v-prevent-copy></div>
      </el-watermark>
    </div>
  </div>
</template>

<script setup lang="ts">
import { h5NewsNoticeInfo } from "@/api/H5/news";
import { ref } from "vue";
import { parseTime } from "@/utils";
import { useRoute } from "vue-router";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const route = useRoute();
const newsNoticeId = ref();
newsNoticeId.value = route.query.id;

const detailCon = ref();
const geth5NewsNoticeInfo = () => {
  h5NewsNoticeInfo({ newsNoticeId: newsNoticeId.value }).then((res: any) => {
    detailCon.value = res.data;
    nextTick(() => {
      //table父级有div
      // let table = $(".h5ContentHtml").find("div").find("table");
      // let parentElement = table.parent().addClass("tableScroll");
      let tableList = $(".h5ContentHtml").find("table");
      //判断 父级有div 且不是第一级
      Array.from(new Array(tableList.length), (item: any, index: any) => {
        if (tableList[index].parentNode.classList.contains("h5ContentHtml")) {
          // 上级无div包裹 需手动添加div 并添加class
          let element = tableList[index];
          let newDiv = document.createElement("div");
          newDiv.classList.add("tableScroll");
          element.parentNode.insertBefore(newDiv, element);
          newDiv.appendChild(element);
        } else {
          //table父级有div
          tableList[index].parentNode.classList.add("tableScroll");
        }
      });
    });
  });
};
const handleTouch = (e: any) => {
  e._isScroller = true;
};
const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
geth5NewsNoticeInfo();
</script>

<style scoped lang="scss">
.chairman-detail {
  height: 100vh;
  background: #f2f2f5;

  .con {
    display: flex;
    flex-direction: column;
    flex: 1;
    width: 100%;
    height: 100%;
    background: #fff;
    margin-top: 5px;
    overflow-y: auto;
    padding: 50px 30px 50px 30px;

    .tagsBox {
      margin-top: 15px;
      margin-bottom: 25px;
    }

    .font {
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
    }

    .font32 {
      font-size: 44px;
    }

    .tags {
      line-height: 24px;
      height: 36px;
      font-size: 24px;
      font-family: PingFangSC-Regular, PingFang SC;
      font-weight: 400;
      color: #2e65df;
      background: #dfe9ff;
      padding: 6px 12px;
      border-radius: 8px;
    }
    .publishTime {
      margin-left: 20px;
      height: 28px;
      font-family: PingFangSC, PingFang SC;
      font-weight: 400;
      font-size: 28px;
      color: #999999;
      line-height: 28px;
      text-align: left;
      font-style: normal;
    }
    :deep(p) {
      text-align: justify;
    }
    :deep(.h5ContentHtml) {
      width: 100%;
      overflow-x: hidden;
      img {
        width: 100%;
        max-width: 100%;
        object-fit: scale-down;
      }
      .tableScroll {
        overflow: scroll;
      }
    }
  }
}
</style>
