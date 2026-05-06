/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 09:45:37
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-27 10:44:25
 * @Description:
 * @FilePath: \ztportal-web\src\components\selectTree\type.ts
 *
 */
export interface defaultProps {
  children: string;
  label: string;
}
export declare namespace SelectTree {
  interface selectTree {
    filterable: boolean;
    type: number | null;
    defaultProps: defaultProps | {};
  }
  interface TreeData {
    id?: number;
    name: string;
    code?: string;
    // isPenultimate?: boolean;
    type: number;
    childrens?: TreeData[];
  }
}
