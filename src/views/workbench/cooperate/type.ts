/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-08 10:44:24
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-19 09:47:51
 * @Description:
 * @FilePath: \ztportal-web\src\views\workbench\cooperate\type.ts
 *
 */
import { TreeKey } from "element-plus/es/components/tree-v2/src/types";
export interface defaultProps {
  children: string;
  label: string;
  isLeaf?: string;
}
export declare namespace organization {
  interface Tree {
    id?: number;
    label: string;
    // isPenultimate?: boolean;
    children?: Tree[];
  }

  interface FrameCom {
    title?: string;
    level?: number;
    accessCode?: null | number;
    defaultProps: defaultProps | {};
    defaultExpandedKeys?: TreeKey[];
  }
  interface TreeData {
    id?: number;
    name: string;
    code?: string;
    // isPenultimate?: boolean;
    childrens?: TreeData[];
  }
}
