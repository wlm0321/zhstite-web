<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-05-22 10:30:36
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-23 09:33:31
 * @Description: 
 * @FilePath: \ztportal-web\src\components\paging\index.vue
 * 
-->
<template>
  <el-pagination
    model-value:current-page="props.currentPage"
    v-model:page-size="props.pageSize"
    :small="props.small"
    :layout="props.layout"
    v-model:total="props.total"
    :pager-count="props.pagerCount"
    @current-change="handleCurrentChange"
    @size-change="handleSizeChange"
  />
</template>

<script setup lang="ts">
// import { ref } from "vue";
import { pagingType } from "./type";
const props = withDefaults(defineProps<Partial<pagingType.paginationType>>(), {
  currentPage: 1,
  pageSize: 10, //每页显示条目个数
  small: false,
  layout: "prev, pager, next, jumper",
  total: 1,
  pagerCount: 7, //设置最大页码按钮数。 页码按钮的数量，当总页数超过该值时会折叠5 | 7 | 9 | 11 | 13 | 15 | 17 | 19 | 21
  description: "暂无数据"
});
const emits = defineEmits(["checkCurrentChange", "checkSizeChange"]);

const handleCurrentChange = (val: number) => {
  emits("checkCurrentChange", val);
};
const handleSizeChange = (val: number) => {
  emits("checkSizeChange", val);
};
</script>

<style scoped lang="scss"></style>
