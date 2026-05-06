<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-16 11:37:27
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-24 09:46:01
 * @Description: 
 * @FilePath: \ztportal-web\src\views\h5\chairman\detail.vue
 * 
-->
<template>
  <div class="chairman-detail">
    <div class="con" @touchmove="handleTouch">
      <el-watermark style="flex: 1" :content="config.content" :font="config.font">
        <div class="mfont42 color-333 font">{{ detailCon.title }}</div>
        <div class="mfont38 color-999 font">{{ parseTime(detailCon.publishTime, "{y}-{m}-{d}") }}</div>
        <div v-html="detailCon.content" class="h5ContentHtml" ref="h5ContentHtml" v-prevent-copy></div>
      </el-watermark>
    </div>
  </div>
</template>

<script setup lang="ts">
import { h5TrendsOfChairmanInfo } from "@/api/H5/chairman";
import { ref } from "vue";
import { parseTime } from "@/utils";
import { useRoute } from "vue-router";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const route = useRoute();
const trendsOfChairmanId = ref();
trendsOfChairmanId.value = route.query.id;
const h5ContentHtml: any = ref();
const detailCon = ref({
  title: "",
  publishTime: "",
  content: ""
});
const geth5TrendsOfChairmanInfo = () => {
  h5TrendsOfChairmanInfo({ trendsOfChairmanId: trendsOfChairmanId.value }).then((res: any) => {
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
onMounted(() => {
  geth5TrendsOfChairmanInfo();
});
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
    .font {
      font-family: PingFangSC-Medium, PingFang SC;
      font-weight: 500;
    }
    .mfont42 {
      font-size: 42px;
    }
    .mfont38 {
      margin-top: 10px;
      font-size: 38px;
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
