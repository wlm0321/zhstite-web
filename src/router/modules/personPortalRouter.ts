/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-11 09:50:27
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\personPortalRouter.ts
 *
 */
// import { publicRoutter } from "./publicRouter";
export const workbenchRouter: Menu.MenuOptions[] = [
  {
    path: "/workbench",
    name: "workbench",
    router: "/workbench/commission/index",
    component: () => import("@/views/workbench/commission/index.vue"),
    meta: {
      icon: "",
      title: "门户首页",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-shouye",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        path: "/workbench/agencyCenter",
        name: "agencyCenter",
        router: "/workbench/commission/agencyCenter/index",
        component: () => import("@/views/workbench/commission/agencyCenter/index.vue"),
        meta: {
          icon: "",
          title: "待办",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/chairmanDynamic",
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
      iconName: "icon-wode",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        path: "/workbench/chairmanDynamic/dynamicInfo",
        name: "dynamicInfo",
        router: "/workbench/chairmanDynamic/dynamicInfo",
        component: () => import("@/views/workbench/chairmanDynamic/dynamicInfo.vue"),
        meta: {
          icon: "",
          title: "董事长动态详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          activeMenu: "/workbench/chairmanDynamic",
          isMenu: false,
          iconName: "",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/chairmanDynamic/dynamicEdit",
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
          isMenu: false,
          activeMenu: "/workbench/chairmanDynamic",
          iconName: "",
          currentRouteFile: "personPortalRouter"
        },
        children: [
          {
            path: "/workbench/chairmanDynamic/dynamicAdd",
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
              isMenu: false,
              iconName: "",
              activeMenu: "/workbench/chairmanDynamic",
              currentRouteFile: "personPortalRouter"
            }
          }
        ]
      }
    ]
  },
  {
    path: "/workbench/newsBulletin",
    name: "newsBulletin",
    code: "503305",
    router: "/workbench/newsBulletin/index",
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
      iconName: "icon-xinwen",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        // 新闻详情
        path: "/workbench/newsBulletin/newsNoticeDetail",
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
          activeMenu: "/workbench/newsBulletin",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 新闻管理后台
        path: "/workbench/newsBulletin/manageBackend",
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
          activeMenu: "/workbench/newsBulletin",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 后台添加新闻
        path: "/workbench/newsBulletin/addNews",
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
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/newsBulletin",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 审核配置
        path: "/workbench/newsBulletin/newsAuditConfig",
        name: "newsAuditConfig",
        code: "258613",
        router: "/workbench/newsBulletin/newsAuditConfig",
        component: () => import("@/views/workbench/newsBulletin/newsAuditConfig.vue"),
        meta: {
          icon: "",
          title: "添加",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          activeMenu: "/workbench/newsBulletin",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/fileMessage",
    name: "fileMessage",
    code: "953880",
    router: "/workbench/fileMessage/index",
    component: () => import("@/views/workbench/fileMessage/index.vue"),
    meta: {
      icon: "",
      title: "文件通知",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-gongwen",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        path: "/workbench/fileMessage/fileMessageInfo",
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
          activeMenu: "/workbench/fileMessage",
          iconName: "",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/fileMessage/fileMessageEdit",
        name: "fileMessageEdit",
        router: "/workbench/fileMessage/fileMessageEdit",
        component: () => import("@/views/workbench/fileMessage/fileMessageEdit.vue"),
        meta: {
          icon: "",
          title: "文件通知",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/workbench/fileMessage",
          iconName: "",
          currentRouteFile: "personPortalRouter"
        },
        children: [
          {
            path: "/workbench/fileMessage/fileMessageAdd",
            name: "fileMessageAdd",
            router: "/workbench/fileMessage/fileMessageAdd",
            component: () => import("@/views/workbench/fileMessage/fileMessageAdd.vue"),
            meta: {
              icon: "",
              title: "文件通知",
              isLink: "",
              isHide: true,
              isFull: false,
              isAffix: false,
              isKeepAlive: false,
              isMenu: false,
              iconName: "",
              activeMenu: "/workbench/fileMessage",
              currentRouteFile: "personPortalRouter"
            }
          }
        ]
      }
    ]
  },
  {
    path: "/workbench/processApproval",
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
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-pishi",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        path: "/workbench/processApproval/configuration",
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
          activeMenu: "/workbench/processApproval",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/trendsInfo",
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
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-pinglun",
      currentRouteFile: "personPortalRouter"
    },
    children: []
  },
  {
    path: "/workbench/groupInformation",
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
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-xiaoxi",
      currentRouteFile: "personPortalRouter"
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
          currentRouteFile: "personPortalRouter"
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
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/groupInformation/groupInformationEdit",
        name: "groupInformationEdit",
        router: "/workbench/groupInformation/groupInformationEdit",
        component: () => import("@/views/workbench/groupInformation/groupInformationEdit.vue"),
        meta: {
          icon: "",
          title: "集团信息",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          activeMenu: "/workbench/groupInformation",
          iconName: "",
          currentRouteFile: "personPortalRouter"
        },
        children: [
          {
            path: "/workbench/groupInformation/groupInformationAdd",
            name: "groupInformationAdd",
            router: "/workbench/groupInformation/groupInformationAdd",
            component: () => import("@/views/workbench/groupInformation/groupInformationAdd.vue"),
            meta: {
              icon: "",
              title: "文件通知",
              isLink: "",
              isHide: true,
              isFull: false,
              isAffix: false,
              isKeepAlive: false,
              isMenu: false,
              iconName: "",
              activeMenu: "/workbench/groupInformation",
              currentRouteFile: "personPortalRouter"
            }
          },
          {
            path: "/workbench/groupInformation/auditConfig",
            name: "auditConfig",
            router: "/workbench/groupInformation/auditConfig",
            component: () => import("@/views/workbench/groupInformation/auditConfig.vue"),
            meta: {
              icon: "",
              title: "文件通知",
              isLink: "",
              isHide: true,
              isFull: false,
              isAffix: false,
              isKeepAlive: true,
              isMenu: false,
              iconName: "",
              activeMenu: "/workbench/groupInformation",
              currentRouteFile: "personPortalRouter"
            }
          }
        ]
      }
    ]
  },
  {
    path: "/workbench/manageSystem",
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
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-xiangmujingliguanli_renyuanguanli",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      // {
      //   // 文件夹详情
      //   path: "/workbench/manageSystem/fileInfo",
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
      //     currentRouteFile: "personPortalRouter"
      //   }
      // },
      {
        // 文件详情
        path: "/workbench/manageSystem/fileDetail",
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
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 附件详情
        path: "/workbench/manageSystem/pdfView",
        name: "pdfView",
        router: "/workbench/manageSystem/pdfView",
        component: () => import("@/views/workbench/manageSystem/pdfView.vue"),
        meta: {
          icon: "",
          title: "附件详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/manageSystem",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 管理后台
        path: "/workbench/manageSystem/fileBackend",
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
          activeMenu: "/workbench/manageSystem",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 管理制度添加
        path: "/workbench/manageSystem/fileAdd",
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
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/manageSystem",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 评论管理
        path: "/workbench/manageSystem/commentManage",
        name: "commentManage",
        router: "/workbench/manageSystem/commentManage",
        component: () => import("@/views/workbench/manageSystem/commentManage.vue"),
        meta: {
          icon: "",
          title: "评论管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          // activeMenu: "/workbench/manageSystem",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/peopleAttendance",
    name: "peopleAttendance",
    code: "996450",
    router: "/workbench/peopleAttendance/index",
    component: () => import("@/views/workbench/peopleAttendance/index.vue"),
    meta: {
      icon: "",
      title: "员工考勤",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-kaoqin",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        path: "/workbench/peopleAttendance/groupManageAdd",
        name: "groupManageAdd",
        router: "/workbench/peopleAttendance/groupManageAdd",
        code: "567040",
        component: () => import("@/views/workbench/peopleAttendance/groupManageAdd.vue"),
        meta: {
          icon: "",
          title: "新增考勤组",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/peopleAttendance",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/peopleAttendance/classesManageAdd",
        name: "classesManageAdd",
        router: "/workbench/peopleAttendance/classesManageAdd",
        code: "033819",
        component: () => import("@/views/workbench/peopleAttendance/classesManageAdd.vue"),
        meta: {
          icon: "",
          title: "班次新增",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/peopleAttendance",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/metting",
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
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        path: "/workbench/metting/mettingRecord",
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
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/metting/mettingManage",
        name: "mettingManage",
        router: "/workbench/metting/mettingManage",
        code: "314452",
        component: () => import("@/views/workbench/metting/mettingManage.vue"),
        meta: {
          icon: "",
          title: "会议室管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/metting/schedule",
        name: "schedule",
        router: "/workbench/metting/schedule",
        code: "705694",
        component: () => import("@/views/workbench/metting/schedule.vue"),
        meta: {
          icon: "",
          title: "会议日程",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/metting/mettingAddress",
        name: "mettingAddress",
        router: "/workbench/metting/mettingAddress",
        code: "464302",
        component: () => import("@/views/workbench/metting/mettingAddress.vue"),
        meta: {
          icon: "",
          title: "地点维护",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/metting/mettingDevice",
        name: "mettingDevice",
        router: "/workbench/metting/mettingDevice",
        code: "145501",
        component: () => import("@/views/workbench/metting/mettingDevice.vue"),
        meta: {
          icon: "",
          title: "设备维护",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/metting/mettingAdd",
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
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/metting/mettingHistory",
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
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/metting/mettingRecordInfo",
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
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/metting",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/companyPortal/sealManagement",
    name: "mySeal",
    code: "832522",
    router: "/workbench/sealManagement/index",
    component: () => import("@/views/workbench/sealManagement/index.vue"),
    meta: {
      icon: "",
      title: "用印管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-yinzhang1",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        path: "/companyPortal/sealManagement/list",
        name: "sealManagement",
        router: "/workbench/sealManagement/mySeal",
        component: () => import("@/views/workbench/sealManagement/mySeal.vue"),
        meta: {
          icon: "",
          title: "印章管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: " ",
          activeMenu: "/companyPortal/sealManagement",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/companyPortal/sealManagement/categoryMange",
        name: "categoryMange",
        router: "/workbench/sealManagement/components/categoryMange",
        component: () => import("@/views/workbench/sealManagement/components/categoryMange.vue"),
        meta: {
          icon: "",
          title: "类别维护",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: " ",
          activeMenu: "/companyPortal/sealManagement",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/companyPortal/sealManagement/locationMange",
        name: "locationMange",
        router: "/workbench/sealManagement/components/locationMange",
        component: () => import("@/views/workbench/sealManagement/components/locationMange.vue"),
        meta: {
          icon: "",
          title: "位置维护",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          activeMenu: "/companyPortal/sealManagement",
          isKeepAlive: true,
          isMenu: false,
          iconName: " ",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/docManage",
    name: "docManage",
    router: "/workbench/docManage/index",
    code: "230417",
    component: () => import("@/views/workbench/docManage/index.vue"),
    meta: {
      icon: "",
      title: "文档管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-fujian",
      currentRouteFile: "personPortalRouter"
    },
    children: []
  },
  {
    path: "/workbench/addressBook",
    name: "addressBook",
    code: "422519",
    router: "/workbench/cooperate/addressBook",
    component: () => import("@/views/workbench/cooperate/addressBook.vue"),
    meta: {
      icon: "",
      title: "通讯录",
      isLink: "",
      isHide: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-maillist",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        // 管理后台
        path: "/workbench/addressBook/management",
        name: "addressBookManagement",
        router: "/workbench/cooperate/management",
        component: () => import("@/views/workbench/cooperate/management.vue"),
        meta: {
          icon: "",
          title: "通讯录管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/addressBook",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/mailingAddress",
    name: "mailingAddress",
    code: "029335",
    router: "/workbench/cooperate/mailingAddress",
    component: () => import("@/views/workbench/cooperate/mailingAddress.vue"),
    meta: {
      icon: "",
      title: "通讯录地址",
      isLink: "",
      isHide: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-maillist",
      currentRouteFile: "personPortalRouter"
    }
  },
  {
    path: "/workbench/email",
    name: "email",
    router: "/workbench/email/index",
    component: () => import("@/views/workbench/email/index.vue"),
    meta: {
      icon: "",
      title: "站内信",
      isLink: "",
      isHide: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-youjian",
      currentRouteFile: "personPortalRouter"
    },
    children: []
  },
  {
    path: "/workbench/scheduleManage",
    name: "scheduleManage",
    router: "/workbench/scheduleManage/index",
    component: () => import("@/views/workbench/scheduleManage/index.vue"),
    meta: {
      icon: "",
      title: "日程管理",
      isLink: "",
      isHide: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: false,
      isMenu: false,
      iconName: "icon-a-riliricheng",
      currentRouteFile: "personPortalRouter"
    },
    children: []
  },

  {
    path: "/workbench/knowledge",
    name: "knowledge",
    router: "/workbench/knowledge/index",
    component: () => import("@/views/workbench/knowledge/index.vue"),
    meta: {
      icon: "",
      title: "知识仓库",
      isLink: "",
      isHide: true,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-biaoji",
      currentRouteFile: "personPortalRouter"
    },
    children: []
  },
  {
    path: "/workbench/useCarManage",
    name: "useCarManage",
    code: "328025",
    router: "/workbench/useCarManage/index",
    component: () => import("@/views/workbench/useCarManage/index.vue"),
    meta: {
      icon: "",
      title: "车辆管理",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-yongche",
      currentRouteFile: "personPortalRouter"
    },
    children: [
      {
        // 车辆总览
        path: "/workbench/useCarManage/carOverview",
        name: "carOverview",
        router: "/workbench/useCarManage/carOverview",
        component: () => import("@/views/workbench/useCarManage/carOverview.vue"),
        meta: {
          icon: "",
          title: "车辆总览",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        },
        children: []
      },
      {
        path: "/workbench/useCarManage/carManage",
        name: "carManage",
        router: "/workbench/useCarManage/carManage",
        component: () => import("@/views/workbench/useCarManage/carManage.vue"),
        meta: {
          icon: "",
          title: "车务管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/useCarManage/reportInfo",
        name: "reportInfo",
        router: "/workbench/useCarManage/reportInfo",
        component: () => import("@/views/workbench/useCarManage/reportInfo.vue"),
        meta: {
          icon: "",
          title: "上报信息",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/useCarManage/vehicleManage",
        name: "vehicleManage",
        router: "/workbench/useCarManage/vehicleManage",
        component: () => import("@/views/workbench/useCarManage/vehicleManage.vue"),
        meta: {
          icon: "",
          title: "车务管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/useCarManage/vehicleVerification",
        name: "vehicleVerification",
        router: "/workbench/useCarManage/vehicleVerification",
        component: () => import("@/views/workbench/useCarManage/vehicleVerification.vue"),
        meta: {
          icon: "",
          title: "出车核销",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/useCarManage/vehicleInfo",
        name: "vehicleInfo",
        router: "/workbench/useCarManage/vehicleInfo",
        component: () => import("@/views/workbench/useCarManage/vehicleInfo.vue"),
        meta: {
          icon: "",
          title: "车务详情",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/useCarManage/approvalConfig",
        name: "approvalConfig",
        router: "/workbench/useCarManage/approvalConfig",
        component: () => import("@/views/workbench/useCarManage/approvalConfig.vue"),
        meta: {
          icon: "",
          title: "审批配置",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        path: "/workbench/useCarManage/dispatchCarManage",
        name: "dispatchCarManage",
        router: "/workbench/useCarManage/dispatchCarManage",
        component: () => import("@/views/workbench/useCarManage/dispatchCarManage.vue"),
        meta: {
          icon: "",
          title: "派车中心",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 车辆管理
        path: "/workbench/useCarManage/carriageManagement",
        name: "carriageManagement",
        router: "/workbench/useCarManage/carriageManagement",
        component: () => import("@/views/workbench/useCarManage/carriageManagement.vue"),
        meta: {
          icon: "",
          title: "车辆管理",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 维修保养-添加
        path: "/workbench/useCarManage/maintenanceAdd",
        name: "maintenanceAdd",
        router: "/workbench/useCarManage/maintenanceAdd",
        component: () => import("@/views/workbench/useCarManage/maintenanceAdd.vue"),
        meta: {
          icon: "",
          title: "维修保养",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 其他申请-添加
        path: "/workbench/useCarManage/otherApplicationsAdd",
        name: "otherApplicationsAdd",
        router: "/workbench/useCarManage/otherApplicationsAdd",
        component: () => import("@/views/workbench/useCarManage/otherApplicationsAdd.vue"),
        meta: {
          icon: "",
          title: "其他申请",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 维修保养-申请审核
        path: "/workbench/useCarManage/maintenanceCheck",
        name: "maintenanceCheck",
        router: "/workbench/useCarManage/maintenanceCheck",
        component: () => import("@/views/workbench/useCarManage/maintenanceCheck.vue"),
        meta: {
          icon: "",
          title: "申请审核",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 加油申请-新增
        path: "/workbench/useCarManage/refuelingAdd",
        name: "refuelingAdd",
        router: "/workbench/useCarManage/refuelingAdd",
        component: () => import("@/views/workbench/useCarManage/refuelingAdd.vue"),
        meta: {
          icon: "",
          title: "申请审核",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 加油申请-详情
        path: "/workbench/useCarManage/refuelingDetail",
        name: "refuelingDetail",
        router: "/workbench/useCarManage/refuelingDetail",
        component: () => import("@/views/workbench/useCarManage/refuelingDetail.vue"),
        meta: {
          icon: "",
          title: "申请审核",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: true,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      },
      {
        // 保险记录-添加、详情
        path: "/workbench/useCarManage/insuranceInfo",
        name: "insuranceInfo",
        router: "/workbench/useCarManage/insuranceInfo",
        component: () => import("@/views/workbench/useCarManage/insuranceInfo.vue"),
        meta: {
          icon: "",
          title: "保险信息",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/workbench/useCarManage",
          currentRouteFile: "personPortalRouter"
        }
      }
    ]
  },
  {
    path: "/workbench/materialManage",
    name: "materialManage",
    router: "/workbench/materialManage/index",
    code: "304282",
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
      iconName: "icon-shiwu",
      currentRouteFile: "personPortalRouter"
    },
    children: []
  },
  {
    path: "/workbench/serviceCenter",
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
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-yewu",
      currentRouteFile: "personPortalRouter"
    },
    children: []
  }
];
