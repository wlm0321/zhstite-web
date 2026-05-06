/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-23 17:12:20
 * @Description:
 * @FilePath: \ztportal-web\src\store\modules\global.ts
 *
 */
import { defineStore } from "pinia";
import { GlobalState } from "@/store/interface";
import { DEFAULT_PRIMARY, TEXT_PRIMARY } from "@/config";
import piniaPersistConfig from "@/config/piniaPersist";
export const useGlobalStore = defineStore({
  id: "global",
  // 修改默认值之后，需清除 localStorage 数据
  state: (): GlobalState => ({
    // 布局模式 (纵向：vertical | 经典：classic | 横向：transverse | 分栏：columns)
    layout: "classic",
    // element 组件大小
    assemblySize: "default",
    // 当前系统语言
    language: "zh",
    // 当前页面是否全屏
    maximize: false,
    // 主题颜色
    primary: DEFAULT_PRIMARY,
    // 主题字体颜色
    textPrimay: TEXT_PRIMARY,
    // 深色模式
    isDark: false,
    // 灰色模式
    isGrey: false,
    // 色弱模式
    isWeak: false,
    // 侧边栏反转 (目前仅支持 'vertical' 模式)
    asideInverted: true,
    // 折叠菜单
    isCollapse: false,
    // 面包屑导航
    breadcrumb: true,
    // 面包屑导航图标
    breadcrumbIcon: true,
    // 标签页
    tabs: true,
    // 标签页图标
    tabsIcon: false,
    // 页脚
    footer: true,
    //默认 账号登录
    loginOption: "account",
    // 头部组件
    headerComp: "select",
    // 头部标题
    navTitle: "portalSystem",
    //  默认的页面 对应的路由
    defaultRouter: "groupHome",
    // 纵向布局 头部颜色 特殊处理
    headerBkColor: "#ffffff",
    //全局颜色
    globalColor: "#004A9A",
    //首页下拉列表
    selectList: [],
    // 首页下拉全部数据
    headerSelectInfo: {},
    // 首页下拉绑定
    selectVlaue: "",
    // 首页下拉绑定
    selectOrganizeId: null,
    //要跳转的页面 浏览器回退判断用
    toNextPath: "",
    //页面刷新
    isMainShow: true,
    //是否有路由
    hasRouter: true,
    fromPath: ""
  }),
  getters: {},
  actions: {
    // Set GlobalState
    setGlobalState(key: keyof GlobalState, val: any) {
      this.$patch({ [key]: val });
    },
    //重置state
    clearGlobaStore() {
      useGlobalStore().$reset();
    }
  },
  persist: piniaPersistConfig("ztPortal-global")
});
