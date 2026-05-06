<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-11 15:15:55
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-08 10:52:07
 * @Description: 
 * @FilePath: \ztportal-web\src\views\companyPortal\home\components\defaultComposition.vue
 * 
-->
<template>
  <div class="defaultComposition">
    <div class="flex-box flex-wrap">
      <component :is="defaultComposition[slots[0]]"> </component>
      <component :is="defaultComposition[slots[1]]" class="ml10"> </component>
    </div>
    <div class="flex-box flex-wrap mt8">
      <div class="w620">
        <component :is="defaultComposition[slots[2]]"> </component>
      </div>
      <div class="w620 ml10">
        <component :is="defaultComposition[slots[3]]"> </component>
      </div>
    </div>
    <div class="bittomFive mt8 flex-box">
      <div class="w410">
        <component :is="defaultComposition[slots[4]]"></component>
      </div>
      <div class="w410 ml10">
        <component :is="defaultComposition[slots[5]]"></component>
      </div>
      <div class="warehouse ml10">
        <component :is="defaultComposition[slots[6]]"> </component>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, defineAsyncComponent } from "vue";
import { companyPortalConfig } from "./type";
const props = defineProps({
  layoutLlist: {
    type: Array,
    default: () => []
  }
});
const slots = ref<string[]>(["", "", "", "", "", "", ""]);
const defaultComposition: companyPortalConfig = {
  newsRotation: defineAsyncComponent(() => import("@/views/companyPortal/home/components/carousel.vue")),
  trendsChairman: defineAsyncComponent(() => import("@/views/companyPortal/home/components/dynamic.vue")),
  newsList: defineAsyncComponent(() => import("@/views/companyPortal/home/components/news.vue")),
  // documentCenter: defineAsyncComponent(() => import("@/views/companyPortal/home/components/documentCenter.vue")),
  managementSystem: defineAsyncComponent(() => import("@/views/companyPortal/home/components/management.vue")),
  fastUse: defineAsyncComponent(() => import("@/views/companyPortal/home/components/shortcut.vue")),
  warehouse: defineAsyncComponent(() => import("@/views/companyPortal/home/components/warehouse.vue"))
};
const getLocation = (val: String) => {
  const arr = ref();
  switch (val) {
    case "20001":
      arr.value = "trendsChairman";
      break;
    case "20002":
      arr.value = "newsRotation";
      break;
    case "20003":
      arr.value = "newsList";
      break;
    case "20004":
      arr.value = "managementSystem";
      break;
    case "20011":
      arr.value = "fastUse";
      break;
    case "20013":
      arr.value = "documentCenter";
      break;
    case "20014":
      arr.value = "warehouse";
      break;
    default:
      arr.value = "";
      break;
  }
  return arr;
};
props.layoutLlist.map((v: any) => {
  let arr = getLocation(v.code);
  slots.value[v.location - 1] = arr.value;
  // console.log(slots.value, "arrarrarr");
});
</script>

<style scoped lang="scss">
.defaultComposition {
  width: 100%;
  .w620 {
    width: 620px;
  }
  .bittomFive {
    .w410 {
      width: 410px;
    }
    .warehouse {
      overflow: auto;
      border-radius: 6px;
      width: 410px;
      height: 248px;
      border-radius: 6px;
      background: var(--el-color-white);
      padding: 10px 20px;
    }
  }
}
</style>
