/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wlm 962157073@qq.com
 * @LastEditTime: 2025-06-16 15:16:45
 * @Description:
 * @FilePath: \ztportal-web\src\utils\request.ts
 *
 */
import axios from "axios";
import { ElMessage, ElMessageBox } from "element-plus";
import Cookies from "js-cookie";
import { tryHideFullScreenLoading, showFullScreenLoading, showH5Loading, endH5Loading } from "@/config/serviceLoading";
import { getToken, getH5Token } from "@/utils/cookies";
import { ifPc } from "@/utils/index";
import { useUserStore } from "@/store/modules/user";
const confirmStatus = ref(false);
export default (config: any) => {
  // 创建axios实例
  const service: any = axios.create({
    baseURL: import.meta.env.VITE_APP_BASE_API as string,
    // 超时
    timeout: 50000,
    transformRequest: [
      function (data) {
        // Do whatever you want to transform the data
        let ret = "";
        // for (const it in data) {
        //   ret += encodeURIComponent(it) + '=' + encodeURIComponent(data[it]) + '&'
        // }
        let params = data;
        for (const key in params) {
          const newKey = encodeURIComponent(key);
          // 检查value值 如果值为数组或对象 先转成Json字符串 再传值
          let newValue = "";
          if (typeof data[key] === "object" && data[key] !== null && data[key] !== undefined) {
            // console.log('监测到对象元素' + key)
            newValue = encodeURIComponent(JSON.stringify(data[key]));
          } else {
            newValue = encodeURIComponent(data[key]);
          }
          ret += newKey + "=" + newValue + "&";
        }

        ret = ret.substring(0, ret.length - 1);
        return ret;
      }
    ]
  });
  // 请求拦截器
  service.interceptors.request.use(
    (config: any) => {
      // if (!(config.url.includes("portal-sso") || config.url.includes("portal-user"))) {
      //   config.url = `/mes${config.url}`;
      // }
      // let environment =  navigator.userAgent
      // if()
      let flag = ifPc();
      if (flag) {
        // 移动端
        config.headers["apptype"] = 101;
        config.headers["clienttype"] = 103;
        config.headers["Authorization"] = "Bearer " + getH5Token() || "";
      } else {
        //企业web端
        config.headers["apptype"] = 101;
        config.headers["clienttype"] = 100;
        config.headers["Authorization"] = "Bearer " + getToken() || "";
      }
      // 当前请求不需要显示 loading，在 api 服务中通过指定的第三个参数: { noLoading: true } 来控制
      let isH5Api = config.url.includes("h5");
      if (window.location.hash === "#/h5/metting/mettingAdd") {
        isH5Api = true;
      }
      isH5Api ? showH5Loading() : config.noLoading || showFullScreenLoading();
      // config.headers["apptype"] = "Bearer " + getToken() || "";
      config.headers["Content-Type"] = "application/x-www-form-urlencoded";
      if (config.method && config.method.toLowerCase() === "get") {
        config.data = true;
      }
      return config;
    },
    (error: any) => {
      return Promise.reject(error);
    }
  );
  // 响应拦截器
  service.interceptors.response.use(
    (response: any) => {
      ElMessageBox.close();
      const code = response.data?.code;
      let isH5Api = response.config.url.includes("h5");
      if (window.location.hash === "#/h5/metting/mettingAdd") {
        isH5Api = true;
      }
      isH5Api ? endH5Loading() : tryHideFullScreenLoading();
      // console.log(response && response.status === 200);
      if (response && response.status === 200) {
        if (code === 40001) {
          if (!confirmStatus.value) {
            confirmStatus.value = true;
            ElMessageBox.confirm("登录状态已过期，您可以继续留在该页面，或者重新登录", "系统提示", {
              confirmButtonText: "重新登录",
              cancelButtonText: "取消",
              type: "warning"
            })
              .then(() => {
                // 调用退出登录接口
                useUserStore().FedLogOut();
                window.location.href = "/#/login";
              })
              .finally(() => {
                confirmStatus.value = false;
              });
          }
        } else if (code === 40002) {
          let flag = ifPc();
          if (flag) {
            Cookies.set("zti-cookie", response.data.message);
          } else {
            Cookies.set("authorization", response.data.message);
          }
          service(config);
          return response.data;
          //token失效 无感获取token 存进去
          // ElMessageBox.confirm("登录状态已过期，您可以继续留在该页面，或者重新登录", "系统提示", {
          //   confirmButtonText: "重新登录",
          //   cancelButtonText: "取消",
          //   type: "warning"
          // }).then(() => {
          //   // 调用退出登录接口
          //   useUserStore().FedLogOut();
          //   window.location.href = "/#/login";
          // });
          // useUserStore().FedLogOut();
          // window.location.href = "/#/login";
        } else if (code === 50003) {
          // 扫码登录失效
          return response.data;
        } else if (code === 60100) {
          // h5 不是签到人员
          return response.data;
        } else if (code !== 20000) {
          // console.log(response.data.message);
          ElMessage.closeAll();
          ElMessage({
            message: response.data.message,
            type: "error",
            duration: 5 * 1000
          });
          return response.data;
        } else {
          return response.data;
        }
      } else if (response && response.status === 403) {
        // deleteToken();
        // res && message.error(res && res.message);
        ElMessage({
          message: response.data.message,
          type: "error",
          duration: 5 * 1000
        });
        return Promise.reject(response.data);
      } else {
        return ElMessage({
          message: response.data.message || "网络错误",
          type: "error",
          duration: 5 * 1000
        });
      }
    },
    (error: any) => {
      tryHideFullScreenLoading();
      ElMessage({
        message: error.message,
        type: "error",
        duration: 5 * 1000
      });
      return Promise.reject(error.message);
    }
  );
  return service(config);
};
