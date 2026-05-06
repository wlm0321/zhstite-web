// import { TabsMenuProps } from "@/store/interface";
// import { type Component } from "vue";
import { Component } from "vue";
export type companyPortalType = "carousel" | "dynamic";
export interface companyPortalConfig {
  [companyPortalType: string]: Component; // 字段扩展声明
}

export declare namespace Home {
  interface headerProps {
    title?: string;
    identifying?: String | null;
    slotName?: String | null;
  }
}
