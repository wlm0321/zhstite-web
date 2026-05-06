<template>
  <div class="presidentTrends mt10 flex-box flex-between">
    <!-- 董事长动态 -->
    <div class="trendsLeft">
      <trendsLeft></trendsLeft>
    </div>
    <!-- 管理制度 -->
    <div class="trendsRight">
      <trendsRight></trendsRight>
    </div>
  </div>
</template>

<script setup lang="ts" name="presidentTrends">
// import { defineComponent ,reactive,ref} from "vue";
import trendsLeft from "./trendsLeft.vue";
import trendsRight from "./trendsRight.vue";
</script>

<style scoped lang="scss">
.presidentTrends {
  width: 100%;
  .trendsLeft,
  .trendsRight {
    height: 320px;
    width: 705px;
    background: var(--el-color-white);
    border-radius: 6px;
  }
}
</style>
