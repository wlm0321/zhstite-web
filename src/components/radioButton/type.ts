/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-06 15:47:33
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-06 17:10:47
 * @Description:
 * @FilePath: \ztportal-web\src\components\radioButton\type.ts
 *
 */
// export type portalConfig = "loginSystem" | "pageManage";
// export type tabType = "border-card" | "card";
export interface radioBtnProps {
  label: string;
}

export declare namespace RadioGroup {
  interface groupButton {
    btnDefault: string;
    radioGroupList?: radioBtnProps[];
  }
}
