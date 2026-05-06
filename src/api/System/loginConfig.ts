/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-21 09:51:54
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-22 10:03:03
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\loginConfig.ts
 *
 */
import request from "@/utils/request";

// 登录样式列表
export function loginStyles() {
  return request({
    url: "/api/home/organize/web/loginConfig/loginStyles",
    method: "POST"
  });
}
// 登录配置详情
export function loginConfigInfo() {
  return request({
    url: "/api/home/organize/web/loginConfig/info",
    method: "POST"
  });
}
// 登录配置修改
export function loginConfigEdit(data: any) {
  return request({
    url: "/api/home/organize/web/loginConfig/edit",
    method: "POST",
    data
  });
}
