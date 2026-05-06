/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-01 09:57:56
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-05 14:37:10
 * @Description:
 * @FilePath: \ztportal-web\src\api\workbench\businessTrip.ts
 *
 */
import request from "@/utils/request";

// 总部出差动态新增
export function businessTripAdd(data: any) {
  return request({
    url: "/api/news/organize/web/businessTrip/add",
    method: "POST",
    data
  });
}
// 总部出差动态删除
export function businessTripDelete(data: any) {
  return request({
    url: "/api/news/organize/web/businessTrip/delete",
    method: "POST",
    data
  });
}
// 总部出差动态列表
export function businessTripList(data: any) {
  return request({
    url: "/api/news/organize/web/businessTrip/list",
    method: "POST",
    data
  });
}
// 总部出差动态详情
export function businessTripInfo(data: any) {
  return request({
    url: "/api/news/organize/web/businessTrip/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 总部出差动态编辑
export function businessTripEdit(data: any) {
  return request({
    url: "/api/news/organize/web/businessTrip/edit",
    method: "POST",
    data
  });
}
// 经营班子出差动态新增
export function businessTripTeamAdd(data: any) {
  return request({
    url: "/api/news/organize/web/businessTripTeam/add",
    method: "POST",
    data
  });
}
// 经营班子出差动态列表
export function businessTripTeamList(data: any) {
  return request({
    url: "/api/news/organize/web/businessTripTeam/list",
    method: "POST",
    data,
    noLoading: true
  });
}
// 经营班子出差动态删除
export function businessTripTeamDelete(data: any) {
  return request({
    url: "/api/news/organize/web/businessTripTeam/delete",
    method: "POST",
    data
  });
}
// 经营班子出差动态详情
export function businessTripTeamInfo(data: any) {
  return request({
    url: "/api/news/organize/web/businessTripTeam/info",
    method: "POST",
    data,
    noLoading: true
  });
}
// 经营班子出差动态编辑
export function businessTripTeamEdit(data: any) {
  return request({
    url: "/api/news/organize/web/businessTripTeam/edit",
    method: "POST",
    data
  });
}
