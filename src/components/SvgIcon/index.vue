<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-22 19:49:41
 * @Description: 
 * @FilePath: \ztportal-web\src\components\SvgIcon\index.vue
 * 
-->
<template>
  <div v-if="isExt" :style="styleExternalIcon" class="svg-external-icon svg-icon" v-bind="$attrs" />
  <svg v-else :class="svgClass" aria-hidden="true" v-bind="$attrs">
    <use :xlink:href="iconName" />
  </svg>
</template>

<script setup lang="ts">
import { isExternal } from "@/utils/validate";
const props = defineProps({
  iconClass: {
    type: String,
    required: true
  },
  className: {
    type: String,
    default: ""
  }
});

const isExt = computed(() => isExternal(props!.iconClass));
const iconName = computed(() => `#${props.iconClass}`);
// console.log(iconName.value, "isExt");

const svgClass = computed(() => {
  if (props.className) {
    return "svg-icon " + props.className;
  } else {
    return "svg-icon";
  }
});
// console.log(svgClass.value, "isExt");

const styleExternalIcon = computed(() => ({
  mask: `url(${props.iconClass}) no-repeat 50% 50%`,
  "-webkit-mask": `url(${props.iconClass}) no-repeat 50% 50%`
}));
</script>

<style scoped>
.svg-icon {
  width: 20px;
  height: 20px;
  overflow: hidden;
  vertical-align: -0.15em;
  fill: currentColor !important;
}
.svg-external-icon {
  display: inline-block;
  background-color: currentColor;
  mask-size: cover !important;
}
</style>
