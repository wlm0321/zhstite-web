<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-25 16:04:47
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-13 11:23:16
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbenchConfiguration\configuration\index.vue
 * 
-->
<template>
  <!-- 工作台配置 -->
  <div class="workbenchConfiguration">
    <!-- 默认样式1 8栏样式-->
    <template v-if="layoutData?.layoutType === 101">
      <defalutColumnsOne
        v-model:components="layoutData.layout.components"
        v-model:layoutData="layoutData"
        @refresh="getMyPortalInfo"
      ></defalutColumnsOne>
    </template>
  </div>
</template>

<script setup lang="ts">
import { myPortalInfo } from "@/api/index";
import defalutColumnsOne from "./components/defalutColumnsOne.vue";
import { storeToRefs } from "pinia";
import { useUserStore } from "@/store/modules/user";

const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const layoutData = ref();
const getMyPortalInfo = async () => {
  let postData = {
    portalType: 103,
    staffId: userInfo.value.staffId
  };
  let res = await myPortalInfo(postData);
  if (res.code === 20000) {
    let newData: any[] = [];
    Array.from(new Array(8), (item: any, index: any) => {
      let flag = res.data?.layout.components.some((comI: any) => {
        return comI.location === index + 1;
      });
      if (!flag) {
        newData.push({ location: index + 1 });
      } else {
        let filterData = res.data?.layout.components.filter((filI: any) => filI.location === index + 1);
        newData.push(filterData[0]);
      }
    });
    res.data!.layout.components = newData;
    layoutData.value = res.data;
  }
};
onMounted(() => {
  getMyPortalInfo();
});
</script>

<style scoped lang="scss">
.workbenchConfiguration {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
}
</style>
