/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-16 16:22:46
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-16 16:40:12
 * @Description:
 * @FilePath: \ztportal-web\src\api\LayoutClassic\workbench\cooperate\index.ts
 *
 */
import request from "@/utils/request";

// 人员列表
export function staffList(data: any) {
  return request({ url: "/api/home/common/staffList", method: "POST", data });
}
// 我的待办已办列表
export function toDoList(data: any) {
  return request({
    url: "/api/schedules/organize/web/toDo/list",
    method: "POST",
    noLoading: true, // 0819 首页五秒刷新一次 去掉加载显示效果
    data
  });
}
