/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-05-09 16:19:50
 * @Description:
 * @FilePath: \ztportal-web\src\store\modules\keepAlive.ts
 *
 */
import { KeepAliveState } from "@/store/interface";

export const useKeepAliveStore = defineStore({
  id: "keepAlive",
  state: (): KeepAliveState => ({
    keepAliveName: []
  }),
  actions: {
    // Add KeepAliveName
    async addKeepAliveName(name: string) {
      !this.keepAliveName.includes(name) && this.keepAliveName.push(name);
    },
    // Remove KeepAliveName
    async removeKeepAliveName(name: string) {
      this.keepAliveName = this.keepAliveName.filter(item => item !== name);
    },
    // Set KeepAliveName
    async setKeepAliveName(keepAliveName: string[] = []) {
      this.keepAliveName = keepAliveName;
    }
  }
});
