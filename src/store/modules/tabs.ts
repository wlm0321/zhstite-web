/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-15 11:48:03
 * @Description:
 * @FilePath: \ztportal-web\src\store\modules\tabs.ts
 *
 */
import router from "@/router";
import { TabsState, TabsMenuProps, systemProps } from "@/store/interface";
import piniaPersistConfig from "@/config/piniaPersist";

export const useTabsStore = defineStore({
  id: "tabs",
  state: (): TabsState => ({
    tabsMenuList: [],
    system: {
      operationValue: "carousel",
      organizationValue: "framework", //系统后台
      peopleAttendanceValue: "attendanceOverview", // 考勤
      useCarManage: "vehicleManage" // 0912 车辆管理-车务管理
    }
  }),
  actions: {
    // Add Tabs
    async addTabs(tabItem: TabsMenuProps) {
      if (this.tabsMenuList.every(item => item.path !== tabItem.path)) {
        this.tabsMenuList.push(tabItem);
      }
    },
    // Remove Tabs
    async removeTabs(tabPath: string, isCurrent: boolean = true) {
      const tabsMenuList = this.tabsMenuList;
      if (isCurrent) {
        tabsMenuList.forEach((item, index) => {
          if (item.path !== tabPath) return;
          const nextTab = tabsMenuList[index + 1] || tabsMenuList[index - 1];
          if (!nextTab) return;
          router.push(nextTab.path!);
        });
      }
      this.tabsMenuList = tabsMenuList.filter(item => item.path !== tabPath);
    },
    // Close MultipleTab
    async closeMultipleTab(tabsMenuValue?: string) {
      this.tabsMenuList = this.tabsMenuList.filter(item => {
        return item.path === tabsMenuValue || !item.close;
      });
    },
    // Set Tabs
    async setTabs(tabsMenuList: TabsMenuProps[]) {
      this.tabsMenuList = tabsMenuList;
    },
    // Set Tabs Title
    async setTabsTitle(title: string) {
      const nowFullPath = location.hash.substring(1);
      this.tabsMenuList.forEach(item => {
        if (item.path == nowFullPath) item.title = title;
      });
    },
    setTabState(key: keyof TabsState, val: any) {
      this.$patch({ [key]: val });
    },
    setSystemState(key: keyof systemProps, val: any) {
      this.system[key] = val;
    }
  },
  persist: piniaPersistConfig("ztPortal-tabs")
});
