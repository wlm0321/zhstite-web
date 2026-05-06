<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-12 10:02:56
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-03 10:59:22
 * @Description: 
 * @FilePath: \ztportal-web\src\components\configComponent\application.vue
 * 
-->
<template>
  <div class="iconCenter flex-box" ref="iconCenter">
    <img src="@/assets/logo/home_semicircle.png" class="home_semicircle" />
    <homeHeader title="应用" :identifying="'trendsLeft'" :slotName="'noShow'"></homeHeader>
    <el-carousel
      ref="carousel"
      v-if="apps.length > 0"
      :autoplay="false"
      arrow="never"
      indicator-position="outside"
      style="flex: 1"
      trigger="click"
    >
      <el-carousel-item v-for="item in apps" :key="item" class="icon-list flex-box flex-around">
        <div
          v-for="i in item"
          :key="i"
          class="app_icon flx-center flex-direction-c"
          @click="jump(i)"
          :style="{ width: appWidth }"
        >
          <div class="icon-content">
            <img :src="i?.icon" alt="" class="img" />
            <div class="color-333 fonts">{{ i?.name }}</div>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>
    <!-- </div> -->
    <div v-else class="scrollBar flx-center">
      <noData></noData>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useDebounceFn } from "@vueuse/core";
import { jumpUrl } from "@/api/workbench/serviceCenter";
import { businessList } from "@/api/workbench/serviceCenter";
import noData from "@/components/noData/index.vue";
import homeHeader from "@/views/companyPortal/home/components/header.vue";
const apps: any = ref([]);
const iconCenter = ref();
const allApps: any = ref([]);
const appWidth = ref("20%");
const appsArrange = ref(10); // 默认一页10个
const jump = async (item: any) => {
  let postData = {
    type: 101,
    dataId: item.code
  };
  let res = await jumpUrl(postData);
  if (res.code === 20000) {
    window.open(res.data.url, "_blank");
  }
};
// watch(
//   () => props.apps,
//   (newApps: any) => {
//     apps.value = newApps && newApps.length ? newApps : list2;
//   },
//   { immediate: true }
// );
const getBusinessList = async () => {
  let postData = {
    category: 102
  };
  let res = await businessList(postData);
  if (res.code === 20000) {
    allApps.value = res.data.array;
    apps.value = [];
    listeningWindow();
  }
};
const disposeAppData = (val: number) => {
  apps.value = [];
  Array.from(new Array(Math.ceil(allApps.value.length / val)), (item: any, index: any) => {
    apps.value.push(
      allApps.value.slice(index * val, (index + 1) * val > allApps.value.length ? allApps.value.length : (index + 1) * val)
    );
  });
};
const carousel = ref();
const listeningWindow = useDebounceFn(() => {
  let iconWidth = iconCenter.value?.clientWidth;
  let iconheight = iconCenter.value?.clientHeight - 65; //实际内容高度
  let releasableHeight = Math.floor(iconheight / 100);
  releasableHeight = iconheight < 180 ? 1 : 2;
  console.log(releasableHeight, iconheight);
  if (iconWidth < 400) {
    appWidth.value = "25%";
    disposeAppData(4 * releasableHeight);
  } else if (iconWidth >= 400 && iconWidth < 474) {
    appWidth.value = "20%";
    disposeAppData((appsArrange.value / 2) * releasableHeight);
  } else if (iconWidth > 474) {
    appWidth.value = "16.66%";
    disposeAppData(6 * releasableHeight);
  }
}, 100);
window.addEventListener("resize", listeningWindow, false);
onMounted(async () => {
  await getBusinessList();
});
</script>

<style scoped lang="scss">
.iconCenter {
  width: 100%;
  height: 100%;
  padding: 14px 15px 0px 15px;
  overflow: hidden;
  border-radius: 6px;
  background: #ffffff;
  flex-direction: column;
  position: relative;
  .home_semicircle {
    position: absolute;
    width: 17px;
    height: 17px;
    left: 14px;
    top: 14px;
  }
  :deep(.home_main_headline) {
    padding-left: 4px;
    margin-top: 2px;
  }
  :deep(.home_main_headline)::before {
    content: "业务";
    color: #004a9a;
  }
  :deep(.home_main_header) {
    padding-left: 0;
    margin-bottom: 13px;
  }
}
.icon-list {
  flex: 1;
  overflow: hidden;
  width: 100%;
  background: #ffffff;
  border-radius: 6px;
  text-align: center;
  justify-content: flex-start;
  flex-wrap: wrap;
  align-content: flex-start;
  .img {
    max-width: 54px;
    max-height: 54px;
    width: 100%;
    display: block;
    max-width: 100%;
    height: auto;
    overflow: hidden;
    max-width: 54px;
    max-height: 54px;
    min-width: 54px;
    min-height: 54px;
  }
  .app_icon {
    cursor: pointer;
    // width: 20%;
    // height: auto;
    height: 50%;
    overflow: hidden;
    // margin-right: 2%;
    // margin-bottom: 1%;
    &:hover {
      cursor: pointer;
      background: #f2f4f7;
      border-radius: 8px;
    }
  }
  .app_icon:nth-child(5n) {
    margin-right: 0;
  }
  .fonts {
    font-size: 12px;
    font-family: PingFangSC-Regular, PingFang SC;
    font-weight: 400;
    margin-top: 6px;
    white-space: nowrap;
  }
  .icon-content {
    width: 100%;
    min-width: 74px;
    padding: 10px;
    overflow: hidden;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    // min-height: 102px;
  }
}
.scrollBar {
  overflow: hidden;
  height: 100%;
}
:deep(.el-carousel) {
  display: flex;
  flex-direction: column;
  .el-carousel__indicator--horizontal {
    padding: 0 var(--el-carousel-indicator-padding-horizontal);
  }
}

:deep(.el-carousel__container) {
  height: 100%;
  overflow: hidden;
}
:deep(.is-active) {
  .el-carousel__button {
    width: 16px !important;
    height: 6px !important;
    background: #004a9a !important;
    border-radius: 3px !important;
  }
}
:deep(.el-carousel__button) {
  width: 6px;
  height: 6px;
  background: #dadada;
  border-radius: 3px;
}
:deep(.el-carousel__indicators--outside button) {
  opacity: 1;
}
:deep(.home_main_header) {
  margin-bottom: 0 !important;
}
:deep(.el-carousel__indicators) {
  line-height: 1;
  height: 24px;
}
</style>
