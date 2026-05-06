<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-20 14:18:33
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-21 14:32:18
 * @Description: 
 * @FilePath: \ztportal-web\src\components\noData\index.vue
 * 
-->
<template>
  <div class="nodata-box flex-box flex-ver aa">
    <el-empty
      class="no-padding"
      image="https://zh-test-bucket.oss-cn-hangzhou.aliyuncs.com/portal/1713258069323_nodata.png"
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
  description: "暂无数据"
});
</script>

<style scoped lang="scss">
.nodata-box {
  width: 100%;
  height: 100%;
}
</style>
