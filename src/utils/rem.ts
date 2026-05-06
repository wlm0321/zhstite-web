/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-16 14:57:24
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-17 15:19:04
 * @Description:
 * @FilePath: \ztportal-web\src\utils\rem.ts
 *
 */
// 设置基础根文件大小
let style = window.getComputedStyle(document.documentElement);
let baseSize = style.getPropertyValue("font-size");
let addFontSize = 0;
// rem 函数
export const setRem = () => {
  // 设计稿一般都是以375的宽度
  let baseSizeNumber: any = baseSize.split("px");
  const scale = document.documentElement.clientWidth / 375;
  //   document.documentElement.style.fontSize = Number(baseSize[0]) + "px";
  // 设置页面根节点字体大小（“Math.min(scale, 2)” 指最高放大比例为2，可根据实际业务需求调整）
  document.documentElement.style.fontSize = (Number(baseSizeNumber[0]) + addFontSize) * Math.min(scale, 2) + "px";
  let infoHtmlSize = Number(baseSizeNumber[0]) + addFontSize + "px";
  // console.log(`${Number(baseSizeNumber[0]) + addFontSize}px`);
  $(".h5ContentHtml").find("p").find("span").css("fontSize", infoHtmlSize);
  // console.log(infoHtmlSize);
};
export const addRem = () => {
  if (addFontSize <= 20) {
    addFontSize += 2;
    setRem();
  }
};
export const reduceRem = () => {
  if (addFontSize >= 2) {
    addFontSize -= 2;
    setRem();
  }
};
export const clearRem = () => {
  addFontSize = 0;
  setRem();
};
