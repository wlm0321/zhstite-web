<template>
  <div class="useCarManage">
    <iframe :src="iframeSrc" referrerPolicy="no-referrer" style="flex: 1" frameborder="0"></iframe>
  </div>
</template>

<script setup lang="ts">
import { jumpUrl } from "@/api/workbench/serviceCenter";

const iframeSrc = ref("");
const getJumpUrl = async () => {
  let postData = {
    dataId: 1009,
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
.useCarManage {
  height: 100%;
  width: 100%;
  display: flex;
  flex-direction: column;
}
</style>
