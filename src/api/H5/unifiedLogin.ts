import request from "@/utils/request";

// 第三方 验证码获取
export function unifiedLoginCaptcha(data: any) {
  return request({
    url: "/api/home/organize/h5/unifiedLogin/captcha",
    method: "POST",
    noLoading: true,
    data
  });
}
// 第三方 验证码登录
export function unifiedLoginLogin(data: any) {
  return request({
    url: "/api/home/organize/h5/unifiedLogin/login",
    method: "POST",
    noLoading: true,
    data
  });
}
