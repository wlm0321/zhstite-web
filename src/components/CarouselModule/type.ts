/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-23 16:27:03
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-22 19:08:40
 * @Description:
 * @FilePath: \ztportal-web\src\components\CarouselModule\type.ts
 *
 */
export declare namespace CarouselModule {
  interface swiperOption {
    spaceBetween: Number; //slide之间的距离（单位px）。默认：0
    slidesPerView: Number; // 一屏显示的slide个数  'auto'
    slidesPerGroup: Number; //每组多少个swiper滑块
    // centeredSlides: true, // 居中的slide是否标记为active，默认是最左active,这样样式即可生效
    // slideToClickedSlide: true, // 点击的slide会居中
    loop: boolean; // 循环播放, 可有无限滚动效果，初始加载即是滚动后的效果
    scrollbar: object | null;
    grabCursor: boolean; //抓手光标
    autoplay: object;
    //使用前进后退按钮来控制Swiper切换。
    navigation: boolean; // 1默认，在内
    // 2前进、后退按钮放到容器的外面
    // navigation: {
    //   nextEl: ".swiper-button-next",
    //   prevEl: ".swiper-button-prev",
    //   hiddenClass: "button-hidden", //隐藏时的class
    //   disabledClass: "button-disabled", //不可用时的class
    // },

    //使用分页器导航
    // pagination: object;
    carouselSlotName: string | null;
  }
}
