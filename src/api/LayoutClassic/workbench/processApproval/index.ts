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

// 获取流程跳转url
export function getUrl(data: any) {
  return request({ url: "/api/bpm/organize/web/bpm/getUrl", method: "POST", data });
}
