/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-13 15:03:59
 * @Description:
 * @FilePath: \ztportal-web\src\store\interface\index.ts
 *
 */

export type LayoutType = "vertical" | "classic" | "transverse" | "columns";

export type AssemblySizeType = "large" | "default" | "small";

export type LanguageType = "zh" | "en" | null;

export type LoginOption = "account" | "qrCode" | "forgetPassword" | "resetPassword" | "resetSuccess";

export type HeaderComp = "select";
// 后台配置 门户配置
export type NavTitleType = "configurationSystem" | "portalSystem" | "workbenchConfiguration" | "workOrderSystem" | "helpSystem";

export type DefaultRouterType =
  | "groupHome"
  | "configurationSystem"
  | "workbenchSystem"
  | "workbench"
  | "companyPortal"
  | "information"
  | "message"
  | "workbenchConfiguration"
  | "workOrderRouter"
  | "helpRouter";
/* GlobalState */
export interface GlobalState {
  layout: LayoutType;
  assemblySize: AssemblySizeType;
  language: LanguageType;
  maximize: boolean;
  primary: string;
  textPrimay: string;
  isDark: boolean;
  isGrey: boolean;
  isWeak: boolean;
  asideInverted: boolean;
  isCollapse: boolean;
  breadcrumb: boolean;
  breadcrumbIcon: boolean;
  tabs: boolean;
  tabsIcon: boolean;
  footer: boolean;
  loginOption: LoginOption;
  headerComp: HeaderComp;
  navTitle?: NavTitleType;
  defaultRouter: DefaultRouterType;
  headerBkColor: string;
  globalColor?: string;
  headerSelectInfo: HeaderSelectInfo | {};
  selectOrganizeId: null | number;
  selectVlaue: string;
  selectList: any[];
  toNextPath: string;
  isMainShow: boolean;
  hasRouter: boolean;
  fromPath: string;
}

/* UserState */
export interface UserState {
  token: string;
  name: string;
  nickName: string;
  areaCode: string;
  landLine: string;
  userPhone: string;
  userId: null;
  userInfo: Partial<UserInfoProps>;
  readNum: number;
  inboxUnReadNumber: number;
  newsBulletinType: number;
  carriageType: number; // 车辆管理页面type
  carManageType: number; // 车务管理页面type
  flowType: number;
  annexPostData: Partial<annexPostDataProps>;
  showType: number;
  // newInforVal: number | string;
}
/* userInfo */
export interface UserInfoProps {
  name?: string;
  avatar: string | null;
  companyName: string;
  portalName: string;
  portalId: number;
  accessCodes: Array<string>;
  id: number;
  organizeName?: string;
  phone: string;
  postName: string;
  staffId?: string;
  token: string;
  organizeId: number;
  userId: number;
  companyId: number;
  lastLoginTime: number;
  type?: number;
  areaCode?: number;
  landLine?: number;
}
export interface HeaderSelectInfo {
  name: string;
  staffId: number | undefined;
  organizeId: number | undefined;
  defaultPortal: number;
  portalType: number;
  // newInforVal: number | string;
}
/* tabsMenuProps */
export interface TabsMenuProps {
  icon?: string;
  title: string;
  path?: string;
  name: string;
  close: boolean;
  route?: string;
  code: string | boolean;
}
export interface systemProps {
  organizationValue: string;
  peopleAttendanceValue: string;
  operationValue: string;
  useCarManage: string; // 0912 车辆管理-车务管理
}
/* TabsState */
export interface TabsState {
  tabsMenuList: TabsMenuProps[];
  system: systemProps;
}

/* AuthState */
export interface AuthState {
  routeName: string;
  flag: boolean;
  authButtonList: {
    [key: string]: string[];
  };
  authMenuList: Menu.MenuOptions[];
}

/* KeepAliveState */
export interface KeepAliveState {
  keepAliveName: string[];
}
export interface annexPostDataProps {
  fileName: string;
  fileUrl: string;
  type: number;
}
