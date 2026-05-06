/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-13 15:14:40
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-14 18:09:20
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\roleManage\index.ts
 *
 */
import request from "@/utils/request";
//角色列表
export const roleList = (data: any) => {
  return request({ url: "/api/home/organize/web/role/list", method: "POST", data });
};
//角色新增
export const roleAdd = (data: any) => {
  return request({ url: "/api/home/organize/web/role/add", method: "POST", data });
};
//角色详情
export const roleInfo = (data: any) => {
  return request({ url: "/api/home/organize/web/role/info", method: "POST", data });
};
//角色编辑
export const roleEdit = (data: any) => {
  return request({ url: "/api/home/organize/web/role/edit", method: "POST", data });
};
//权限树
export const accessTree = () => {
  return request({ url: "/api/home/organize/web/role/accessTree", method: "POST" });
};
// 角色状态变更
export const updateStatus = (data: any) => {
  return request({ url: "/api/home/organize/web/role/updateStatus", method: "POST", data });
};
// 角色删除
export const roleDelete = (data: any) => {
  return request({ url: "/api/home/organize/web/role/delete", method: "POST", data });
};
