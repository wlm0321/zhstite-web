/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-08-21 14:10:33
 * @Description:
 * @FilePath: \ztportal-web\src\config\piniaPersist.ts
 *
 */
import { PersistedStateOptions } from "pinia-plugin-persistedstate";

/**
 * @description pinia 持久化参数配置
 * @param {String} key 存储到持久化的 name
 * @param {Array} paths 需要持久化的 state name
 * @return persist
 * */
//

const piniaPersistConfig = (key: string, paths?: string[]) => {
  const persist: PersistedStateOptions = {
    key,
    // storage: localStorage,
    storage: sessionStorage,
    paths
  };
  return { ...persist, enabled: true };
};

export default piniaPersistConfig;
