<template>
  <div class="nodata-box flex-box flex-ver aa">
    <el-empty
      class="no-padding"
      image="https://test-bucket.zhihanyun.com/portal/1712652702534_noRecently.png "
      :description="props.description"
      :image-size="props.imageSize"
    />
  </div>
</template>
<script setup lang="ts">
interface uploadMul {
  imageSize: number;
  description?: string;
}
const props = withDefaults(defineProps<Partial<uploadMul>>(), {
  imageSize: 150,
  description: "暂无会议"
});
</script>

<style scoped lang="scss">
.nodata-box {
  width: 100%;
  height: 100%;
}
</style>
