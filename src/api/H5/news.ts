/*
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-09-23 15:28:53
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2023-10-07 17:12:31
 * @FilePath: /ztportal-web/src/api/chairman.ts
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import request from "@/utils/request";

// 新闻公告列表
export function h5NewsNoticeList(data: any) {
  return request({
    url: "/api/news/organize/h5/newsNotice/homePage/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 新闻公告列表
export function h5NewsNoticeInfo(data: any) {
  return request({
    url: "/api/news/organize/h5/newsNotice/homePage/info",
    method: "POST",
    noLoading: true,
    data
  });
}
