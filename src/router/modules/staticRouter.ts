/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-19 16:55:45
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-14 16:32:42
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\staticRouter.ts
 *
 */
import { RouteRecordRaw } from "vue-router";
import { HOME_URL, LOGIN_URL } from "@/config";
// import HomeView from "@/views/login.vue";
/**
 * staticRouter (静态路由)
 */
export const staticRouter: RouteRecordRaw[] = [
  {
    path: "/",
    redirect: LOGIN_URL
  },
  {
    path: LOGIN_URL,
    name: "login",
    component: () => import("@/views/login.vue"),
    meta: {
      title: "登录"
    }
  },
  {
    path: "/layout",
    name: "layout",
    component: () => import("@/layout/indexAsync.vue"),
    redirect: HOME_URL,
    children: []
  },
  {
    path: "/h5",
    name: "h5",
    component: () => import("@/layout/h5IndexAsync.vue"),
    children: []
  }
];

/**
 * errorRouter (错误页面路由)
 */
export const errorRouter = [
  {
    path: "/404",
    name: "404页面",
    component: () => import("@/views/error/404.vue"),
    // hidden: true,
    meta: {
      title: "404页面"
    }
  },
  {
    path: "/401",
    component: () => import("@/views/error/401.vue"),
    hidden: true,
    meta: {
      title: "401页面"
    }
  },
  {
    path: "/500",
    component: () => import("@/views/error/500.vue"),
    meta: {
      title: "500页面"
    }
  },
  // Resolve refresh page, route warnings
  {
    path: "/:pathMatch(.*)*",
    component: () => import("@/views/error/404.vue")
  }
];
