<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-07 16:24:54
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-24 16:37:43
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\loginSystem\portalTheme.vue
 * 
-->
<template>
  <div class="portalTheme">
    <!-- btn_header -->
    <radioGroupBtn v-model:btnDefault="btnDefault" @change-btn="changeBtn" :radioGroupList="radioGroupList"></radioGroupBtn>
    <!-- content -->
    <!-- 门户主题 -->
    <div class="protal_content pl20 mt14 flex-box flex-wrap" v-if="defaultShowTab['门户主题']">
      <div v-for="(proI, proJ) in protalImg" :key="proJ + 'protalImg'" class="protalImg mr20">
        <img :src="proI.imageUrl" alt="" class="img" />
        <div class="flex-box flex-between text_content flex-ver-v">
          <span class="text">{{ proI.intro }}</span>
          <!-- <el-button class="btn" type="primary" round plain>预览</el-button> -->
        </div>
      </div>
    </div>
    <!-- 布局库 -->
    <div class="protal_content pl20 mt14 flex-box flex-wrap" v-if="defaultShowTab['布局库']">
      <div v-for="(proI, proJ) in layoutList" :key="proJ + 'layoutList'" class="protalImg mr20">
        <img :src="proI.imageUrl" alt="" class="img" />
        <div class="flex-box flex-between text_content flex-ver-v">
          <span class="text">{{ proI.intro }}</span>
          <!-- <el-button class="btn" type="primary" round plain>预览</el-button> -->
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from "vue";
import { portalThemeList, portalLayoutList } from "@/api/System/portalTheme";
import radioGroupBtn from "@/components/radioButton/index.vue";
import { useI18n } from "vue-i18n";
import { organization } from "./type";
const { t } = useI18n();
const btnDefault = ref("门户主题");
const defaultShowTab = computed(() => {
  return { [btnDefault.value]: true };
});
const radioGroupList = reactive([{ label: "门户主题", code: "558701" }, { label: "布局库" }]);
const protalImg = ref<organization.portalThemeImage[]>([]);
const getportalThemeList = () => {
  portalThemeList().then((res: any) => {
    protalImg.value = res.data.array;
  });
};
const layoutList = ref<organization.portalThemeImage[]>([]);
const getPortalLayoutList = () => {
  portalLayoutList().then((res: any) => {
    layoutList.value = res.data.array;
  });
};
const changeBtn = async (val: string) => {
  console.log(val);
  switch (val) {
    case t("门户主题"):
      getportalThemeList();
      break;
    case t("布局库"):
      getPortalLayoutList();
      break;
  }
};
onMounted(() => {
  getportalThemeList();
});
</script>

<style scoped lang="scss">
.portalTheme {
  background-color: var(--el-color-white);
  height: 100%;
  .protal_content {
    width: 100%;
    .protalImg {
      width: 200px;
      .img {
        width: 100%;
        height: 135px;
      }
      .text_content {
        padding: 12px;
        font-size: 14px;
      }
    }
  }
}
</style>
