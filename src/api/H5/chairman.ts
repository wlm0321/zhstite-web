/*
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-09-23 15:28:53
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2023-10-07 17:12:31
 * @FilePath: /ztportal-web/src/api/chairman.ts
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import request from "@/utils/request";

// 董事长动态年份
export function chairmanH5Year() {
  return request({
    url: "/api/news/organize/h5/trendsOfChairman/year",
    method: "POST",
    noLoading: true
  });
}
// 董事长动态年份
export function h5TrendsOfChairmanList(data: any) {
  return request({
    url: "/api/news/organize/h5/trendsOfChairman/view/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 董事长动态年份
export function h5TrendsOfChairmanInfo(data: any) {
  return request({
    url: "/api/news/organize/h5/trendsOfChairman/info",
    method: "POST",
    noLoading: true,
    data
  });
}
