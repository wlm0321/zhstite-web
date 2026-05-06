<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-27 16:00:29
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-26 15:06:42
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\serviceCenter\index.vue
 * 
-->
<template>
  <div class="useCarManage flex-box flex-direction-c">
    <!-- search -->
    <!-- <div class="service_search">
      <el-input
        class="w25Per search-border"
        v-model="searchVal"
        placeholder="请输入业务应用名称"
        clearable
        @input="filtrationService"
      >
        <template #prefix>
          <el-icon color="#2E65DF"><Search /></el-icon>
        </template>
      </el-input>
    </div> -->
    <div class="service_search">
      <el-input
        class="search-border mr10"
        v-model="searchVal"
        style="width: 228px"
        clearable
        @clear="getBusinessList"
        placeholder="请输入关键字"
        @keyup.enter="filtrationService"
      >
        <template #prefix>
          <el-icon color="#004A9A">
            <Search />
          </el-icon>
        </template>
      </el-input>
      <el-button @click="filtrationService" type="primary">搜索</el-button>
      <!-- <el-button @click="reset">重置</el-button> -->
    </div>
    <!-- content -->
    <div class="service_content mt14 flex-box flex-wrap">
      <div
        v-for="(item, index) in serviceList"
        :key="index + 'serviceList'"
        class="serviceList flex-box mb10"
        @click="jump(item)"
      >
        <img :src="item.icon" alt="" class="icon" />
        <div class="content_text flex-box flex-direction-c ml10">
          <div class="CustomAppTypeIntro">{{ item.name }}</div>
          <div class="name mt8 sle">{{ item.description }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { businessList, jumpUrl } from "@/api/workbench/serviceCenter";
import { Search } from "@element-plus/icons-vue";
const searchVal = ref();
const serviceBusinessList = ref([]); //后端数据
const serviceList = ref<{ icon: string; description: string; name: string }[]>([]); //过滤的数据
const getBusinessList = async () => {
  let postData = {
    category: 102
  };
  let res = await businessList(postData);
  if (res.code === 20000) {
    serviceList.value = res.data.array;
    serviceBusinessList.value = res.data.array;
  }
};
const jump = async (item: any) => {
  let postData = {
    type: 101,
    dataId: item.code
  };
  let res = await jumpUrl(postData);
  if (res.code === 20000) {
    window.open(res.data.url, "_blank");
  }
};
const filtrationService = () => {
  serviceList.value = serviceBusinessList.value.filter((item: any) => {
    console.log(item, searchVal.value);
    return item.name.includes(searchVal.value);
  });
};
onMounted(() => {
  getBusinessList();
});
</script>
<style scoped lang="scss">
.useCarManage {
  width: 100%;
  height: 100%;
  background: #fff;
  padding: 20px;
  border-radius: 6px;
  overflow: hidden;
  .service_content {
    width: 100%;
    .serviceList {
      cursor: pointer;
      border-radius: 9px;
      padding: 14px 16px;
      background: #f9f9f9;
      width: calc(25% - 40px);
      box-sizing: content-box;
      margin-right: 10px;
      align-items: center;
      &:nth-child(4n) {
        margin-right: 0px;
      }
      .icon {
        width: 44px;
        height: 44px;
        vertical-align: middle;
      }
      .CustomAppTypeIntro {
        font-size: 14px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 500;
        color: #000;
        line-height: 14px;
      }
      .name {
        height: 14px;
        font-size: 14px;
        font-family: PingFangSC, PingFang SC;
        font-weight: 400;
        color: #666666;
        line-height: 14px;
      }
    }
    .serviceList:hover {
      background: #edf3f9;
    }
  }
  .content_text {
    width: calc(100% - 60px);
  }
}
</style>
