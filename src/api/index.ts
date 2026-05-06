/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-14 16:44:42
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-18 11:42:18
 * @Description:
 * @FilePath: \ztportal-web\src\api\index.ts
 *
 */
import request from "@/utils/request";

import * as workbench from "./LayoutClassic/workbench/index"; // 主数据接口
// // 数据字典-查询 公共api
// export const getDicts = (dictType: any) => {
//   return request({ url: `/system/dict/data/type/${dictType}`, method: "GET" });
// };

// 获取阿里云上传token
export const aliyunToken = () => {
  return request({ url: `/api/home/common/oss/token`, method: "POST", noLoading: true });
};
// 门户详情
export const myPortalInfo = (data: any) => {
  return request({ url: "/api/home/organize/web/index/myPortalInfo", method: "POST", data, noLoading: true });
};
// 组织树（所有）
export const organizeTree = () => {
  return request({ url: "/api/home/common/organizeTree", method: "POST" });
};
// 组织树 一级一级查
export const organizeTreeList = (data: any) => {
  return request({ url: "/api/home/common/organizeList", method: "POST", data, noLoading: true });
};
//有权限的组织树
export const myScopeTree = (data: any) => {
  return request({ url: "/api/home/common/myScopeTree", method: "POST", data, noLoading: true });
};
//我所在门户列表（不包含集团）
export const myPortalOrganizes = () => {
  return request({ url: "/api/home/common/myPortalOrganizes", method: "POST", noLoading: true });
};
//我有权限的门户列表（不包含集团）
export const myScopePortalOrganizes = (data: any) => {
  return request({ url: "/api/home/common/myScopePortalOrganizes", method: "POST", data, noLoading: true });
};
// 首页新闻公告轮播列表
export const rotationList = (data: any) => {
  return request({ url: "/api/news/organize/web/newsNotice/homePage/rotation/list", method: "POST", noLoading: true, data });
};
// 枚举列表
export function enumsList(data: any) {
  return request({
    url: "/api/home/common/enums",
    method: "POST",
    data,
    noLoading: true
  });
}
// 应用列表
export function customAppList() {
  return request({
    url: "/api/home/organize/web/portal/appList",
    method: "POST",
    noLoading: true
  });
}
// // 应用编辑
// export function customAppEdit(data: any) {
//   return request({
//     url: "/api/home/organizd/web/customApp/edit",
//     method: "POST",
//     data,
//     noLoading: true
//   });
// }
// 门户编辑
export function portalEdit(data: any) {
  return request({
    url: "/api/home/organize/web/portal/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
// 地区树
export function areaTree() {
  return request({
    url: "/api/home/common/areaTree",
    method: "POST",
    noLoading: true
  });
}
export function download(data: any) {
  return request({
    url: "/api/document/common/attach/download",
    method: "POST",
    data,
    noLoading: true
  });
}
export default {
  aliyunToken,
  myPortalInfo,
  organizeTree,
  organizeTreeList,
  ...workbench.default
};
