/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-16 15:38:04
 * @Description:
 * @FilePath: \ztportal-web\src\main.ts
 *
 */
import { createApp } from "vue";
import App from "./App.vue";
// iconfont css
import "@/assets/iconfont/iconfont.js";
import "@/assets/iconfont/iconfont.css";

import VueAwesomeSwiper from "vue-awesome-swiper";
// 引入swiper样式（按需导入）
// 引入swiper核心和所需模块
// import "swiper/swiper.scss";
// more module style...
//lodash
import * as _ from "lodash";
// use swiper modules
import router from "@/router";
// 所有业务api接口
import api from "@/api";
/**
 * element-plus
 */
import ElementPlus from "element-plus";
import "element-plus/dist/index.css";
// element dark css
import "element-plus/theme-chalk/dark/css-vars.css";
// custom element dark css
import "@/styles/theme/element-dark.scss";
// reset style sheet
import "@/styles/index.scss";
// 因element-plus默认是英文，我们指定一下默认中文
import locale from "element-plus/es/locale/lang/zh-cn";
// 图标并进行全局注册
import * as ElementPlusIconsVue from "@element-plus/icons-vue";

// vue i18n
import I18n from "@/languages";
import { setupElementPlus } from "@/components/ElMessage/index";
// pinia代替vuex
import pinia from "@/store";
import { registerStore } from "@/store/modules";
import "@gausszhou/vue3-drag-resize-rotate/lib/bundle.esm.css";
import TuiPlus from "@wocwin/t-ui-plus";
import "@wocwin/t-ui-plus/lib/style.css";
// svg渲染
import SvgIcon from "@/components/SvgIcon/index.vue";

import { VueMasonryPlugin } from "vue-masonry";
//添加事件管理者'passive'，来阻止'touchstart'事件，让页面更加流畅。 解决chrome下的warning问题
import "default-passive-events";
/**
 * 配置qiankun
 */
//vant
import "vant/lib/index.css";
import {
  Tabbar,
  TabbarItem,
  NavBar,
  Search,
  Empty,
  Tab,
  Tabs,
  DatePicker,
  Form,
  Field,
  CellGroup,
  PickerGroup,
  Loading,
  Overlay,
  PullRefresh,
  Uploader,
  ImagePreview,
  Dialog
} from "vant";
// 时间戳
import Moment from "moment";
import "moment/locale/zh-cn";
import { renderWithQiankun, qiankunWindow } from "vite-plugin-qiankun/dist/helper";
import floatMove from "@/utils/floatMove";
import preventCopy from "@/utils/preventCopy";
// import VConsole from "vconsole";
// const vConsole = new VConsole();
let instance: any = null;
function render(props: any = {}) {
  const { container } = props;
  instance = createApp(App);
  instance.use(pinia);
  setupElementPlus(instance);
  instance.use(router);
  instance.use(I18n);
  instance.use(Tab).use(Tabs);
  instance.use(Tabbar).use(TabbarItem);
  instance.use(NavBar);
  instance.use(Search);
  instance.use(DatePicker);
  instance.use(PullRefresh);
  instance.use(Empty);
  instance.use(floatMove);
  instance.use(preventCopy);
  instance.use(VueAwesomeSwiper);
  instance.use(VueMasonryPlugin);
  instance.use(Form);
  instance.use(Field);
  instance.use(PickerGroup);
  instance.use(CellGroup);
  instance.use(Loading);
  instance.use(Overlay);
  instance.use(Moment);
  instance.use(Uploader);
  instance.use(ImagePreview);
  instance.use(Dialog);
  // instance.use(vConsole);
  registerStore();
  // 注册全局api方法
  instance.config.globalProperties.$api = api;
  // 注册所有图标
  for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    instance.component(key, component);
  }
  // 注册ElementPlus
  instance.use(ElementPlus, {
    locale // 语言设置
    // size: Cookies.get('size') || 'medium' // 尺寸设置
  });
  // 自动注册全部本地组件
  // instance.use(baseComponentsInstall)
  instance.use(TuiPlus);
  instance.config.globalProperties.$_ = _;
  // 全局组件祖册
  instance.component(
    "SvgIcon",
    // 如果这个组件选项是通过 `export default` 导出的，那么就会优先使用 `.default`，否则回退到使用模块的根
    SvgIcon.default || SvgIcon
  );
  instance?.mount(container ? container.querySelector("#app") : "#app");
  console.log("开始加载相关内容");
}
// 增加qiankun子应用的render方法
renderWithQiankun({
  // 当前应用在主应用中的生命周期
  // 文档 https://qiankun.umijs.org/zh/guide/getting-started#
  mount(props: any) {
    render(props);
  },
  bootstrap() {
    console.log("%c", "color:green;", " ChildOne bootstrap");
  },
  update() {
    console.log("%c", "color:green;", " ChildOne update");
  },
  unmount(props: any) {
    console.log("unmount", props);
    instance.unmount();
    instance._container.innerHTML = "";
    instance = null;
  }
});

if (!qiankunWindow.__POWERED_BY_QIANKUN__) {
  // console.log("并不是qiankun渲染");
  render();
}
