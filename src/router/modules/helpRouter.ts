export const helpRouter: Menu.MenuOptions[] = [
  {
    path: "/help",
    name: "help",
    router: "/help/index",
    component: () => import("@/views/help/index.vue"),
    meta: {
      icon: "",
      title: "帮助中心",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-Union",
      currentRouteFile: "helpRouter"
    }
  },
  {
    path: "/help/versionUpdate",
    name: "versionUpdate",
    router: "/help/versionUpdate",
    component: () => import("@/views/help/versionUpdate.vue"),
    meta: {
      icon: "",
      title: "更新说明",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-Union1",
      currentRouteFile: "helpRouter"
    },
    children: [
      {
        path: "/help/versionAdd",
        name: "versionAdd",
        router: "/help/versionAdd",
        component: () => import("@/views/help/versionAdd.vue"),
        meta: {
          icon: "",
          title: "新增动态",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          activeMenu: "/help/versionUpdate",
          currentRouteFile: "helpRouter"
        }
      },
      {
        path: "/help/versionInfo",
        name: "versionInfo",
        router: "/help/versionInfo",
        component: () => import("@/views/help/versionInfo.vue"),
        meta: {
          icon: "",
          title: "更新详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          activeMenu: "/help/versionUpdate",
          currentRouteFile: "helpRouter"
        }
      }
    ]
  }
];
