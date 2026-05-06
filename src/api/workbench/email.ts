import request from "@/utils/request";

//  写信发送
export function emailRecordPush(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/push",
    method: "POST",
    data
  });
}
// 草稿新增
export function emailRecordAdd(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/add",
    method: "POST",
    data
  });
}
// 草稿编辑
export function emailRecordEdit(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/edit",
    method: "POST",
    data
  });
}
// 最近联系人列表
export function recentContactList(data: any) {
  return request({
    url: "/api/message/organize/web/recentContact/list",
    method: "POST",
    data
  });
}
// 个性群发新增
export function emailRecordAddGroup(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/addGroup",
    method: "POST",
    data
  });
}
/**---------------------------------------------------收件箱接口------------------------------------------------------ */
// 收件箱列表
export function inboxRecordList(data: any) {
  return request({
    url: "/api/message/organize/web/inboxRecord/list",
    method: "POST",
    data
  });
}
// 收件箱详情
export function inboxRecordInfo(data: any) {
  return request({
    url: "/api/message/organize/web/inboxRecord/info",
    method: "POST",
    data
  });
}
// 收件箱全部已读
export function inboxRecordallRead() {
  return request({
    url: "/api/message/organize/web/inboxRecord/allRead",
    method: "POST"
  });
}
// 收件箱删除
export function inboxRecordDelete(data: any) {
  return request({
    url: "/api/message/organize/web/inboxRecord/delete",
    method: "POST",
    data
  });
}
// 邮件统计
export function emailCommonStatistic() {
  return request({
    url: "/api/message/organize/web/emailCommon/statistic",
    method: "POST"
  });
}

/**---------------------------------------------------已发送接口---------------------------------------------------- */
// 已发送列表
export function emailRecordList(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/list",
    method: "POST",
    data
  });
}
// 发件箱/草稿详情
export function emailRecordInfo(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/info",
    method: "POST",
    data
  });
}
// 发件箱/草稿删除
export function emailRecordDelete(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/delete",
    method: "POST",
    data
  });
}
/**---------------------------------------------------回收站---------------------------------------------------- */

// 回收站列表
export function delEmailRecordList(data: any) {
  return request({
    url: "/api/message/organize/web/delEmailRecord/list",
    method: "POST",
    data
  });
}
// 回收站详情
export function delEmailRecordInfo(data: any) {
  return request({
    url: "/api/message/organize/web/delEmailRecord/info",
    method: "POST",
    data
  });
}
// 回收站详情
export function delEmailRecordDelete(data: any) {
  return request({
    url: "/api/message/organize/web/delEmailRecord/delete",
    method: "POST",
    data
  });
}
// 回收站恢复
export function delEmailRecordRecover(data: any) {
  return request({
    url: "/api/message/organize/web/delEmailRecord/recover",
    method: "POST",
    data
  });
}
/**---------------------------------------------------写信 个性群发---------------------------------------------------- */
// 个性群发上传文件
export function emailRecordUpload(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/upload",
    method: "POST",
    data
  });
}
// 已读未读列表
export function emailRecordReadList(data: any) {
  return request({
    url: "/api/message/organize/web/emailRecord/readList",
    method: "POST",
    data
  });
}
// 我所在公司下部门列表（不含项目部）
export function myCompanyOrganizeList() {
  return request({
    url: "/api/home/common/myCompanyOrganizeList",
    method: "POST",
    noLoading: true
  });
}
