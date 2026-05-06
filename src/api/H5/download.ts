/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-23 16:31:45
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-23 17:23:09
 * @Description:
 * @FilePath: \ztportal-web\src\api\H5\download.ts
 *
 */
import request from "@/utils/request";

// 我所在门户列表列表
export function version(data: any) {
  return request({
    url: "/api/home/common/version",
    method: "POST",
    data,
    noLoading: true
  });
}
