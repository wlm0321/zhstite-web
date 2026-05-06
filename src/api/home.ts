/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-23 11:54:38
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 16:53:14
 * @Description:
 * @FilePath: \ztportal-web\src\api\home.ts
 *
 */
import request from "@/utils/request";

// 门户详情
export function myPortalInfo(data: any) {
  return request({
    url: "/api/home/organize/web/index/myPortalInfo",
    method: "POST",
    data,
    noLoading: true
  });
}
// 门户列表
export function myPortalList() {
  return request({
    url: "/api/home/organize/web/index/myPortalList",
    method: "POST",
    noLoading: true
  });
}
// 我可见门户单位列表（包含上级门户单位）
export function myVisiblePortalAndAllParentList() {
  return request({
    url: "/api/home/common/myVisiblePortalAndAllParent",
    method: "POST",
    noLoading: true
  });
}
