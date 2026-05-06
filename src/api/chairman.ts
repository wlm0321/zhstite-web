/*
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-09-23 15:28:53
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-12 15:43:51
 * @FilePath: \ztportal-web\src\api\chairman.ts
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import request from "@/utils/request";

// 管理页面进入董事长动态详情
export function chairmanInfo(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 董事长动态列表
export function chairmanList(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/view/list",
    method: "POST",
    data
  });
}
// 董事长动态年份
export function chairmanYear() {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/year",
    method: "POST",
    noLoading: true
  });
}
// 管理董事长动态
export function trendsOfChairman(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/list",
    method: "POST",
    data
  });
}
// 新增董事长动态
export function addChairman(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/add",
    method: "POST",
    data
  });
}
// 董事长动态编辑
export function chairmanEdit(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/edit",
    method: "POST",
    data
  });
}
// 发布
export function ChairmanPublish(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/publish",
    method: "POST",
    data
  });
}
// 董事长动态删除
export function ChairmanDelete(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/delete",
    method: "POST",
    data
  });
}
// 取消发布
export function ChairmanUnPublish(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/unPublish",
    method: "POST",
    data
  });
}
// 恢复
export function ChairmanRecover(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/recover",
    method: "POST",
    data
  });
}
// 直接进入董事长动态详情
export function chairmanInfoHome(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/view/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 批量隐藏
export function batchHide(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/batchHide",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理-复制权限配置
export function configPrivilege(data: any) {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/configPrivilege",
    method: "POST",
    data,
    noLoading: true
  });
}
// 管理-复制权限配置详情
export function configPrivilegeInfo() {
  return request({
    url: "/api/news/organize/web/trendsOfChairman/configPrivilege/info",
    method: "POST",
    noLoading: true
  });
}
