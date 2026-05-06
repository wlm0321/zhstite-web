/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-26 11:50:51
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-02 09:47:00
 * @Description:
 * @FilePath: \ztportal-web\src\api\message\index.ts
 *
 */
import request from "@/utils/request";

// 消息通知列表
export function noticeList(data: any) {
  return request({
    url: "/api/message/organize/web/notice/list",
    method: "POST",
    data
  });
}
// 未读数量
export function noticeCountRead() {
  return request({
    url: "/api/message/organize/web/notice/countRead",
    method: "POST",
    noLoading: true
  });
}
// 标记全部已读
export function noticeReadAll(data: any) {
  return request({
    url: "/api/message/organize/web/notice/readAll",
    method: "POST",
    data
  });
}
// 标记已读
export function noticeRead(data: any) {
  return request({
    url: "/api/message/organize/web/notice/read",
    method: "POST",
    data
  });
}
// 批量删除
export function noticeBatchDelete(data: any) {
  return request({
    url: "/api/message/organize/web/notice/batchDelete",
    method: "POST",
    data
  });
}
// 获取im签名
export function commonImGenSig() {
  return request({
    url: "/api/message/common/imGenSig",
    method: "POST",
    noLoading: true
  });
}
// 获取跳转token
export function jumpUrl(data: any) {
  return request({
    url: "/api/home/common/jumpUrl",
    method: "POST",
    data
  });
}
