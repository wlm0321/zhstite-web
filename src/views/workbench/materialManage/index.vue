<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-02-26 14:42:26
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-02-26 14:42:42
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\materialManage\index.vue
 * 
-->
<template>
  <div class="materialManage">
    <iframe :src="iframeSrc" referrerPolicy="no-referrer" style="flex: 1" frameborder="0"></iframe>
  </div>
</template>

<script setup lang="ts">
import { jumpUrl } from "@/api/workbench/serviceCenter";

const iframeSrc = ref("");
const getJumpUrl = async () => {
  let postData = {
    dataId: 1014,
    type: 101
  };
  let data = await jumpUrl(postData);
  if (data.code === 20000) {
    iframeSrc.value = data.data.url;
  }
};
onMounted(() => {
  getJumpUrl();
});
</script>
<style scoped lang="scss">
.materialManage {
  height: 100%;
  width: 100%;
  display: flex;
  flex-direction: column;
}
</style>
