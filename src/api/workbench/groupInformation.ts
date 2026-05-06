/*
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-10-31 15:42:17
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2024-04-01 18:41:49
 * @Description:
 * @FilePath: /ztportal-web/src/api/workbench/groupInformation.ts
 *
 */
import request from "@/utils/request";

// 集团总部下的一级组织
export function organizeList() {
  return request({
    url: "/api/news/organize/web/groupInformation/organize/list",
    method: "POST"
  });
}
// 管理集团信息列表
export function groupInformationList(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/list",
    method: "POST",
    data
  });
}
// 添加集团信息列表
export function addGroupInformation(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/add",
    method: "POST",
    data,
    noLoading: true
  });
}
// 编辑集团信息列表
export function editGroupInformation(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
// 集团信息列表详情
export function infoGroupInformation(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 集团信息列表
export function groupInformation(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/view/list",
    method: "POST",
    data
  });
}
// 集团信息切换
export function groupInformationTab() {
  return request({
    url: "/api/news/organize/web/groupInformation/tab",
    method: "POST"
  });
}
// 集团信息切换列表
export function groupInformationTabList(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/tab/list",
    method: "POST",
    data
  });
}
// 审批保存
export function saveConfig(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/approvalConfiguration/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
// 审批详情
export function infoConfig() {
  return request({
    url: "/api/news/organize/web/groupInformation/approvalConfiguration/info",
    method: "POST",
    noLoading: true
  });
}
// 我的投稿统计
export function submissionStatistics() {
  return request({
    url: "/api/news/organize/web/groupInformation/myContributeStatistics",
    method: "POST",
    noLoading: true
  });
}
// 我的投稿列表
export function submissionList() {
  return request({
    url: "/api/news/organize/web/groupInformation/myContributeList",
    method: "POST",
    noLoading: true
  });
}
// 投稿
export function contribute(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/contribute",
    method: "POST",
    data,
    noLoading: true
  });
}
// 删除
export function groupInformationDelete(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/delete",
    method: "POST",
    data,
    noLoading: true
  });
}
// 恢复
export function groupInformationRecover(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/recover",
    method: "POST",
    data,
    noLoading: true
  });
}
// 审核
export function groupInformationCheck(data: any) {
  return request({
    url: "/api/news/organize/web/groupInformation/check",
    method: "POST",
    data,
    noLoading: true
  });
}
// 新集团信息列表
export function newGroupInformationList() {
  return request({
    url: "/api/news/organize/web/groupInformation/groupInformationList",
    method: "POST",
    noLoading: true
  });
}
// 集团信息统计
export function groupInformationStatistics() {
  return request({
    url: "/api/news/organize/web/groupInformation/groupInformationStatistics",
    method: "POST",
    noLoading: true
  });
}
