/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-13 11:14:39
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-06-07 14:17:45
 * @Description:
 * @FilePath: \ztportal-web\src\config\serviceLoading.ts
 *
 */
import { ElLoading } from "element-plus";
import { closeToast, showLoadingToast } from "vant";
/* 全局请求 loading */
let loadingInstance: ReturnType<typeof ElLoading.service>;
let svg = `<svg version="1.1" id="Layer_1" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" x="0px" y="0px"
width="24px" height="30px" viewBox="0 0 24 30" style="enable-background:new 0 0 50 50;" xml:space="preserve">
<rect x="0" y="10" width="4" height="10" fill="#333" opacity="0.2">
 <animate attributeName="opacity" attributeType="XML" values="0.2; 1; .2" begin="0s" dur="0.6s" repeatCount="indefinite" />
 <animate attributeName="height" attributeType="XML" values="10; 20; 10" begin="0s" dur="0.6s" repeatCount="indefinite" />
 <animate attributeName="y" attributeType="XML" values="10; 5; 10" begin="0s" dur="0.6s" repeatCount="indefinite" />
</rect>
<rect x="8" y="10" width="4" height="10" fill="#333"  opacity="0.2">
 <animate attributeName="opacity" attributeType="XML" values="0.2; 1; .2" begin="0.15s" dur="0.6s" repeatCount="indefinite" />
 <animate attributeName="height" attributeType="XML" values="10; 20; 10" begin="0.15s" dur="0.6s" repeatCount="indefinite" />
 <animate attributeName="y" attributeType="XML" values="10; 5; 10" begin="0.15s" dur="0.6s" repeatCount="indefinite" />
</rect>
<rect x="16" y="10" width="4" height="10" fill="#333"  opacity="0.2">
 <animate attributeName="opacity" attributeType="XML" values="0.2; 1; .2" begin="0.3s" dur="0.6s" repeatCount="indefinite" />
 <animate attributeName="height" attributeType="XML" values="10; 20; 10" begin="0.3s" dur="0.6s" repeatCount="indefinite" />
 <animate attributeName="y" attributeType="XML" values="10; 5; 10" begin="0.3s" dur="0.6s" repeatCount="indefinite" />
</rect>
</svg>`;
/**
 * @description 开启 Loading
 * */
const startLoading = () => {
  if (needLoadingRequestCount === 0) {
    loadingInstance = ElLoading.service({
      fullscreen: true,
      lock: true,
      spinner: svg,
      text: "加载中"
    });
  }
};

/**
 * @description 结束 Loading
 * */
const endLoading = () => {
  loadingInstance.close();
};

/**
 * @description 显示全屏加载
 * */
let needLoadingRequestCount = 0;
export const showFullScreenLoading = () => {
  if (needLoadingRequestCount === 0) {
    startLoading();
  }
  needLoadingRequestCount++;
};

/**
 * @description 隐藏全屏加载
 * */
export const tryHideFullScreenLoading = () => {
  if (needLoadingRequestCount <= 0) return;
  needLoadingRequestCount--;
  if (needLoadingRequestCount === 0) {
    endLoading();
  }
};
/**
 * @description 显示h5加载提示
 * */
export const showH5Loading = () => {
  showLoadingToast({
    message: "加载中...",
    forbidClick: true
  });
};

/**
 * @description 结束h5 Loading
 * */
export const endH5Loading = () => {
  closeToast();
};
