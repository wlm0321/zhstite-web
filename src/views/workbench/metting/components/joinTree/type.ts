/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-08 10:44:24
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-20 14:50:33
 * @Description:
 * @FilePath: \ztportal-web\src\components\AllTree\type.ts
 *
 */

import { TreeKey } from "element-plus/es/components/tree-v2/src/types";

export interface defaultProps {
  children: string;
  label: string;
}
export declare namespace organization {
  interface Tree {
    id?: number;
    label: string;
    // isPenultimate?: boolean;
    children?: Tree[];
  }

  interface FrameCom {
    enableSelect?: null | number;
    height?: number;
    itemSize?: number;
    accessCode?: null | number;
    showCheckbox?: boolean;
    type?: number | string;
    width?: string;
    defaultExpandedKeys?: TreeKey[];
    // filterMethod?: ((query: string, node: TreeNode) => boolean) | undefined;
    slotName?: null | string;
    defaultProps: defaultProps | {};
    defaultCheckedKeys?: TreeKey[];
    scopeOrganizeIds?: TreeKey[];
    notSelectedScopeOrganizeIds?: TreeKey[];
    special?: string;
  }
  interface TreeData {
    id?: number;
    name: string;
    code?: string;
    // isPenultimate?: boolean;
    childrens?: TreeData[];
  }
}
