import request from "@/utils/request";

// 首页管理制度
export function h5ManagementSystemHomePage(data: any) {
  return request({
    url: "/api/document/organize/h5/managementSystem/homePage",
    method: "POST",
    noLoading: true,
    data
  });
}
// 首页管理制度列表
export function h5ManagementSystemHomePageList(data: any) {
  return request({
    url: "/api/document/organize/h5/managementSystem/homePage/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 首页管理制度文件夹列表
export function h5managementSystemCatalogList(data: any) {
  return request({
    url: "/api/document/organize/h5/managementSystemCatalog/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 首页管理制度详情
export function h5ManagementSystemHomePageInfo(data: any) {
  return request({
    url: "/api/document/organize/h5/managementSystem/homePage/info",
    method: "POST",
    noLoading: true,
    data
  });
}
// 首页管理制度搜索列表
export function h5ManagementSystemHomePageSearchList(data: any) {
  return request({
    url: "/api/document/organize/h5/managementSystem/homePage/search/list",
    method: "POST",
    noLoading: true,
    data
  });
}
