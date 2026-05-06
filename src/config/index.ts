/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-22 17:00:47
 * @Description:
 * @FilePath: \ztportal-web\src\config\index.ts
 *
 */
// ? 全局默认配置项

// 首页地址（默认）
export const HOME_URL: string = "/workbench";

// 登录页地址（默认）
export const LOGIN_URL: string = "/login";

// 默认横向主题颜色 蓝色
export const DEFAULT_PRIMARY: string = "#004A9A";

// 默认字体主题颜色
export const TEXT_PRIMARY: string = "#FFFFFF";

// 默认经典纵向主题颜色 白色
export const SYSTEM_PRIMARY: string = "#FFFFFF";

// 路由白名单地址（必须是本地存在的路由 staticRouter.ts 中）
export const ROUTER_WHITE_LIST: string[] = ["/login", "/500"];
//h5路由 直接访问地址
export const ROUTER_H5_LIST: string[] = [
  "/h5/download",
  "/h5/privacy",
  "/h5/agreement",
  "/h5/third/login",
  "/h5/third/success",
  "/h5/signMeeting"
];
// tranvserve 名单 刷新
export const tranvserveRouter: string[] = ["/message", "/information"];
