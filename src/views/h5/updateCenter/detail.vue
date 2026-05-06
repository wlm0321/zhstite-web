<template>
  <div class="updateDetail">
    <div class="con" @touchmove="handleTouch">
      <div class="mfont42 color-333 font">{{ detailCon.title }}</div>
      <div class="mfont32 color-999 font">{{ parseTime(detailCon.releaseTime, "{y}-{m}-{d}") }}</div>
      <div v-html="detailCon.content" class="h5ContentHtml" ref="h5ContentHtml" v-prevent-copy></div>
    </div>
  </div>
</template>

<script setup lang="ts">
// import { h5TrendsOfChairmanInfo } from "@/api/H5/chairman";
import { h5VersionUpdateInfo } from "@/api/H5/update";
import { ref } from "vue";
import { parseTime } from "@/utils";
import { useRoute } from "vue-router";
const route = useRoute();
const versionUpdateId = ref();
versionUpdateId.value = route.query.id;
const h5ContentHtml: any = ref();
const detailCon = ref({
  title: "",
  releaseTime: "",
  publishTime: "",
  content: ""
});
const getInfo = () => {
  h5VersionUpdateInfo({ versionUpdateId: versionUpdateId.value }).then((res: any) => {
    detailCon.value = res.data;
    nextTick(() => {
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
onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
.updateDetail {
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
    .mfont32 {
      margin-top: 10px;
      font-size: 32px;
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
