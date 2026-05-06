/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-29 16:05:18
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-03-19 19:06:02
 * @Description:
 * @FilePath: \ztportal-web\src\router\modules\systemRouter.ts
 *
 */
// imponMountedort { RouteRecordRaw } from "vue-router";
/**
 * systemRouter (后台管理路由)
 */
export const systemRouter: Menu.MenuOptions[] = [
  // {
  //   path: "/system",
  //   name: "system",
  //   router: "/system/loginSystem/index",
  //   code: "104958",
  //   component: () => import("@/views/system/loginSystem/index.vue"),
  //   meta: {
  //     icon: "",
  //     title: "门户配置",
  //     isLink: "",
  //     isHide: false,
  //     isFull: false,
  //     isAffix: false,
  //     isKeepAlive: true,
  //     isMenu: false,
  //     iconName: "icon-a-zonghemenhu-gerenmenhu1",
  //     currentRouteFile: "configurationSystem"
  //   },
  //   children: []
  // },
  {
    path: "/organizationFrame",
    name: "organizationFrame",
    code: "861668",
    router: "/system/organizationFrame/index",
    component: () => import("@/views/system/organizationFrame/index.vue"),
    meta: {
      icon: "",
      title: "组织架构",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-tongxunlu",
      currentRouteFile: "configurationSystem"
    },
    children: [
      {
        path: "/organizationFrame/addFrameWork",
        name: "addFrameWork",
        router: "/system/organizationFrame/components/addFrameWork",
        component: () => import("@/views/system/organizationFrame/components/addFrameWork.vue"),
        meta: {
          icon: "",
          title: "添加单位",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/editFrameWork",
        name: "editFrameWork",
        router: "/system/organizationFrame/components/addFrameWork",
        component: () => import("@/views/system/organizationFrame/components/addFrameWork.vue"),
        meta: {
          icon: "",
          title: "编辑单位",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/addStation",
        name: "addStation",
        router: "/system/organizationFrame/components/addStation",
        component: () => import("@/views/system/organizationFrame/components/addStation.vue"),
        meta: {
          icon: "",
          title: "新增岗位",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/editStation",
        name: "editStation",
        router: "/system/organizationFrame/components/addStation",
        component: () => import("@/views/system/organizationFrame/components/addStation.vue"),
        meta: {
          icon: "",
          title: "编辑岗位",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/addStaff",
        name: "addStaff",
        router: "/system/organizationFrame/components/addStaff",
        component: () => import("@/views/system/organizationFrame/components/addStaff.vue"),
        meta: {
          icon: "",
          title: "添加人员",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/editStaff",
        name: "editStaff",
        router: "/system/organizationFrame/components/addStaff",
        component: () => import("@/views/system/organizationFrame/components/addStaff.vue"),
        meta: {
          icon: "",
          title: "编辑人员",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/addRoleManage",
        name: "addRoleManage",
        router: "/system/organizationFrame/components/addRoleManage",
        component: () => import("@/views/system/organizationFrame/components/addRoleManage.vue"),
        meta: {
          icon: "",
          title: "添加角色",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/editRoleManage",
        name: "editRoleManage",
        router: "/system/organizationFrame/components/addRoleManage",
        component: () => import("@/views/system/organizationFrame/components/addRoleManage.vue"),
        meta: {
          icon: "",
          title: "编辑角色",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/organizationFrame/configRoleManage",
        name: "configRoleManage",
        router: "/system/organizationFrame/components/configRoleManage",
        component: () => import("@/views/system/organizationFrame/components/configRoleManage.vue"),
        meta: {
          icon: "",
          title: "权限配置",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/organizationFrame",
          currentRouteFile: "configurationSystem"
        }
      }
    ]
  },
  {
    path: "/operation",
    name: "operation",
    code: "036583",
    router: "/system/operation/index",
    component: () => import("@/views/system/operation/index.vue"),
    meta: {
      icon: "",
      title: "运营中心",
      isLink: "",
      isHide: false,
      isFull: false,
      isAffix: false,
      isKeepAlive: true,
      isMenu: false,
      iconName: "icon-shuju",
      currentRouteFile: "configurationSystem"
    },
    children: [
      {
        path: "/operation/addCarousle",
        name: "addCarousle",
        router: "/system/operation/components/addCarousle",
        component: () => import("@/views/system/operation/components/addCarousle.vue"),
        meta: {
          icon: "",
          title: "添加轮播",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/operation",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/operation/editCarousle",
        name: "editCarousle",
        router: "/system/operation/components/addCarousle",
        component: () => import("@/views/system/operation/components/addCarousle.vue"),
        meta: {
          icon: "",
          title: "编辑轮播",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/operation",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/operation/addTagLine",
        name: "addTagLine",
        router: "/system/operation/components/addTagLine",
        component: () => import("@/views/system/operation/components/addTagLine.vue"),
        meta: {
          icon: "",
          title: "添加宣传语",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/operation",
          currentRouteFile: "configurationSystem"
        }
      },
      {
        path: "/operation/editTagLine",
        name: "editCarousle",
        router: "/system/operation/components/addTagLine",
        component: () => import("@/views/system/operation/components/addTagLine.vue"),
        meta: {
          icon: "",
          title: "编辑宣传语",
          isLink: "",
          isHide: true,
          isFull: false,
          isAffix: false,
          isKeepAlive: false,
          isMenu: false,
          iconName: "",
          activeMenu: "/operation",
          currentRouteFile: "configurationSystem"
        }
      }
    ]
  }
];
