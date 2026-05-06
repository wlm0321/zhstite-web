/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-12 17:50:28
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-13 15:37:47
 * @Description:
 * @FilePath: \ztportal-web\src\views\workbench\commission\components\type.ts
 *
 */
// import { TabsMenuProps } from "@/store/interface";
export type numberCode = "20010" | "20011" | "20012" | "20005" | "20004" | "20001" | "20003" | "20002" | "20006";
import type { Component } from "vue";
export type companyPortalType =
  | "handleCenter"
  | "iconCenter"
  | "documentCenter"
  | "policy"
  | "chairman"
  | "news"
  | "shortcut"
  | "schedule";
export interface companyPortalConfig {
  [companyPortalType: string]: Component; // 字段扩展声明
}
export declare namespace defalutCLayoutComponents {
  interface appsType {
    apps: any[];
    showLength?: number;
  }
}
