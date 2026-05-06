<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-01-05 15:07:02
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-03 10:07:37
 * @Description: 
 * @FilePath: \ztportal-web\src\components\mobileSlippableList\index.vue
 * 
-->
<template>
  <div class="slippableList" ref="slippableListRef">
    <van-pull-refresh v-model="loading" @refresh="onRefresh" :success-text="props.successText">
      <!-- 自定义 下拉插槽-->
      <slot name="pulling" v-if="props.ifPulling"></slot>
      <slot name="loosing" v-if="props.ifPulling"></slot>
      <slot name="loading" v-if="props.ifPulling"></slot>
      <van-col :span="props.colSpan" :offset="props.offset" :gutter="props.gutter">
        <template v-for="(_, name) in slots" :key="name">
          <slot v-if="!isExcluded(name as string)" :name="name" v-bind="$attrs"> </slot>
        </template>
        <van-back-top
          v-if="props.backTopType.backTop"
          :right="props.backTopType.right"
          :bottom="props.backTopType.bottom"
          :class="props.backTopType.className"
          :teleport="slippableListRef"
          class="cu"
        >
          <img
            class="customImg"
            v-if="props.backTopType.customBack"
            src="https://test-bucket.zhihanyun.com/portal/1709359137166_arrow_up@2x.png"
          />
          <slot v-else name="vanBackTop" v-bind="$attrs"> </slot>
        </van-back-top>
      </van-col>
    </van-pull-refresh>
  </div>
</template>
<script setup lang="ts" name="mobileSlippableList">
import { MobileSlippableListType } from "./type";
import { useSlots } from "vue";
const slots = useSlots();
const loading = ref(false);
const slippableListRef = ref();
const emits = defineEmits(["onRefresh"]);
const props = withDefaults(defineProps<Partial<MobileSlippableListType.defaultPorps>>(), {
  colSpan: 24,
  offset: 0,
  gutter: 0,
  successText: "刷新成功",
  ifPulling: false,
  backTopType: () => ({
    backTop: false,
    right: "5vw",
    bottom: "5vh",
    className: "custom",
    customBack: false
  })
});
// 触发下拉刷新
const onRefresh = () => {
  emits("onRefresh");
};
const finshReFresh = (status: boolean = true): void => {
  // 后续 value根据实际需求增加
  setTimeout(() => {
    loading.value = status;
  }, 100);
};
const isExcluded = (name: string) => {
  // 返回true表示该插槽应该被排除，false表示保留
  return name === "vanBackTop";
};
defineExpose({ finshReFresh, loading });
</script>
<style lang="scss" scoped>
::-webkit-scrollbar {
  width: 0; /* 隐藏滚动条 */
  height: 0;
}
.slippableList {
  width: 100%;
  overflow: scroll;
}
// .custom {
//   height: 80px;
//   width: 80px;
//   background: #ffffff;
//   box-shadow: 0px 6px 20px 0px rgba(20, 64, 163, 0.22);
// }
:deep(.cu) {
  height: 45px;
  width: 45px;
  background: #ffffff;
  box-shadow: 0px 6px 20px 0px rgba(20, 64, 163, 0.22);
}
.customImg {
  height: 25px;
  width: 25px;
}
</style>
