/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-08 10:44:24
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-14 15:22:22
 * @Description:
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\type.ts
 *
 */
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
    title: string;
    defaultProps: Partial<defaultProps>;
  }
  interface roleArray {
    name: string;
    id?: string;
  }
  interface roleTree {
    value: number;
    label: string;
    children: roleTree[];
  }
}
