<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-24 15:51:19
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-08-24 15:53:56
 * @Description: 
 * @FilePath: \ztportal-web\src\views\home\components\bulletinRight.vue
 * 
-->
<template>
  <div class="bulletinRight flex-box flex-wrap flex-between flex-ver-v">
    <div class="moduleList pointer flx-center flex-direction-c" v-for="(bulI, bulJ) in homeImgList" :key="bulJ + 'bulletinRight'">
      <img :src="bulI.img" alt="" class="img" />
      <div class="text">{{ bulI.text }}</div>
    </div>
  </div>
</template>

<script setup lang="ts" name="bulletinRight">
import { reactive } from "vue";
import { disposeImgList } from "@/utils";
import enums from "@/utils/enums";
const textList = reactive(enums.bulletinTextList);
let homeImgList = reactive(disposeImgList(textList));
</script>

<style scoped lang="scss">
.bulletinRight {
  padding: 19px 47px;
  .moduleList {
    width: 33.3%;
    .img {
      width: 54px;
      height: 54px;
    }
    .text {
      margin-top: 11px;
      line-height: 20px;
      font-size: 13px;
      text-align: center;
      width: 60px;
    }
  }
  .moduleList:nth-child(3n + 1) {
    align-items: flex-start;
  }
  .moduleList:nth-child(3n) {
    align-items: flex-end;
  }
}
</style>
