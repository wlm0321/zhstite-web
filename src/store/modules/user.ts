/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-11 10:12:41
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-19 16:36:05
 * @Description:
 * @FilePath: \ztportal-web\src\store\modules\user.ts
 *
 */
import { UserState } from "@/store/interface";
import piniaPersistConfig from "@/config/piniaPersist";
import { removeToken, setToken, getToken, removeH5Token, setH5Token } from "@/utils/cookies";
import { useTheme } from "@/hooks/useTheme";
import { getInfo, login } from "@/api/login";
import { ifPc } from "@/utils/index";

import md5 from "js-md5";
import { removeGlobalKey, removeUserKey, removeTabsKey } from "@/utils/sessionStorage";
// import store from "@/store";
export const useUserStore = defineStore({
  id: "user",
  state: (): UserState => ({
    token: getToken() || "",
    name: "",
    nickName: "",
    areaCode: "",
    landLine: "",
    userId: null,
    userPhone: "",
    userInfo: {},
    readNum: 0,
    inboxUnReadNumber: 0,
    newsBulletinType: 101,
    carriageType: 101, // 默认车辆管理页面type
    carManageType: 101, // 默认车务管理页面type
    flowType: 101,
    annexPostData: {},
    showType: 101
  }),
  actions: {
    // 登录
    Login(userInfo: any) {
      return new Promise(async (resolve: any, reject) => {
        login({ ...userInfo, password: md5(userInfo.password).toUpperCase() })
          .then(async (res: any) => {
            if (res.code === 20000) {
              let { configurationSystem } = useTheme();
              let flag = ifPc();
              if (flag) {
                setH5Token(res.data.token);
              } else {
                setToken(res.data.token);
              }

              this.token = res.data.token;
              this.userInfo = res.data;
              let infoData: any = await getInfo();
              if (infoData.code === 20000) {
                if (infoData.data.type === 105) {
                  //临时账号跳转 流程审批 0418
                  configurationSystem("workbench/processApproval");
                } else {
                  configurationSystem("workbench");
                }
              }
              resolve(res.data);
            } else {
              reject(res);
            }
          })
          .catch((error: any) => {
            console.log(error);
            reject(error);
          });
      });
    },
    // 获取用户信息
    async GetInfo() {
      const res: any = await getInfo();
      if (res.code === 20000) {
        const user = res.data;
        this.name = user.name;
        this.userPhone = user.phone;
        this.userId = user.id;
        this.userInfo = user;
      }
    },
    // 前端退出
    FedLogOut() {
      // const authStore = useAuthStore();
      removeToken();
      removeH5Token();
      // 清除sessionStorage
      removeGlobalKey();
      removeUserKey();
      removeTabsKey();
      this.token = "";
    },

    // Set Token
    setToken(token: string) {
      this.token = token;
    },
    setUserState(key: keyof UserState, val: any) {
      this.$patch({ [key]: val });
    },
    // Set setUserInfo
    setUserInfo(userInfo: UserState["userInfo"]) {
      this.userInfo = userInfo;
    }
  },
  // persist: { //  固化插件
  // enabled: true, // 开启存储
  // strategies: [ // 指定存储的位置以及存储的变量都有哪些，该属性可以不写，
  //    //在不写的情况下，默认存储到 sessionStorage 里面,默认存储 state 里面的所有数据。
  //  { storage: localStorage, paths: ["count"] },
  //  // paths 是一个数组，如果写了 就会只存储 count 变量，当然也可以写多个。
  // ]
  // },
  // 持久存储
  persist: piniaPersistConfig("ztPortal-user") // 开启存储}
});
