<template>
  <div class="shortcut">
    <!-- header -->
    <div class="title-head">快捷入口</div>
    <div class="flex-box flex-wrap">
      <div class="content" v-for="(item, index) in homeImgList" :key="index">
        <!-- <div class="content" v-for="(item, index) in list" :key="index"> -->
        <img :src="item.img" alt="" class="img" />
        <div class="color-333 font14 mt5">{{ item.text }}</div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import enums from "@/utils/enums";
import { disposeImgList } from "@/utils";
const textList = reactive(enums.bulletinTextList);
let homeImgList = reactive(disposeImgList(textList));
</script>

<style scoped lang="scss">
.shortcut {
  width: 410px;
  height: 248px;
  background: #fff;
  border-radius: 6px;
  padding: 10px 20px;
  .title-head {
    color: #333;
    font-weight: 600;
    font-size: 16px;
    margin-bottom: 20px;
  }
  .content {
    width: 25%;
    text-align: center;
    margin-bottom: 14px;
    .img {
      width: 54px;
      height: 54px;
    }
  }
}
</style>
