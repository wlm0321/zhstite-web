/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-11 13:55:37
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-26 15:00:57
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\companyPortalRouter.ts
 *
 */
// import { publicRoutter } from "./publicRouter";
export const companyPortalRouter: Menu.MenuOptions[] = [
  {
    path: "/companyPortal",
    name: "companyPortal",
    router: "/companyPortal/home/index",
    component: () => import("@/views/companyPortal/home/index.vue"),
    meta: {
      icon: "",
      title: "首页",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-a-shouye1",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/chairmanDynamic",
    name: "chairmanDynamic",
    code: "903761",
    router: "/workbench/chairmanDynamic/index",
    component: () => import("@/views/workbench/chairmanDynamic/index.vue"),
    meta: {
      icon: "",
      title: "董事长动态",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-bianzu",
      currentRouteFile: "companyPortalRouter"
    },
    children: [
      {
        path: "/companyPortal/chairmanDynamic/dynamicInfo",
        name: "dynamicInfo",
        router: "/workbench/chairmanDynamic/dynamicInfo",
        component: () => import("@/views/workbench/chairmanDynamic/dynamicInfo.vue"),
        meta: {
          icon: "",
          title: "董事长动态",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/chairmanDynamic/dynamicEdit",
        name: "dynamicEdit",
        router: "/workbench/chairmanDynamic/dynamicEdit",
        component: () => import("@/views/workbench/chairmanDynamic/dynamicEdit.vue"),
        meta: {
          icon: "",
          title: "董事长动态编辑",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          activeMenu: "/companyPortal/chairmanDynamic",
          isMenu: false,
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        },
        children: [
          {
            path: "/companyPortal/chairmanDynamic/dynamicAdd",
            name: "dynamicAdd",
            router: "/workbench/chairmanDynamic/dynamicAdd",
            component: () => import("@/views/workbench/chairmanDynamic/dynamicAdd.vue"),
            meta: {
              icon: "",
              title: "董事长动态新增",
              isLink: "",
              isHide: true,
              isFull: false,
              isAffix: false,
              isKeepAlive: false,
              activeMenu: "/companyPortal/chairmanDynamic",
              isMenu: false,
              iconName: "",
              currentRouteFile: "companyPortalRouter"
            }
          }
        ]
      }
    ]
  },
  {
    path: "/companyPortal/newsBulletin",
    name: "newsBulletin",
    router: "/workbench/newsBulletin/index",
    code: "503305",
    component: () => import("@/views/workbench/newsBulletin/index.vue"),
    meta: {
      icon: "",
      title: "新闻公告",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-fuhao-xinwen-xianxing",
      currentRouteFile: "companyPortalRouter"
    },
    children: [
      {
        path: "/companyPortal/newsBulletin/newsNoticeDetail",
        name: "newsNoticeDetail",
        router: "/workbench/newsBulletin/newsNoticeDetail",
        component: () => import("@/views/workbench/newsBulletin/newsNoticeDetail.vue"),
        meta: {
          icon: "",
          title: "新闻公告",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/newsBulletin",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        // 新闻管理后台
        path: "/companyPortal/newsBulletin/manageBackend",
        name: "manageBackend",
        router: "/workbench/newsBulletin/manageBackend",
        component: () => import("@/views/workbench/newsBulletin/manageBackend.vue"),
        meta: {
          icon: "",
          title: "新闻管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/newsBulletin",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        // 后台添加新闻
        path: "/companyPortal/newsBulletin/addNews",
        name: "addNews",
        router: "/workbench/newsBulletin/addNews",
        component: () => import("@/views/workbench/newsBulletin/addNews.vue"),
        meta: {
          icon: "",
          title: "添加",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/newsBulletin",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        // 审核配置
        path: "/workbench/newsBulletin/auditConfig",
        name: "auditConfig",
        router: "/workbench/newsBulletin/auditConfig",
        component: () => import("@/views/workbench/newsBulletin/auditConfig.vue"),
        meta: {
          icon: "",
          title: "审核配置",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/workbench/newsBulletin",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/companyPortal/fileMessage",
    router: "/workbench/fileMessage/index",
    name: "fileMessage",
    code: "953880",
    component: () => import("@/views/workbench/fileMessage/index.vue"),
    meta: {
      icon: "",
      title: "文件通知",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-wenjian",
      currentRouteFile: "companyPortalRouter"
    },
    children: [
      {
        path: "/companyPortal/fileMessage/fileMessageInfo",
        name: "fileMessageInfo",
        router: "/workbench/fileMessage/fileMessageInfo",
        component: () => import("@/views/workbench/fileMessage/fileMessageInfo.vue"),
        meta: {
          icon: "",
          title: "文件通知",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/companyPortal/fileMessage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/fileMessage/fileMessageEdit",
        name: "fileMessageEdit",
        router: "/workbench/fileMessage/fileMessageEdit",
        component: () => import("@/views/workbench/fileMessage/fileMessageEdit.vue"),
        meta: {
          icon: "",
          title: "文件通知管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/companyPortal/fileMessage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        },
        children: [
          {
            path: "/companyPortal/fileMessage/fileMessageAdd",
            name: "fileMessageAdd",
            router: "/workbench/fileMessage/fileMessageAdd",
            component: () => import("@/views/workbench/fileMessage/fileMessageAdd.vue"),
            meta: {
              icon: "",
              title: "添加",
              isLink: "",
              isHide: true,
              isFull: false,
              isAffix: false,
              isKeepAlive: false,
              isMenu: false,
              iconName: "",
              activeMenu: "/companyPortal/fileMessage",
              currentRouteFile: "companyPortalRouter"
            }
          }
        ]
      }
    ]
  },
  {
    path: "/companyPortal/addressBook",
    name: "addressBook",
    code: "422519",
    router: "/workbench/cooperate/addressBook",
    component: () => import("@/views/workbench/cooperate/addressBook.vue"),
    meta: {
      icon: "",
      title: "通讯录",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-maillist",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/email",
    name: "email",
    router: "/workbench/email/index",
    component: () => import("@/views/workbench/email/index.vue"),
    meta: {
      icon: "",
      title: "站内信",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-youjian",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/scheduleManage",
    name: "scheduleManage",
    router: "/workbench/scheduleManage/index",
    component: () => import("@/views/workbench/scheduleManage/index.vue"),
    meta: {
      icon: "",
      title: "日程管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-a-riliricheng",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/processApproval",
    name: "processApproval",
    router: "/workbench/processApproval/index",
    code: "747083",
    component: () => import("@/views/workbench/processApproval/index.vue"),
    meta: {
      icon: "",
      title: "流程管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-a-shenpi4",
      currentRouteFile: "companyPortalRouter"
    },
    children: [
      {
        path: "/companyPortal/processApproval/configuration",
        name: "configuration",
        router: "/workbench/processApproval/configuration",
        code: "392053",
        component: () => import("@/views/workbench/processApproval/configuration.vue"),
        meta: {
          icon: "",
          title: "图标配置",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/processApproval",
          currentRouteFile: "companyPortalRouter"
        }
      }
    ]
  },
  {
    path: "/companyPortal/trendsInfo",
    name: "trendsInfo",
    router: "/workbench/trendsInfo/index",
    code: "577286",
    component: () => import("@/views/workbench/trendsInfo/index.vue"),
    meta: {
      icon: "",
      title: "出差动态",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-chucha",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/groupInformation",
    name: "groupInformation",
    router: "/workbench/groupInformation/index",
    code: "716741",
    component: () => import("@/views/workbench/groupInformation/index.vue"),
    meta: {
      icon: "",
      title: "集团信息",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-a-xingzhuangjiehe6",
      currentRouteFile: "companyPortalRouter"
    },
    children: [
      {
        path: "/workbench/groupInformation/groupInformationList",
        name: "groupInformationList",
        router: "/workbench/groupInformation/groupInformationList",
        component: () => import("@/views/workbench/groupInformation/groupInformationList.vue"),
        meta: {
          icon: "",
          title: "集团信息",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          activeMenu: "/workbench/groupInformation",
          iconName: "icon-xiaoxi",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/workbench/groupInformation/groupInformationInfo",
        name: "groupInformationInfo",
        router: "/workbench/groupInformation/groupInformationInfo",
        component: () => import("@/views/workbench/groupInformation/groupInformationInfo.vue"),
        meta: {
          icon: "",
          title: "集团信息详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          activeMenu: "/workbench/groupInformation",
          iconName: "icon-xiaoxi",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/workbench/groupInformation/groupInformationEdit",
        name: "groupInformationEdit",
        router: "/workbench/groupInformation/groupInformationEdit",
        component: () => import("@/views/workbench/groupInformation/groupInformationEdit.vue"),
        meta: {
          icon: "",
          title: "集团信息管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/workbench/groupInformation",
          iconName: "icon-xiaoxi",
          currentRouteFile: "companyPortalRouter"
        },
        children: [
          {
            path: "/workbench/groupInformation/groupInformationAdd",
            name: "groupInformationAdd",
            router: "/workbench/groupInformation/groupInformationAdd",
            component: () => import("@/views/workbench/groupInformation/groupInformationAdd.vue"),
            meta: {
              icon: "",
              title: "添加",
              isLink: "",
              isHide: true,
              isFull: false,
              isAffix: false,
              isKeepAlive: false,
              isMenu: false,
              iconName: "",
              activeMenu: "/workbench/groupInformation",
              currentRouteFile: "companyPortalRouter"
            }
          },
          {
            path: "/workbench/groupInformation/auditConfig",
            name: "auditConfig",
            router: "/workbench/groupInformation/auditConfig",
            component: () => import("@/views/workbench/groupInformation/auditConfig.vue"),
            meta: {
              icon: "",
              title: "审核配置",
              isLink: "",
              isHide: true,
              isFull: false,
              isAffix: false,
              isKeepAlive: true,
              isMenu: false,
              iconName: "",
              activeMenu: "/workbench/groupInformation",
              currentRouteFile: "companyPortalRouter"
            }
          }
        ]
      }
    ]
  },
  {
    path: "/companyPortal/manageSystem",
    name: "manageSystem",
    router: "/workbench/manageSystem/index",
    code: "555034",
    component: () => import("@/views/workbench/manageSystem/index.vue"),
    meta: {
      icon: "",
      title: "管理制度",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-a-shenpi4",
      currentRouteFile: "companyPortalRouter",
      activeMenu: "/manageSystem"
    },
    children: [
      // {
      //   // 文件夹详情
      //   path: "/companyPortal/manageSystem/fileInfo",
      //   name: "fileInfo",
      //   router: "/workbench/manageSystem/fileInfo",
      //   component: () => import("@/views/workbench/manageSystem/fileInfo.vue"),
      //   meta: {
      //     icon: "",
      //     title: "文件夹详情",
      //     isLink: "",
      //     isHide: true,
      //     isFull: false,
      //     isAffix: false,
      //     isKeepAlive: true,
      //     isMenu: false,
      //     iconName: "",
      //     activeMenu: "/workbench/manageSystem",
      //     currentRouteFile: "companyPortalRouter"
      //   }
      // },
      {
        // 文件详情
        path: "/companyPortal/manageSystem/fileDetail",
        name: "fileDetail",
        router: "/workbench/manageSystem/fileDetail",
        component: () => import("@/views/workbench/manageSystem/fileDetail.vue"),
        meta: {
          icon: "",
          title: "文件详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/manageSystem",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        // 文件详情
        path: "/companyPortal/manageSystem/pdfView",
        name: "pdfView",
        router: "/workbench/manageSystem/pdfView",
        component: () => import("@/views/workbench/manageSystem/pdfView.vue"),
        meta: {
          icon: "",
          title: "文件详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/manageSystem",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        // 管理后台
        path: "/companyPortal/manageSystem/fileBackend",
        name: "fileBackend",
        router: "/workbench/manageSystem/fileBackend",
        component: () => import("@/views/workbench/manageSystem/fileBackend.vue"),
        meta: {
          icon: "",
          title: "管理制度",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/manageSystem",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        // 管理后台
        path: "/companyPortal/manageSystem/fileAdd",
        name: "fileAdd",
        router: "/workbench/manageSystem/fileAdd",
        component: () => import("@/views/workbench/manageSystem/fileAdd.vue"),
        meta: {
          icon: "",
          title: "管理制度添加",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/manageSystem",
          currentRouteFile: "companyPortalRouter"
        }
      }
    ]
  },
  {
    path: "/companyPortal/docManage",
    router: "/workbench/docManage/index",
    name: "docManage",
    component: () => import("@/views/workbench/docManage/index.vue"),
    meta: {
      icon: "",
      title: "文档管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-wendang",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/knowledge",
    name: "knowledge",
    router: "/workbench/knowledge/index",
    component: () => import("@/views/workbench/knowledge/index.vue"),
    meta: {
      icon: "",
      title: "知识仓库",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-zhishiku",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/metting",
    name: "metting",
    code: "157847",
    router: "/workbench/metting/index",
    component: () => import("@/views/workbench/metting/index.vue"),
    meta: {
      icon: "",
      title: "会议管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-huiyi",
      currentRouteFile: "companyPortalRouter"
    },
    children: [
      {
        path: "/companyPortal/metting/mettingRecord",
        name: "mettingRecord",
        router: "/workbench/metting/mettingRecord",
        component: () => import("@/views/workbench/metting/mettingRecord.vue"),
        meta: {
          icon: "",
          title: "会议列表",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/metting",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/metting/mettingManage",
        name: "mettingManage",
        code: "314452",
        router: "/workbench/metting/mettingManage",
        component: () => import("@/views/workbench/metting/mettingManage.vue"),
        meta: {
          icon: "",
          title: "会议室管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/metting",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/metting/mettingAddress",
        name: "mettingAddress",
        code: "464302",
        router: "/workbench/metting/mettingAddress",
        component: () => import("@/views/workbench/metting/mettingAddress.vue"),
        meta: {
          icon: "",
          title: "地点维护",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/metting",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/metting/mettingDevice",
        name: "mettingDevice",
        code: "145501",
        router: "/workbench/metting/mettingDevice",
        component: () => import("@/views/workbench/metting/mettingDevice.vue"),
        meta: {
          icon: "",
          title: "设备维护",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/metting",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/metting/mettingAdd",
        name: "mettingAdd",
        router: "/workbench/metting/mettingAdd",
        component: () => import("@/views/workbench/metting/mettingAdd.vue"),
        meta: {
          icon: "",
          title: "新建会议",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/metting",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/metting/mettingHistory",
        name: "mettingHistory",
        router: "/workbench/metting/mettingHistory",
        component: () => import("@/views/workbench/metting/mettingHistory.vue"),
        meta: {
          icon: "",
          title: "历史会议",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/metting",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/metting/mettingRecordInfo",
        name: "mettingRecordInfo",
        router: "/workbench/metting/mettingRecordInfo",
        component: () => import("@/views/workbench/metting/mettingRecordInfo.vue"),
        meta: {
          icon: "",
          title: "会议详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/companyPortal/metting",
          currentRouteFile: "companyPortalRouter"
        }
      }
    ]
  },
  {
    path: "/companyPortal/sealManagement",
    name: "sealManagement",
    router: "/workbench/sealManagement/index",
    component: () => import("@/views/workbench/sealManagement/index.vue"),
    meta: {
      icon: "",
      title: "用印管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-jishuguanli",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/useCarManage",
    name: "useCarManage",
    code: "328024",
    component: () => import("@/views/workbench/useCarManage/index.vue"),
    meta: {
      icon: "",
      title: "车辆管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-che",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/materialManage",
    name: "materialManage",
    router: "/workbench/materialManage/index",
    component: () => import("@/views/workbench/materialManage/index.vue"),
    meta: {
      icon: "",
      title: "行政物资",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-a-riliricheng",
      currentRouteFile: "companyPortalRouter"
    },
    children: [
      {
        path: "/companyPortal/materialManage/warehouse",
        name: "warehouse",
        router: "/workbench/materialManage/warehouse",
        component: () => import("@/views/workbench/materialManage/warehouse.vue"),
        meta: {
          icon: "",
          title: "入库",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          activeMenu: "/companyPortal/materialManage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/materialManage/outbound",
        name: "outbound",
        router: "/workbench/materialManage/outbound",
        component: () => import("@/views/workbench/materialManage/outbound.vue"),
        meta: {
          icon: "",
          title: "出库",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          activeMenu: "/companyPortal/materialManage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/materialManage/inventory",
        name: "inventory",
        router: "/workbench/materialManage/inventory",
        component: () => import("@/views/workbench/materialManage/inventory.vue"),
        meta: {
          icon: "",
          title: "库存",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/companyPortal/materialManage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/materialManage/commodityManage",
        name: "commodityManage",
        router: "/workbench/materialManage/commodityManage",
        component: () => import("@/views/workbench/materialManage/commodityManage.vue"),
        meta: {
          icon: "",
          title: "商品管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/companyPortal/materialManage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/materialManage/supplierManage",
        name: "supplierManage",
        router: "/workbench/materialManage/supplierManage",
        component: () => import("@/views/workbench/materialManage/supplierManage.vue"),
        meta: {
          icon: "",
          title: "供应商管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/companyPortal/materialManage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      },
      {
        path: "/companyPortal/materialManage/warehouseManage",
        name: "warehouseManage",
        router: "/workbench/materialManage/warehouseManage",
        component: () => import("@/views/workbench/materialManage/warehouseManage.vue"),
        meta: {
          icon: "",
          title: "仓库管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/companyPortal/materialManage",
          iconName: "",
          currentRouteFile: "companyPortalRouter"
        }
      }
    ]
  },
  {
    path: "/companyPortal/personnelManage",
    name: "personnelManage",
    router: "/workbench/personnelManage/index",
    component: () => import("@/views/workbench/personnelManage/index.vue"),
    meta: {
      icon: "",
      title: "人事管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-a-xingzhuangjiehe3",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/serviceCenter",
    name: "serviceCenter",
    router: "/workbench/serviceCenter/index",
    component: () => import("@/views/workbench/serviceCenter/index.vue"),
    meta: {
      icon: "",
      title: "业务中心",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-a-xingzhuangjiehe7",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  },
  {
    path: "/companyPortal/technology",
    name: "technology",
    router: "/workbench/technology/index",
    component: () => import("@/views/workbench/technology/index.vue"),
    meta: {
      icon: "",
      title: "技术管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-jishuguanli",
      currentRouteFile: "companyPortalRouter"
    },
    children: []
  }
];
