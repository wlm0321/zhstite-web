/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-27 09:55:06
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-07 10:48:08
 * @Description:
 * @FilePath: \ztportal-web\src\views\workbenchConfiguration\configuration\type.ts
 *
 */
export type numberCode = "20010" | "20011" | "20012" | "20005" | "20013" | "20004" | "20001" | "20003";
import type { Component } from "vue";
export declare namespace defalutColumnsOne {
  interface layoutData {
    components: [];
    layoutData: {
      layout: {};
    };
  }
  interface moduleListType {
    name: string;
    module: string;
  }
  interface defaultComponentType {
    numberCode: Component;
  }
  interface appsType {
    apps: [];
  }
  interface configType {
    moduleList: moduleListType[];
    moduleALlList: [];
  }
}
