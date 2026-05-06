<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-25 16:15:54
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2024-04-10 09:47:19
 * @Description: 
 * @FilePath: /ztportal-web/src/views/companyPortal/home/components/header.vue
 * 
-->
<template>
  <div class="home_main_header flex-box flex-between">
    <div class="home_main_headline">{{ title }}</div>
    <slot name="btnGroup"></slot>
    <div class="home_main_more flex-box flex-ver" @click="evenMore" v-if="!props.slotName">
      更多<el-icon>
        <ArrowRight />
      </el-icon>
    </div>
    <!-- 自定义输入框插槽 -->
    <template v-if="props.slotName">
      <slot :name="props.slotName"></slot>
    </template>
  </div>
</template>

<script setup lang="ts">
import { Home } from "./type";
const props = withDefaults(defineProps<Partial<Home.headerProps>>(), {
  title: "",
  identifying: null,
  slotName: null
});
//注册emit
const emits = defineEmits(["evenMore"]);
const evenMore = () => {
  emits("evenMore", props.identifying);
};
</script>

<style scoped lang="scss">
.home_main_header {
  width: 100%;
  padding: 0 20px 0 20px;
  height: 26px;
  align-items: center;

  .home_main_headline {
    font-size: 16px;
    color: var(--el-text-color-primary);
    font-weight: 600;
  }

  .home_main_more {
    width: 56px;
    height: 24px;
    background: #f9f9f9;
    border-radius: 12px;
    color: var(--el-color-info);
    font-size: 12px;
    cursor: pointer;
    text-align: right;
    padding-left: 5px;
  }
  .home_main_more:hover {
    background: #f1f1f1;
  }
}
</style>
