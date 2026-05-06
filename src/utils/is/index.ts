/**
 * @description: 判断值是否是照片
 */
export function isImage(val: string) {
  return /\.(jpg|jpeg|png|gif|webp|bmp)$/i.test(val);
}
export function is(val: unknown, type: string) {
  // console.log(val);
  // console.log(Object.prototype.toString.call(val));
  return Object.prototype.toString.call(val) === `[object ${type}]`;
}

/**
 * @description:  是否为函数
 */
export function isFunction<T = Function>(val: unknown): val is T {
  return is(val, "Function");
}

/**
 * @description: 是否已定义
 */
export const isDef = <T = unknown>(val?: T): val is T => {
  return typeof val !== "undefined";
};

/**
 * @description: 是否未定义
 */
export const isUnDef = <T = unknown>(val?: T): val is T => {
  return !isDef(val);
};

/**
 * @description: 是否为对象
 */
export const isObject = (val: any): val is Record<any, any> => {
  return val !== null && is(val, "Object");
};

/**
 * @description:  是否为时间
 */
export function isDate(val: unknown): val is Date {
  return is(val, "Date");
}

/**
 * @description:  是否为数值
 */
export function isNumber(val: unknown): val is number {
  return is(val, "Number");
}
/**
 * @description:  正则是否为数值
 */
export function isRegNumber(val: string) {
  let numRegex = /^[0-9]+$/;
  return numRegex.test(val);
}

/**
 * @description:  是否为AsyncFunction
 */
export function isAsyncFunction<T = any>(val: unknown): val is Promise<T> {
  return is(val, "AsyncFunction");
}

/**
 * @description:  是否为promise
 */
export function isPromise<T = any>(val: unknown): val is Promise<T> {
  return is(val, "Promise") && isObject(val) && isFunction(val.then) && isFunction(val.catch);
}

/**
 * @description:  是否为字符串
 */
export function isString(val: unknown): val is string {
  return is(val, "String");
}

/**
 * @description:  是否为boolean类型
 */
export function isBoolean(val: unknown): val is boolean {
  return is(val, "Boolean");
}

/**
 * @description:  是否为数组
 */
export function isArray(val: any): val is Array<any> {
  return val && Array.isArray(val);
}

/**
 * @description: 是否客户端
 */
export const isClient = () => {
  return typeof window !== "undefined";
};

/**
 * @description: 是否为浏览器
 */
export const isWindow = (val: any): val is Window => {
  return typeof window !== "undefined" && is(val, "Window");
};

/**
 * @description: 是否为 element 元素
 */
export const isElement = (val: unknown): val is Element => {
  return isObject(val) && !!val.tagName;
};

/**
 * @description: 是否为 null
 */
export function isNull(val: unknown): val is null {
  return val === null;
}

/**
 * @description: 是否为 null || undefined
 */
export function isNullOrUnDef(val: unknown): val is null | undefined {
  return isUnDef(val) || isNull(val);
}

/**
 * @description: 是否为 16 进制颜色
 */
export const isHexColor = (str: string) => {
  return /^#?([0-9A-Fa-f]{3}|[0-9A-Fa-f]{6})$/.test(str);
};
/**
 * @description: 是否为微信
 */
export const isWeixin = () => {
  let userAgent = navigator.userAgent.toLowerCase();
  return userAgent.indexOf("micromessenger") !== -1;
};
/**
 * @description: 是否为ios还是安卓 ios || android
 */
export const isIosOrAndroid = () => {
  let userAgent = navigator.userAgent.toLowerCase();
  let isiOS = !!userAgent.match(/\(i[^;]+;( U;)? CPU.+Mac OS X/);
  let iPhone = userAgent.indexOf("iPhone") > -1 || userAgent.indexOf("Mac") > -1;
  let isAndroid = userAgent.indexOf("Android") > -1 || userAgent.indexOf("Adr") > -1;
  if (/(iPhone|iPad|iPod|iOS)/i.test(userAgent) || isiOS || iPhone) {
    //ios
    return "ios";
  } else if (/(Android)/i.test(userAgent) || isAndroid) {
    //android
    return "android";
  }
};
export const finishActivity = (val: { show: boolean }) => {
  let userAgent = navigator.userAgent;
  //android终端
  //ios终端
  let isiOS = !!userAgent.match(/\(i[^;]+;( U;)? CPU.+Mac OS X/);
  let iPhone = userAgent.indexOf("iPhone") > -1 || userAgent.indexOf("Mac") > -1;
  let isAndroid = userAgent.indexOf("Android") > -1 || userAgent.indexOf("Adr") > -1;

  if (/(iPhone|iPad|iPod|iOS)/i.test(userAgent) || isiOS || iPhone) {
    //ios
    // console.log(" 我是ios");
    //这里是和IOS商量好的写法，调用IOS的finishActivity方法
    try {
      window.webkit.messageHandlers.showFontSize.postMessage(JSON.stringify(val));
    } catch (error) {
      console.log("WKWebView post message");
    }
  } else if (/(Android)/i.test(userAgent) || isAndroid) {
    //android
    // console.log("我是android");
    // if (window.WebViewJavascriptBridge) {
    //   window.WebViewJavascriptBridge.callHandler("showFontSize", val);
    // } else {
    //   window.android.showFontSize(val);
    // }
    if (window.android && window.android.showFontSize) {
      window.android.showFontSize(JSON.stringify(val));
    }
    // window.android.showFontSize(JSON.stringify(val));
    // window.WebViewJavascriptBridge.callHandler.showFontSize(val);
    //这里是和安卓商量好的写法，调用安卓的finishActivity方法
    // android.finishActivity();
  }
};
// 传下载url
export const passDownloadURL = (val: { url: string }) => {
  let userAgent = navigator.userAgent;
  //android终端
  //ios终端
  let isiOS = !!userAgent.match(/\(i[^;]+;( U;)? CPU.+Mac OS X/);
  let iPhone = userAgent.indexOf("iPhone") > -1 || userAgent.indexOf("Mac") > -1;
  let isAndroid = userAgent.indexOf("Android") > -1 || userAgent.indexOf("Adr") > -1;

  if (/(iPhone|iPad|iPod|iOS)/i.test(userAgent) || isiOS || iPhone) {
    //ios
    //这里是和IOS商量好的写法，调用IOS的downURLApp方法
    try {
      window.webkit.messageHandlers.downURLApp.postMessage(val);
    } catch (error) {
      console.log("WKWebView post message");
    }
  } else if (/(Android)/i.test(userAgent) || isAndroid) {
    window.android.downURLApp(val);
  }
};
// 传签到码url(下到相册)
export const passSignCodeURL = (val: { url: string }) => {
  let userAgent = navigator.userAgent;
  //android终端
  //ios终端
  let isiOS = !!userAgent.match(/\(i[^;]+;( U;)? CPU.+Mac OS X/);
  let iPhone = userAgent.indexOf("iPhone") > -1 || userAgent.indexOf("Mac") > -1;
  let isAndroid = userAgent.indexOf("Android") > -1 || userAgent.indexOf("Adr") > -1;

  if (/(iPhone|iPad|iPod|iOS)/i.test(userAgent) || isiOS || iPhone) {
    //ios
    //这里是和IOS商量好的写法，调用IOS的signCodeApp方法
    try {
      window.webkit.messageHandlers.signCodeApp.postMessage(val);
    } catch (error) {
      console.log("WKWebView post message");
    }
  } else if (/(Android)/i.test(userAgent) || isAndroid) {
    console.log(val, "android");
    window.android.signCodeApp(val);
  }
};
// 客户端唤醒 其他app
export const openOtherApp = (val: string) => {
  let userAgent = navigator.userAgent;
  //android终端
  //ios终端
  let isiOS = !!userAgent.match(/\(i[^;]+;( U;)? CPU.+Mac OS X/);
  let iPhone = userAgent.indexOf("iPhone") > -1 || userAgent.indexOf("Mac") > -1;
  let isAndroid = userAgent.indexOf("Android") > -1 || userAgent.indexOf("Adr") > -1;

  if (/(iPhone|iPad|iPod|iOS)/i.test(userAgent) || isiOS || iPhone) {
    //ios
    //这里是和IOS商量好的写法，调用IOS的ztOpenOtherApp方法
    try {
      window.webkit.messageHandlers.ztOpenOtherApp.postMessage(val);
    } catch (error) {
      console.log("WKWebView post message");
    }
  } else if (/(Android)/i.test(userAgent) || isAndroid) {
    window.android.ztOpenOtherApp(val);
  }
};
export const iosInputHandle = () => {
  //移动端软键盘问题
  // 判断是否是ios
  var ua = navigator.userAgent;
  console.log(!!ua.match(/\(i[^;]+;( U;)? CPU.+Mac OS X/));
  if (!!ua.match(/\(i[^;]+;( U;)? CPU.+Mac OS X/)) {
    let flag = false;
    let pageBackNormFunc: string | number | NodeJS.Timeout | undefined;
    document.body.addEventListener("focusin", () => {
      // 软键盘弹起事件
      flag = true;
      pageBackNormFunc && clearTimeout(pageBackNormFunc);
    });
    document.body.addEventListener("focusout", () => {
      // 软键盘关闭事件
      if (flag) {
        pageBackNormFunc = setTimeout(function () {
          // 当键盘收起的时候让页面回到原始位置
          window.scrollTo({ top: 0, left: 0, behavior: "smooth" });
        }, 200);
      }
      flag = false;
    });
  } else {
    let originHeight = document.documentElement.clientHeight || document.body.clientHeight;
    window.addEventListener(
      "resize",
      function () {
        var resizeHeight = document.documentElement.clientHeight || document.body.clientHeight;
        if (originHeight < resizeHeight) {
          console.log("Android 键盘收起啦！");
          // Android 键盘收起后操作
          // 修复小米浏览器下，输入框依旧被输入法遮挡问题
          // if (judgeDeviceType.isMiuiBrowser) {
          // document.body.style.marginBottom = "0px";
          // }
        } else {
          window.scrollTo({ top: 0, left: 0, behavior: "smooth" });
        }
        originHeight = resizeHeight;
      },
      false
    );
  }
};
