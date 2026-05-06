/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-26 10:43:32
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-28 10:02:49
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\organize\index.ts
 *
 */
import request from "@/utils/request";
//组织信息列表
export const organizeList = (data: any) => {
  return request({ url: "/api/home/organize/web/organize/list", method: "POST", data });
};
//组织信息新增
export const organizeAdd = (data: any) => {
  return request({ url: "/api/home/organize/web/organize/add", method: "POST", data });
};
//组织信息详情
export const organizeInfo = (data: any) => {
  return request({ url: "/api/home/organize/web/organize/info", method: "POST", data });
};
//组织信息编辑
export const organizeEdit = (data: any) => {
  return request({ url: "/api/home/organize/web/organize/edit", method: "POST", data });
};
//组织信息删除
export const organizeDelete = (data: any) => {
  return request({ url: "/api/home/organize/web/organize/delete", method: "POST", data });
};
