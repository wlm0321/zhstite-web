import request from "@/utils/request";

// 管理制度目录
//#region
// 管理制度目录列表
export function managementSystemCatalogList(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/list",
    method: "POST",
    data
  });
}
// 管理制度一级目录列表
export function managementSystemCatalogRootList() {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/rootList",
    method: "POST",
    noLoading: true
  });
}
// 管理制度后台一级目录列表
export function managementSystemCatalogMyScopeRootList(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/myScope/rootList",
    method: "POST",
    noLoading: true,
    data
  });
}
// 管理制度目录树
export function managementSystemCatalogTree(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/tree",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理制度目录新增
export function managementSystemCatalogAdd(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/add",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理制度目录详情
export function managementSystemCatalogInfo(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理制度目录编辑
export function managementSystemCatalogEdit(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理制度目录删除
export function managementSystemCatalogDel(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemCatalog/delete",
    method: "POST",
    data,
    noLoading: true
  });
}
//#endregion

// 管理制度
//#region

// 管理制度树
export function homePageTree(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/managementSystemCatalog/tree",
    method: "POST",
    data,
    noLoading: true
  });
}
// 首页-管理制度列表
export function homePageList(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/homePage/list",
    method: "POST",
    data
  });
}
// 首页管理制度搜索列表
export function homePageSearchList(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/homePage/search/list",
    method: "POST",
    data
  });
}
// 首页-管理制度详情
export function homePageInfo(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/homePage/info",
    method: "POST",
    data,
    noLoading: true
  });
}

// 管理-管理制度新增
export function managementSystemAdd(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/add",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理-管理制度列表
export function managementSystemList(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/list",
    method: "POST",
    data
  });
}
// 管理-管理制度列表
export function managementSystemDelete(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/delete",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理-管理制度更新
export function managementSystemUpdate(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/replace",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理-管理制度详情
export function managementSystemInfo(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理-管理制度编辑
export function managementSystemEdit(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystem/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
//#endregion

// 管理后台-历史版本
// #region
// 历史列表
export function managementSystemFileList(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemFile/list",
    method: "POST",
    data
  });
}
// 历史版本删除
export function managementSystemFileDel(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemFile/delete",
    method: "POST",
    data,
    noLoading: true
  });
}
// 历史版本预览
export function managementSystemFileInfo(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemFile/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 历史版本下载
// export function managementSystemFileDownload(data: any) {
//   return request({
//     url: "/api/document/organize/web/managementSystemFile/download",
//     method: "POST",
//     data,
//     noLoading: true
//   });
// }
// #endregion

// 管理后台-评论管理
// #region
// 管理制度评论列表
export function managementSystemCommentList(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemComment/list",
    method: "POST",
    data
  });
}
// 新增管理制度评论/回复
export function managementSystemCommentAdd(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemComment/add",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理制度评论删除
export function managementSystemCommentDel(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemComment/delete",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理制度评论详情
export function managementSystemCommentInfo(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemComment/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理制度评论编辑
export function managementSystemCommentEdit(data: any) {
  return request({
    url: "/api/document/organize/web/managementSystemComment/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
// #endregion
