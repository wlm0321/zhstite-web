<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-12 10:02:56
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-18 09:59:26
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\commission\components\iconCenter.vue
 * 
-->
<template>
  <div class="iconCenter">
    <div v-if="list1.length > 0" class="icon-list flex-box flex-around flex-ver-v">
      <div v-for="(item, index) in list1" :key="index">
        <div class="icon-content">
          <!-- <img :src="item.img" alt="" class="img" />
          <div class="color-333 fonts">{{ item.name }}</div> -->
        </div>
      </div>
    </div>
    <div v-else class="icon-list flex-box flex-ver-v">
      <div class="iconCenter text-center color-999">暂无数据</div>
    </div>
  </div>
</template>

<script setup lang="ts">
let list1 = reactive([]);
</script>

<style scoped lang="scss">
.iconCenter {
  width: 100%;
}
.icon-list {
  width: 884px;
  height: 123px;
  background: #ffffff;
  border-radius: 6px;
  margin-top: 10px;
  text-align: center;
  .img {
    width: 54px;
    height: 54px;
  }
  .fonts {
    font-size: 14px;
    font-family: PingFangSC-Regular, PingFang SC;
    font-weight: 400;
    margin-top: 6px;
  }
}
</style>
