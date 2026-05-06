/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-06-05 11:10:29
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-05 11:40:50
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\workOrderRouter.ts
 *
 */
export const workOrderRouter: Menu.MenuOptions[] = [
  {
    path: "/workOrderCenter",
    name: "workOrderCenter",
    code: "885161",
    router: "/workOrderCenter/index",
    component: () => import("@/views/workOrderCenter/index.vue"),
    meta: {
      icon: "",
      title: "工作台",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-quanlingyuguimo",
      currentRouteFile: "workOrderRouter"
    },
    children: []
  },
  {
    path: "/workOrderCenter/myOrder",
    name: "myOrder",
    code: "098331",
    router: "/workOrderCenter/myOrder",
    component: () => import("@/views/workOrderCenter/myOrder.vue"),
    meta: {
      icon: "",
      title: "我的工单",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-wendang",
      currentRouteFile: "workOrderRouter"
    },
    children: []
  },
  {
    path: "/workOrderCenter/orderManage",
    name: "orderManage",
    code: "904652",
    router: "/workOrderCenter/orderManage",
    component: () => import("@/views/workOrderCenter/orderManage.vue"),
    meta: {
      icon: "",
      title: "工单管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-guanli",
      currentRouteFile: "workOrderRouter"
    },
    children: []
  },
  {
    path: "/workOrderCenter/orderDetail",
    name: "orderDetail",
    router: "/workOrderCenter/orderDetail",
    component: () => import("@/views/workOrderCenter/orderDetail.vue"),
    meta: {
      icon: "",
      title: "工单详情",
      isLink: "",
      isHide: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-guanli",
      currentRouteFile: "workOrderRouter"
    }
  }
];
