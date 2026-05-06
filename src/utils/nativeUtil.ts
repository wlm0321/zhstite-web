/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-16 17:34:20
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-17 09:35:12
 * @Description:
 * @FilePath: \ztportal-web\src\utils\nativeUtil.ts
 *
 */
//新建 appBridge.js
//ios 公共方法
export const AppJavascriptBridgeIOS = (callback: (arg0: any) => any) => {
  if (window.WebViewJavascriptBridge) {
    return callback(window.WebViewJavascriptBridge);
  }
  if (window.WVJBCallbacks) {
    return window.WVJBCallbacks.push(callback);
  }
  window.WVJBCallbacks = [callback];
  let WVJBIframe = document.createElement("iframe");
  WVJBIframe.style.display = "none";
  WVJBIframe.src = "wvjbscheme://__BRIDGE_LOADED__";
  document.documentElement.appendChild(WVJBIframe);
  setTimeout(() => {
    document.documentElement.removeChild(WVJBIframe);
  }, 0);
};
