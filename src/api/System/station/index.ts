/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-28 10:20:58
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-07 10:21:31
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\station\index.ts
 *
 */
import request from "@/utils/request";
//岗位信息列表
export const postList = (data: any) => {
  return request({ url: "/api/home/organize/web/post/list", method: "POST", data });
};
//岗位信息新增
export const postAdd = (data: any) => {
  return request({ url: "/api/home/organize/web/post/add", method: "POST", data });
};
//岗位信息详情
export const postInfo = (data: any) => {
  return request({ url: "/api/home/organize/web/post/info", method: "POST", data });
};
//岗位信息编辑
export const postEdit = (data: any) => {
  return request({ url: "/api/home/organize/web/post/edit", method: "POST", data });
};
//岗位删除
export const postDelete = (data: any) => {
  return request({ url: "/api/home/organize/web/post/delete", method: "POST", data });
};
