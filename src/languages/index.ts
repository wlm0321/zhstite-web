/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-19 16:55:44
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-09-21 09:25:56
 * @Description:
 * @FilePath: \ztportal-web\src\languages\index.ts
 *
 */
import { createI18n } from "vue-i18n";
// import { getBrowserLang } from "@/utils";

import zh from "@/languages/modules/zh";
import en from "@/languages/modules/en";

const i18n = createI18n({
  // Use Composition API, Set to false
  allowComposition: true,
  globalInjection: true, //全局生效$t
  legacy: false, // 使用 Composition API 模式，则需要将其设置为false
  locale: "zh",
  messages: {
    zh,
    en
  }
});

export default i18n;
