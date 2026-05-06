/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-07 11:12:42
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-27 15:16:28
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\staff\index.ts
 *
 */
import request from "@/utils/request";
//员工列表
export const staffList = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/list", method: "POST", data });
};
//员工新增
export const staffAdd = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/add", method: "POST", data });
};
//员工删除
export const staffDelete = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/delete", method: "POST", data });
};
//员工编辑
export const staffEdit = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/edit", method: "POST", data });
};
//员工编辑
export const staffEditStatus = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/editStatus", method: "POST", data });
};
//员工详情
export const staffInfo = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/info", method: "POST", data });
};
//可同步人员数据的应用列表
export const syncList = () => {
  return request({ url: "/api/home/organize/web/staff/syncList", method: "POST" });
};
//批量同步人员到应用
export const batchSync = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/batchSync", method: "POST", data });
};
//人员第三方同步状态列表
export const syncStaffList = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/syncStaffList", method: "POST", data });
};
// 修改第三方id
export function updateThirdId(data: any) {
  return request({
    url: "/api/home/organize/web/staff/updateThirdId",
    method: "POST",
    data
  });
}
// 员工编辑其他信息
export const editOther = (data: any) => {
  return request({ url: "/api/home/organize/web/staff/editOther", method: "POST", data });
};
