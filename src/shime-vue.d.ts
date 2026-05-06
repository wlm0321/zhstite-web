/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-22 15:59:33
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-03-11 16:28:20
 * @Description:
 * @FilePath: \ztportal-web\src\shime-vue.d.ts
 *
 */
declare module "ali-oss";
declare module "@fullcalendar/vue3";
declare module "@fullcalendar/daygrid";
declare module "@fullcalendar/interaction";
declare module "@fullcalendar/timegrid";
declare module "@tencentcloud/chat";
declare module "@gausszhou/vue3-drag-resize-rotate";
declare module "postcss-pxtorem";
declare module "vue-jsonp";
declare module "@tinymce/tinymce-vue";
declare module "pdfjs-dist/build/pdf";
declare module "pdfjs-dist/build/pdf.worker.entry";
declare module "swiper/modules";
declare module "swiper/vue";
declare module "js-base64";
declare module "lodash";
declare module "qrcodejs2-fix";
declare module "vue-masonry/src/masonry-vueh3.plugin";
declare module "react/jsx-runtime";
declare module "pdfjs-dist/legacy/build/pdf.worker.mjs";
declare module "file-saver";

// declare module "mathjs";
// interface Window {
//   handleMessage: any;
// }

declare module "*.vue" {
  import type { DefineComponent } from "vue";
  // eslint-disable-next-line @typescript-eslint/no-explicit-any, @typescript-eslint/ban-types
  const component: DefineComponent<{}, {}, any>;
  export default component;
}
