/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-26 16:44:26
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-15 14:32:22
 * @Description:
 * @FilePath: \ztportal-web\src\components\breadcrumb\type.ts
 *
 */
export interface breadcrumb {
  name: string;
  path: string;
}
export declare namespace Breadcrumb {
  interface breadcrumbList {
    slotIconName?: string | null;
    breadcrumbTitle: string;
    breadcrumbList: breadcrumb[];
    value?: string;
  }
}
