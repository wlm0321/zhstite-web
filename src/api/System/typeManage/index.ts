/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-16 09:24:52
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-16 11:25:17
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\typeManage\index.ts
 *
 */
import request from "@/utils/request";
//角色列表
export const roleList = (data: any) => {
  return request({ url: "/api/home/organize/web/staffTypeRole/typeList", method: "POST", data });
};
//用户类型弹框角色列表
export const typeList = () => {
  return request({ url: "/api/home/organize/web/staffTypeRole/roleList", method: "POST" });
};
//用户类型角色编辑
export const typeEdit = (data: any) => {
  return request({ url: "/api/home/organize/web/staffTypeRole/typeEdit", method: "POST", data });
};
