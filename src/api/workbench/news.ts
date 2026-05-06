import request from "@/utils/request";

// 枚举列表
export function enumsList(data: any) {
  return request({
    url: "/api/news/common/enums",
    method: "POST",
    data,
    noLoading: true
  });
}
// 我所在门户列表（包含集团）
export function myPortalAndRootOrganizes() {
  return request({
    url: "/api/home/common/myPortalAndRootOrganizes",
    method: "POST",
    noLoading: true
  });
}
// 我所在门户列表（不包含集团）
export function myPortalOrganizes() {
  return request({
    url: "/api/home/common/myPortalOrganizes",
    method: "POST",
    noLoading: true
  });
}
// 首页新闻列表
export function homePageNewsList(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/homePage/list",
    method: "POST",
    data
  });
}
// 首页新闻详情
export function homePageNewsInfo(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/homePage/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理后台新闻列表
export function backendNewsList(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/list",
    method: "POST",
    data
  });
}
// 管理后台新闻详情
export function backendNewsInfo(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 待审批新闻公告列表
export function pendingNewsList(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/pendingApproval/list",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理后台-新闻公告新增
export function newsNoticeAdd(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/add",
    method: "POST",
    data
  });
}
// 管理后台-新闻公告取消发布
export function newsNoticeUnPublish(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/unPublish",
    method: "POST",
    data
  });
}
// 管理后台-新闻公告发布
export function newsNoticePublish(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/publish",
    method: "POST",
    data
  });
}
// 管理后台-新闻公告发布
export function newsNoticeDelete(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/delete",
    method: "POST",
    data
  });
}
// 管理后台-回收站彻底删除 240815版本新增
export function newsNoticeDeleteForce(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/deleteForce",
    method: "POST",
    data
  });
}
// 新闻公告详情
export function newsNoticeInfo(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 新闻公告编辑
export function newsNoticeEdit(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/edit",
    method: "POST",
    data
  });
}
// 新闻公告恢复
export function newsNoticeRecover(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/recover",
    method: "POST",
    data
  });
}

// 审批配置详情
export function approvalConfigurationInfo() {
  return request({
    url: "/api/news/organize/web/newsNotice/approvalConfiguration/info",
    method: "POST"
  });
}
// 审批配置保存
export function approvalConfigurationEdit(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/approvalConfiguration/edit",
    method: "POST",
    data
  });
}
// 待审批新闻公告列表
export function pendingApprovalList(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/pendingApproval/list",
    method: "POST",
    data
  });
}
// 待审批新闻公告详情
export function pendingApprovalInfo(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/pendingApproval/info",
    method: "POST",
    data
  });
}
// 审批处理
export function approvalDeal(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/approval/deal",
    method: "POST",
    data
  });
}
// 取消审批
export function unApproval(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/unApproval",
    method: "POST",
    data
  });
}
// 管理后台-复制权限配置
export function newsNoticeConfigPrivilege(data: any) {
  return request({
    url: "/api/news/organize/web/newsNotice/configPrivilege",
    method: "POST",
    data
  });
}
// 管理后台-复制权限配置详情
export function newsNoticeConfigPrivilegeInfo() {
  return request({
    url: "/api/news/organize/web/newsNotice/configPrivilege/info",
    method: "POST"
  });
}
