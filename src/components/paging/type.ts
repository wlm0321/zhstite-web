/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-05-20 15:49:02
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-22 14:26:24
 * @Description:
 * @FilePath: \ztportal-web\src\components\paging\type.ts
 *
 */
export declare namespace pagingType {
  interface paginationType {
    currentPage: number;
    pageSize: number;
    small: boolean;
    layout: string;
    total: number;
    pagerCount: number;
    description: string;
  }
}
