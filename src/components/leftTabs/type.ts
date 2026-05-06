/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-05 15:11:59
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 14:16:32
 * @Description:
 * @FilePath: \ztportal-web\src\components\Tabs\type.ts
 *
 */
import { TabsMenuProps } from "@/store/interface";
import { type Component } from "vue";
// export declare namespace systemManage{
//   interface loginSystem{}
// }
export type portalConfig = "loginSystem" | "pageManage" | "moduleStyle" | "portalTheme";
export type organizationConfig =
  | "framework"
  | "stationManage"
  | "personnelManage"
  | "roleManage"
  | "typeManage"
  | "visibleConfiguration";
export type operationType = "carousel" | "tagline";

export type tabType = "" | "card" | "border-card";

export declare namespace Tabs {
  interface tabsMenu {
    type: tabType;
    tabsMenuValue?: string;
    tabsMenuList: TabsMenuProps[];
    tabComponents: Record<string, Component>;
    //   identifying?: String | null;
    //   slotName?: String | null;
  }
}
