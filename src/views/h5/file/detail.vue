<!--
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-11-13 16:42:35
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-24 10:39:15
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\file\detail.vue
 * 
-->
<template>
  <div class="detail">
    <div class="con" @touchmove="handleTouch">
      <el-watermark style="flex: 1" :content="config.content" :font="config.font">
        <!-- 0819 详情内，文件标题、单位、时间直接隐藏掉，不要多个标题 -->
        <!-- <div class="font32 color-333 font">{{ detailCon?.title }}</div>
        <div class="flex-box flex-ver-v mt15 mb25">
          <div class="tags mr10">{{ detailCon?.publishOrganizeName }}</div>
          <div class="font14 color-999 font">{{ parseTime(detailCon?.publishTime, "{y}-{m}-{d}") }}</div>
        </div> -->
        <div v-html="detailCon?.content" v-prevent-copy class="h5ContentHtml"></div>
      </el-watermark>
      <div v-if="detailCon?.file?.length" class="toAnnex flex-box flex-ver" @click="toAnnex">
        <img src="@/assets/H5/institutional/annex.png" alt="" />
        <span>附件</span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { h5FileNoticeInfo } from "@/api/H5/file";
import { ref } from "vue";
// import { parseTime } from "@/utils";
import { useRoute, useRouter } from "vue-router";
import { useUserStore } from "@/store/modules/user";

const handleTouch = (e: any) => {
  e._isScroller = true;
};

const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const route = useRoute();
const router = useRouter();
const fileNoticeId = ref();
fileNoticeId.value = route.query.fileNoticeId;

const toAnnex = async () => {
  router.push({ path: "/h5/fileMessage/annexList", query: { fileNoticeId: route.query.fileNoticeId } });
};

const detailCon = ref();
const geth5FileNoticeInfo = () => {
  h5FileNoticeInfo({ fileNoticeId: fileNoticeId.value }).then((res: any) => {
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

const config = reactive({
  content: `${userInfo.value.name} 中天控股`,
  font: {
    fontSize: 16,
    color: "rgba(51, 51, 51, 0.08)",
    fontFamily: "Vedana"
  }
});
onMounted(() => {
  geth5FileNoticeInfo();
});
</script>

<style scoped lang="scss">
.detail {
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
    padding: 50px 36px 50px 36px;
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
  .toAnnex {
    z-index: 999;
    position: fixed;
    bottom: 10%;
    right: 0%;
    width: 152px;
    height: 60px;
    background: #ffffff;
    box-shadow: 0px 2px 8px 0px rgba(0, 0, 0, 0.13);
    border-radius: 100px 0px 0px 100px;
    border: 1px solid $primary-default-color;
    img {
      margin-left: 34px;
      margin-right: 14px;
      height: 28px;
      width: 28px;
    }
    span {
      height: 28px;
      font-size: 28px;
      font-weight: 400;
      color: $primary-default-color;
      line-height: 28px;
    }
  }
}
</style>
