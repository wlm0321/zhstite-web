<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-23 10:01:07
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-07 16:50:34
 * @Description: 
 * @FilePath: \ztportal-web\src\components\CarouselModule\index.vue
 * 
-->
<template>
  <div class="CarouselModule" :style="{ width: '100%', height: '100%' }">
    <swiper
      class="top-swiper"
      v-if="imgList.length > 0"
      ref="swiperRef"
      :modules="modules"
      :style="{
        '--swiper-navigation-color': '#fff',
        '--swiper-pagination-color': '#fff',
        '--swiper-navigation-size': '25px'
      }"
      navigation
      :slides-per-view="1"
      :loop="true"
      :pagination="{ clickable: true }"
      :autoplay="{ delay: 3000, disableOnInteraction: false }"
      @slide-next-transition-start="($event:any) => NextTransionStart($event)"
      @slide-prev-transition-start="($event:any) => PrevTransionStart($event)"
      @touch-move="touchmove"
      @touch-end="touchend"
    >
      <swiper-slide
        class="slide"
        :class="item.newsNoticeId ? 'point' : ''"
        v-for="(item, index) in imgList"
        :key="index"
        @click="toDetail(item)"
      >
        <img :src="item?.cover" alt="" class="img" />
        <div v-if="item.title" class="title over-nowrap">
          {{ item.title }}
        </div>
      </swiper-slide>
    </swiper>
    <div v-else class="scrollBar">
      <noData></noData>
    </div>
  </div>
</template>

<script setup lang="ts" name="CarouselModule">
import { ref } from "vue";
import "animate.css";
import { Navigation, Thumbs, Pagination, Autoplay } from "swiper/modules";
import { Swiper, SwiperSlide } from "swiper/vue";
import { rotationList } from "@/api";
import { useRouter } from "vue-router";
const router = useRouter();
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { newsBulletinType } = storeToRefs(userStore);
import "swiper/css";
import "swiper/css/pagination"; // 轮播图底面的小圆点
import "swiper/css/navigation"; // 轮播图两边的左右箭头
import "swiper/css/thumbs";
import "swiper/css/scrollbar"; // 轮播图的滚动条
// import type SwiperClass from "swiper";
import { useGlobalStore } from "@/store/modules/global";
const globalStore = useGlobalStore();
const { selectOrganizeId } = storeToRefs(globalStore);
const organizeId = ref(selectOrganizeId.value);
const imgList: any = ref<{ cover: string; title: string }[]>([
  { cover: "https://test-bucket.zhihanyun.com/portal/login1.jpg", title: "" }
]);
const swiperRef = ref();
// const thumbsSwiper = ref<SwiperClass>();
const modules = ref([Navigation, Thumbs, Pagination, Autoplay]);
watch(
  () => selectOrganizeId.value,
  (newVal: any) => {
    console.log(newVal, "/api/schedules/organize/web/toDo/list");
    organizeId.value = newVal;
    onRotationList();
  }
);
const onRotationList = async () => {
  let postData = {
    organizeId: organizeId.value
  };
  let res = await rotationList(postData);
  if (res.code === 20000) {
    imgList.value = [];
    imgList.value = res.data.array?.length ? res.data.array : imgList.value;
  }
};
// 右滑
const NextTransionStart = (swiper: {
  slides: { [x: string]: { querySelector: (arg0: string) => any } };
  previousIndex: string | number;
  activeIndex: string | number;
}) => {
  //获取当前图片,并缩小
  let endimg = swiper.slides[swiper.previousIndex].querySelector("img");
  endimg.style.opacity = 0;
  endimg.style.transform = "scale(1.0)";
  endimg.style.transition = "opacity 0.2s ease, transform 0.8s ease";
  endimg.style.animation = "fadeOut 1s linear 0s forwards";
  //获取马上要滑动到的图片,并将他提前快速缩小.
  let starimg = swiper.slides[swiper.activeIndex].querySelector("img");
  starimg.style.opacity = 0;
  starimg.style.transform = "scale(1.0)";
  // starimg.style.transition = "opacity 0.01s ease, transform 0.01s ease";

  //快速缩小之后,在缓慢的放大
  setTimeout(function () {
    starimg.style.opacity = 1;
    starimg.style.transform = "scale(1)";
    starimg.style.transition = "opacity 0.8s ease, transform 0.8s ease";
    starimg.style.animation = "fadeIn 1s linear 0s forwards";
  }, 10);
};
//左滑也一样    复制一份就行
const PrevTransionStart = (swiper: {
  slides: { [x: string]: { querySelector: (arg0: string) => any } };
  previousIndex: string | number;
  activeIndex: string | number;
}) => {
  //获取当前图片,并缩小
  let endimg = swiper.slides[swiper.previousIndex].querySelector("img");
  endimg.style.opacity = 0;
  endimg.style.transform = "scale(1.0)";
  endimg.style.transition = "opacity 0.2s ease, transform 0.8s ease";
  endimg.style.animation = "fadeOut 1s linear 0s forwards";
  //获取马上要滑动到的图片,并将他提前快速缩小.
  let starimg = swiper.slides[swiper.activeIndex].querySelector("img");
  starimg.style.opacity = 0;
  starimg.style.transform = "scale(1.0)";
  starimg.style.transition = "opacity 0.01s ease, transform 0.01s ease";

  //快速缩小之后,在缓慢的放大
  setTimeout(function () {
    starimg.style.opacity = 1;
    starimg.style.transform = "scale(1)";
    starimg.style.transition = "opacity 0.8s ease, transform 0.8s ease";
    starimg.style.animation = "fadeIn 1s linear 0s forwards";
  }, 10);
};
// 手指摁下
const touchmove = (event: { touches: { currentX: any; startX: any } }, swiper: any) => {
  let cx = event.touches.currentX;
  let sx = event.touches.startX;
  //滑动缩放倍率,可以根据自己情况调整
  let opacitynum = ((cx - sx) / 2 / 188).toFixed(2);
  let scalenum = ((cx - sx) / 2 / 130).toFixed(2);
  //展示动画
  let starimg = swiper.value.slides[swiper.activeIndex].querySelector("img");
  starimg.style.opacity = opacitynum;
  starimg.style.transform = "scale(" + scalenum + ")";
  starimg.style.transition = "opacity 1s ease, transform 1s ease";
  starimg.style.animation = "fadeIn 1s linear 0s forwards";
};

//手指松开
// const touchend = (swiper: any) => {
const touchend = () => {
  //展示动画
  // let starimg = swiper.slides[swiper.activeIndex].querySelector("img");
  // starimg.style.opacity = 1;
  // starimg.style.transform = "scale(1)";
  // starimg.style.transition = "opacity 1s ease, transform 1s ease";
  // starimg.style.animation = "fadeIn 1s linear 0s forwards";
};
const toDetail = (item: any) => {
  if (item.newsNoticeId) {
    router.push({
      path: "/workbench/newsBulletin/newsNoticeDetail",
      query: { newsNoticeId: item.newsNoticeId, homeIndex: 1, newsBulletinType: newsBulletinType.value }
    });
  } else {
    return;
  }
};

onMounted(() => {
  onRotationList();
});
</script>

<style lang="scss" scoped>
.CarouselModule {
  border-radius: 6px;
  position: relative;
  background: #fff;
  :deep(.swiper-pagination) {
    bottom: 38px;
  }
  :deep(.swiper-pagination-bullet) {
    width: 6px;
    height: 6px;
    background: rgba(255, 255, 255, 0.7);
    border-radius: 3px;
    opacity: 0.65;
    bottom: 38px;
  }
  :deep(.swiper-pagination-bullet-active) {
    width: 24px;
    height: 6px;
    background: #2e65df;
    border-radius: 3px;
    opacity: 1;
  }
  .top-swiper {
    width: 100%;
    height: 100%;
    border-radius: 6px;
    .slide {
      position: relative;
      display: flex;
      align-items: center;
      justify-content: center;
    }
    .point {
      cursor: pointer;
    }
    .img {
      width: 100%;
      max-height: 100%;
      object-fit: cover; /* 图片将被裁剪以填充容器，可能部分图片会被隐藏 */
      object-position: center; /* 图片位于容器的中心 */
      border-radius: 6px;
    }
    .title {
      width: 100%;
      height: 36px;
      line-height: 36px;
      background: rgba(0, 0, 0, 0.36);
      border-radius: 0px 0px 6px 6px;
      color: #ffffff;
      font-weight: 400;
      font-size: 14px;
      padding-left: 15px;
      position: absolute;
      left: 0;
      box-sizing: border-box;
      bottom: 0;
    }
  }
  :deep(.swiper-button-prev),
  :deep(.swiper-button-next) {
    width: 24px;
    height: 24px;
    background: rgba(0, 0, 0, 0.24);
    border-radius: 50%;
    &::after {
      font-size: 10px;
    }
  }
}
.scrollBar {
  overflow: hidden;
  height: 100%;
}
</style>
