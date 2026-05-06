/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-01 09:57:56
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-15 11:54:08
 * @Description:
 * @FilePath: \ztportal-web\src\api\workbench\file.ts
 *
 */
import request from "@/utils/request";

// 文件通知列表
export function fileMessageList(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/list",
    method: "POST",
    data
  });
}
// 管理文件通知列表
export function manageFileMessage(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/admin/list",
    method: "POST",
    data
  });
}
// 添加文件通知列表
export function addFileMessage(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/add",
    method: "POST",
    data
  });
}
// 文件通知详情
export function fileMessageInfo(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 文件通知发布
export function fileMessagePublish(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/publish",
    method: "POST",
    data
  });
}
// 文件通知恢复
export function fileMessageRecover(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/recover",
    method: "POST",
    data
  });
}
// 文件通知取消发布
export function fileMessageUnPublish(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/unPublish",
    method: "POST",
    data
  });
}
// 文件通知删除
export function fileMessageDelete(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/delete",
    method: "POST",
    data
  });
}
// 文件通知彻底删除(回收站） 0815版本新增
export function fileMessageDeleteForce(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/deleteForce",
    method: "POST",
    data
  });
}
// 所在门户列表
export function portalAndRootOrganize() {
  return request({
    url: "/api/news/organize/web/fileNotice/portalAndRootOrganize/list",
    method: "POST",
    noLoading: true
  });
}
// 我所在门户列表
export function myScopePortalOrganizes(data: any) {
  return request({
    url: "/api/home/common/myScopePortalOrganizes",
    method: "POST",
    noLoading: true,
    data
  });
}
// 管理-权限范围下的组织列表
export function manageAndRootOrganize() {
  return request({
    url: "/api/news/organize/web/fileNotice/organize/myScopeList",
    method: "POST",
    noLoading: true
  });
}
// 编辑
export function editFileMessage(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理后台-复制权限配置
export function fileNoticeConfigPrivilege(data: any) {
  return request({
    url: "/api/news/organize/web/fileNotice/configPrivilege",
    method: "POST",
    data
  });
}
// 管理后台-复制权限配置
export function fileNoticeConfigPrivilegeInfo() {
  return request({
    url: "/api/news/organize/web/fileNotice/configPrivilege/info",
    method: "POST"
  });
}
