/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-04-23 11:54:38
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-03 15:53:57
 * @Description:
 * @FilePath: \ztportal-web\src\utils\enums.ts
 *
 */
type scheduleStatusType = Record<number, string>;
export default {
  // 首页新闻公告
  bulletinTextList: [
    { text: "通讯录", short: "txl" },
    { text: "HCM系统" },
    { text: "项目管理" },
    { text: "物资管理" },
    { text: "控股月报" },
    { text: "业务中心" },
    { text: "成本系统" }
  ],
  imgAllList: {
    通讯录: new URL("@/assets/home/home_telephone.png", import.meta.url).href,
    HCM系统: new URL("@/assets/home/home_hcm.png", import.meta.url).href,
    项目管理: new URL("@/assets/home/home_project.png", import.meta.url).href,
    物资管理: new URL("@/assets/home/home_materials.png", import.meta.url).href,
    控股月报: new URL("@/assets/home/home_holdin.png", import.meta.url).href,
    业务中心: new URL("@/assets/home/home_business.png", import.meta.url).href,
    成本系统: new URL("@/assets/home/home_costing.png", import.meta.url).href
  }
};
export const STSTEMENTTIME_TYPE: scheduleStatusType = {
  101: "started",
  102: "begin",
  103: "underway",
  104: "finished",
  105: "revocation"
};
