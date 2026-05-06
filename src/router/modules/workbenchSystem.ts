/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-19 15:53:05
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-19 16:01:10
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\workbenchSystem.ts
 *
 */
export const workbenchSystemRouter: Menu.MenuOptions[] = [
  {
    path: "/workbenchConfiguration",
    name: "workbenchConfiguration",
    router: "/workbenchConfiguration/configuration/index",
    component: () => import("@/views/workbenchConfiguration/configuration/index.vue"),
    meta: {
      icon: "",
      title: "工作台配置",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-shouye",
      currentRouteFile: "workbenchConfiguration"
    },
    children: []
  }
];
