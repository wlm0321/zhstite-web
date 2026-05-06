/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-28 11:37:02
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-16 11:32:21
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\role\index.ts
 *
 */
import request from "@/utils/request";
//角色列表
export const roleList = () => {
  return request({ url: "/api/home/organize/web/post/roleList", method: "POST" });
};
