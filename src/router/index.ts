import { createRouter, createWebHashHistory } from "vue-router";

import { getToken, getH5Token } from "@/utils/cookies";
import { useAuthStore } from "@/store/modules/auth";
import { useUserStore } from "@/store/modules/user";
import { LOGIN_URL, ROUTER_WHITE_LIST, ROUTER_H5_LIST } from "@/config";
import { initDynamicRouter } from "@/router/modules/dynamicRouter";
import { staticRouter, errorRouter } from "@/router/modules/staticRouter";
import NProgress from "@/config/nprogress";
import { useGlobalStore } from "@/store/modules/global";
import { routerConfig } from "@/utils/index";
import { ElMessage } from "element-plus";
// import mittBus from "@/utils/mittBus";

// import { qiankunWindow } from "vite-plugin-qiankun/dist/helper";
/**
 * @description 路由参数配置简介
 * @param path ==> 菜单路径
 * @param name ==> 菜单别名(缓存页面的nama)
 * @param redirect ==> 重定向地址
 * @param component ==> 视图文件路径
 * @param meta ==> 菜单信息
 * @param meta.icon ==> 菜单图标
 * @param meta.title ==> 菜单标题
 * @param meta.activeMenu ==> 当前路由为详情页时，需要高亮的菜单
 * @param meta.isLink ==> 是否外链
 * @param meta.isHide ==> 是否隐藏
 * @param meta.isFull ==> 是否全屏(示例：数据大屏页面)
 * @param meta.isAffix ==> 是否固定在 tabs nav
 * @param meta.isKeepAlive ==> 是否缓存
 * */
const router = createRouter({
  history: createWebHashHistory(),
  routes: [...staticRouter, ...errorRouter],
  scrollBehavior: () => ({ left: 0, top: 0 })
});

/**
 * @description 路由拦截 beforeEach
 * */
// 判断权限路由是否添加 防止无限重定向
router.beforeEach(async (to, from, next) => {
  // 1.NProgress 开始
  console.log(from);
  NProgress.start();
  if (getToken() || getH5Token() || ROUTER_H5_LIST.includes(to.path)) {
    // console.log(to, from, next);
    // 2.动态设置标题
    const globalStore = useGlobalStore();
    if (!to.path.includes("h5")) {
      resetRouter();
    }
    const authStore = useAuthStore();
    const userStore = useUserStore();
    const title = "门户";
    globalStore.setGlobalState("toNextPath", to.path);
    globalStore.setGlobalState("fromPath", from.path);
    document.title = to.meta.title ? `${to.meta.title}` : title;
    // 获取用户信息
    const { name } = storeToRefs(userStore);
    if (!name.value && !ROUTER_H5_LIST.includes(to.path)) await userStore.GetInfo();
    // 3.判断是访问登陆页，有 Token 就在当前页面，没有 Token 重置路由到登陆页
    if (to.path.toLocaleLowerCase() === LOGIN_URL) {
      // 要修改下 后续跳到保存路由中的第一条路由
      if (getToken()) return next({ path: "/workbench" });
    } else {
      if (to.path.includes("h5")) {
        if (!authStore.authMenuListGet.length || !authStore.isHasH5Router()) {
          // 路由中是否有h5name 否 则第一次
          await authStore.getAuthMenuList();
          await initDynamicRouter();
          return next({ ...to, replace: true });
        } else {
          next();
        }
      } else {
        if (!authStore.routerFlag) {
          await authStore.getAuthMenuList();
          await initDynamicRouter();
          authStore.setRouteName(to.name as string);
          authStore.routerFlagChangeStatus();
          return next({ ...to });
        } else {
          // 7.存储 routerName 做按钮权限筛选
          routerConfig(to.path);
          authStore.routerFlagChangeStatus();
          return next();
        }
      }
    }
  } else {
    // console.log(LOGIN_URL, "LOGIN_URL");
    // 4.判断访问页面是否在路由白名单地址(静态路由)中，如果存在直接放行
    if (ROUTER_WHITE_LIST.includes(to.path)) {
      next();
    } else {
      // 5.判断是否有 Token，没有重定向到 login 页面
      return next({ path: LOGIN_URL, replace: true });
    }
  }
});
/**
 * @description 重置路由
 * */
export const resetRouter = () => {
  const authStore = useAuthStore();
  if (authStore?.authMenuList.length) {
    authStore.flatMenuListGet?.forEach(route => {
      const { name } = route;
      // 删除现有路由
      if (name && router.hasRoute(name)) router.removeRoute(name);
    });
  }
};

/**
 * @description 路由跳转错误
 * */
router.onError(error => {
  NProgress.done();
  // router
  console.warn("路由错误", error.message);
  const pattern = /Loading chunk chunk-(.*)+ failed/g;
  const isChunkLoadFailed = error.message.match(pattern);
  if (isChunkLoadFailed) {
    ElMessage({
      message: "系统已升级，正在刷新本地存储，请稍候...",
      type: "warning",
      duration: 1500,
      offset: 60
    });
    // Message.success({ message: "审批成功" });
    location.reload();
  }
});

/**
 * @description 路由跳转结束
 * */
router.afterEach(() => {
  NProgress.done();
});

export default router;
