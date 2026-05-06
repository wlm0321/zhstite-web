/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-18 11:36:19
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-07-16 14:30:45
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\mobileRouter.ts
 *
 */
export const mobileRouter: Menu.MenuOptions[] = [
  {
    path: "/h5/chairmanDynamic",
    name: "chairman",
    router: "/h5/chairman/index",
    component: () => import("@/views/h5/chairman/index.vue"),
    meta: {
      icon: "",
      title: "董事长动态",
      isLink: "",
      isHide: false,
      isH5: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    },
    children: [
      {
        path: "/h5/chairmanDynamic/info",
        name: "chairmanDetail",
        router: "/h5/chairman/detail",
        component: () => import("@/views/h5/chairman/detail.vue"),
        meta: {
          icon: "",
          title: "文章详情",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      }
    ]
  },
  {
    path: "/h5/metting",
    name: "metting",
    router: "/h5/metting/index",
    component: () => import("@/views/h5/metting/index.vue"),
    meta: {
      icon: "",
      title: "会议管理",
      isLink: "",
      isHide: false,
      isH5: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    },
    children: [
      {
        path: "/h5/metting/mettingAdd",
        name: "h5mettingAdd",
        router: "/h5/metting/mettingAdd",
        component: () => import("@/views/h5/metting/mettingAdd.vue"),
        meta: {
          icon: "",
          title: "新建会议",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/metting/mettingRecord",
        name: "h5mettingRecord",
        router: "/h5/metting/mettingRecord",
        component: () => import("@/views/h5/metting/mettingRecord.vue"),
        meta: {
          icon: "",
          title: "会议列表",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/metting/mettingRecordInfo",
        name: "h5mettingRecordInfo",
        router: "/h5/metting/mettingRecordInfo",
        component: () => import("@/views/h5/metting/mettingRecordInfo.vue"),
        meta: {
          icon: "",
          title: "会议列表详情",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      // 0902
      {
        path: "/h5/metting/mettingSchdule",
        name: "h5mettingSchdule",
        router: "/h5/metting/mettingSchedule",
        component: () => import("@/views/h5/metting/mettingSchedule.vue"),
        meta: {
          icon: "",
          title: "会议日程",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/metting/signStaff",
        name: "h5mettingSignStaff",
        router: "/h5/metting/components/signStaff",
        component: () => import("@/views/h5/metting/components/signStaff.vue"),
        meta: {
          icon: "",
          title: "签到人员",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/signMeeting",
        name: "h5signMeeting",
        router: "/h5/metting/components/signMeeting",
        component: () => import("@/views/h5/metting/components/signMeeting.vue"),
        meta: {
          icon: "",
          title: "签到",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/metting/signSuccess",
        name: "h5mettingSignSuccess",
        router: "/h5/metting/components/signSuccess",
        component: () => import("@/views/h5/metting/components/signSuccess.vue"),
        meta: {
          icon: "",
          title: "签到成功",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      }
    ]
  },
  {
    path: "/h5/newsBulletin",
    name: "news",
    router: "/h5/news/index",
    component: () => import("@/views/h5/news/index.vue"),
    meta: {
      icon: "",
      title: "新闻公告",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      KeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    },
    children: [
      {
        path: "/h5/newsBulletin/info",
        name: "newsDetail",
        router: "/h5/news/detail",
        component: () => import("@/views/h5/news/detail.vue"),
        meta: {
          icon: "",
          title: "文章详情",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          KeepAlive: true,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      }
    ]
  },
  {
    path: "/h5/fileMessage",
    name: "fileMessage",
    router: "/h5/file/index",
    component: () => import("@/views/h5/file/index.vue"),
    meta: {
      icon: "",
      title: "文件通知",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    },
    children: [
      {
        path: "/h5/fileMessage/info",
        name: "fileDetail",
        router: "/h5/file/detail",
        component: () => import("@/views/h5/file/detail.vue"),
        meta: {
          icon: "",
          title: "文章详情",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/fileMessage/annexList",
        name: "fileMessageAnnexList",
        router: "/h5/file/annexList",
        component: () => import("@/views/h5/file/annexList.vue"),
        meta: {
          icon: "",
          title: "文件通知附件",
          isLink: "",
          isHide: false,
          isFull: false,
          isH5: true,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/fileMessage/annexInfo",
        name: "fileMessageAnnexInfo",
        router: "/h5/file/annexInfo",
        component: () => import("@/views/h5/file/annexInfo.vue"),
        meta: {
          icon: "",
          title: "文件通知详情",
          isLink: "",
          isHide: false,
          isFull: false,
          isH5: true,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      }
    ]
  },
  {
    path: "/h5/groupInformation",
    name: "h5GroupInformation",
    router: "/h5/group/index",
    component: () => import("@/views/h5/group/index.vue"),
    meta: {
      icon: "",
      title: "集团信息",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      KeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/groupInformation/info",
    name: "groupDetail",
    router: "/h5/group/detail",
    component: () => import("@/views/h5/group/detail.vue"),
    meta: {
      icon: "",
      title: "文章详情",
      isLink: "",
      isH5: true,
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/trends",
    name: "trends",
    router: "/h5/trends/index",
    component: () => import("@/views/h5/trends/index.vue"),
    meta: {
      icon: "",
      title: "出差动态",
      isLink: "",
      isHide: false,
      isH5: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    },
    children: [
      {
        path: "/h5/trends/add",
        name: "trendsAdd",
        router: "/h5/trends/add",
        component: () => import("@/views/h5/trends/add.vue"),
        meta: {
          icon: "",
          title: "出差动态添加",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      }
    ]
  },
  {
    path: "/h5/institutional",
    name: "institutional",
    router: "/h5/institutional/index",
    component: () => import("@/views/h5/institutional/index.vue"),
    meta: {
      icon: "",
      title: "制度管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/institutional/file",
    name: "institutionalFile",
    router: "/h5/institutional/file",
    component: () => import("@/views/h5/institutional/file.vue"),
    meta: {
      icon: "",
      title: "制度管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/institutional/fileInfo",
    name: "institutionalFileInfo",
    router: "/h5/institutional/fileInfo",
    component: () => import("@/views/h5/institutional/fileInfo.vue"),
    meta: {
      icon: "",
      title: "制度管理文件详情",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/institutional/annex",
    name: "institutionalAnnex",
    router: "/h5/institutional/annex",
    component: () => import("@/views/h5/institutional/annex.vue"),
    meta: {
      icon: "",
      title: "制度管理文件附件",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/download",
    name: "download",
    router: "/h5/download/index",
    component: () => import("@/views/h5/download/index.vue"),
    meta: {
      icon: "",
      title: "中天控股APP下载",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/privacy",
    name: "privacy",
    router: "/h5/privacy/index",
    component: () => import("@/views/h5/privacy/index.vue"),
    meta: {
      icon: "",
      title: "隐私协议",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/agreement",
    name: "agreement",
    router: "/h5/agreement/index",
    component: () => import("@/views/h5/agreement/index.vue"),
    meta: {
      icon: "",
      title: "用户协议",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  // {
  //   path: "/h5/sealManagement",
  //   name: "sealManagement",
  //   router: "/h5/sealManagement/index",
  //   component: () => import("@/views/h5/sealManagement/index.vue"),
  //   meta: {
  //     icon: "",
  //     title: "我的用印",
  //     isLink: "",
  //     isHide: false,
  //     isFull: false,
  //     isH5: true,
  //     isAffix: false,
  //     isKeepAlive: true,
  //     isMenu: false,
  //     iconName: "",
  //     currentRouteFile: "h5Router"
  //   }
  // },
  {
    path: "/h5/third/login",
    name: "thirdLogin",
    router: "/h5/third/login",
    component: () => import("@/views/h5/third/login.vue"),
    meta: {
      icon: "",
      title: "扫码登录",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/third/success",
    name: "success",
    router: "/h5/third/success",
    component: () => import("@/views/h5/third/success.vue"),
    meta: {
      icon: "",
      title: "登录成功",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    }
  },
  {
    path: "/h5/order",
    name: "order",
    router: "/h5/order/index",
    component: () => import("@/views/h5/order/index.vue"),
    meta: {
      icon: "",
      title: "我的工单",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    },
    children: [
      {
        path: "/h5/order/orderInfo",
        name: "orderInfo",
        router: "/h5/order/orderInfo",
        component: () => import("@/views/h5/order/orderInfo.vue"),
        meta: {
          icon: "",
          title: "工单详情",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      },
      {
        path: "/h5/order/orderAdd",
        name: "orderAdd",
        router: "/h5/order/orderAdd",
        component: () => import("@/views/h5/order/orderAdd.vue"),
        meta: {
          icon: "",
          title: "提工单",
          isLink: "",
          isHide: false,
          isFull: false,
          isH5: true,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      }
    ]
  },
  {
    path: "/h5/updateCenter",
    name: "updateCenter",
    router: "/h5/updateCenter/index",
    component: () => import("@/views/h5/updateCenter/index.vue"),
    meta: {
      icon: "",
      title: "版本更新",
      isLink: "",
      isHide: false,
      isFull: false,
      isH5: true,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "",
      currentRouteFile: "h5Router"
    },
    children: [
      {
        path: "/h5/updateCenter/updateInfo",
        name: "updateInfo",
        router: "/h5/updateCenter/detail",
        component: () => import("@/views/h5/updateCenter/detail.vue"),
        meta: {
          icon: "",
          title: "更新详情",
          isLink: "",
          isH5: true,
          isHide: false,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "h5Router"
        }
      }
    ]
  }
];
