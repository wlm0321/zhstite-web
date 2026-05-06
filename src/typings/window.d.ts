declare global {
  interface Navigator {
    msSaveOrOpenBlob: (blob: Blob, fileName: string) => void;
    browserLanguage: string;
  }
  interface Window {
    /// 标识，用来区分是不是嵌入在原生里面
    WebViewJavascriptBridge: any;
    WVJBCallbacks: any;
    webkit: any;
    android: any;
    showFontSize: any;
    ztOpenOtherApp: any;
    downURLApp: any;
    signCodeApp: any;
    addSizeRem: Function;
    reduceRem: Function;
    /// 方法，用来给原生调用，响应js端的回调
    callbackFun: (callbackFunction: string, callBackFucName: string) => void;
    handleMessage: any;
  }
}

export {};
