/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-12-07 10:35:10
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-12-14 09:28:38
 * @Description:
 * @FilePath: \ztportal-web\src\api\workbench\serviceCenter.ts
 *
 */
import request from "@/utils/request";

// 应用列表
export function businessList(data: any) {
  return request({
    url: "/api/home/organize/web/business/list",
    method: "POST",
    data
  });
}
// 获取跳转链接
export function jumpUrl(data: any) {
  return request({
    url: "/api/home/common/jumpUrl",
    method: "POST",
    data
  });
}
