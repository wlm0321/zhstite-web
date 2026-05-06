/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-05 14:16:30
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\dynamicRouter.ts
 *
 */
import router, { resetRouter } from "@/router/index";
import { LOGIN_URL } from "@/config";
import { ElNotification } from "element-plus";
import { useAuthStore } from "@/store/modules/auth";
import { useGlobalStore } from "@/store/modules/global";
import { removeToken } from "@/utils/cookies";
// import mittBus from "@/utils/mittBus";
import { errorRouter } from "@/router/modules/staticRouter";
// import { tryHideFullScreenLoading, showFullScreenLoading } from "@/config/serviceLoading";
// import { isNullOrUnDef } from "@/utils/is";
// import { useGlobalStore } from "@/store/modules/global";
// 引入 views 文件夹下所有 vue 文件
const modules = import.meta.glob("@/views/**/*.vue");
/**
 * @description 初始化动态路由
 */
export const initDynamicRouter = async () => {
  const authStore = useAuthStore();
  const globalStore = useGlobalStore();
  resetRouter();
  try {
    // 1.获取菜单列表
    // 2.判断当前用户有没有菜单权限
    // console.log(authStore.authMenuListGet, "initDynamicRouter");
    if (!globalStore.hasRouter) {
      // 不在路由里
      errorRouter.forEach((item: any) => {
        router.addRoute(item);
      });
      return Promise.resolve(router);
    } else if (authStore.authMenuListGet) {
      if (!authStore.authMenuListGet.length) {
        ElNotification({
          title: "无权限访问",
          message: "当前账号无任何菜单权限，请联系系统管理员！",
          type: "warning",
          duration: 3000
        });
        removeToken();
        router.replace(LOGIN_URL);
        return Promise.reject("No permission");
      }
      // 3.添加动态路由
      authStore.flatMenuListGet.forEach((item: any) => {
        if (item.component && typeof item.component == "string") {
          item.component = modules["/src/views" + item.component + ".vue"];
        } else if (item.component && typeof item.component == "function") {
          item.component = modules["/src/views" + item.router + ".vue"];
        }
        if (item.meta.isFull) {
          //是否全屏
          router.addRoute(item);
        } else if (item.meta.isH5) {
          router.addRoute("h5", item);
        } else {
          router.addRoute("layout", item);
        }
      });
      return Promise.resolve(router);
    }
  } catch (error) {
    // 当按钮 || 菜单请求出错时，重定向到登陆页
    removeToken();
    router.replace(LOGIN_URL);
    return Promise.reject(error);
  }
};
export const nextDefaultHome = async (val?: string) => {
  if (val === "/configurationSystem") {
    val = "/organizationFrame";
  }
  router.push({ path: val! });
  // console.log("nextDefaultHome");
  // mittBus.emit("anewRefresh", false);
  // setTimeout(() => {
  //   mittBus.emit("anewRefresh", true);
  // }, 100);
};
