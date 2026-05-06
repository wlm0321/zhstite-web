/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-14 16:43:40
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-03 11:53:49
 * @Description:
 * @FilePath: \ztportal-web\src\api\login.ts
 *
 */
import request from "@/utils/request";

// 登录方法
export function login(data: any) {
  // sessionStorage.removeItem("systemName");
  return request({
    url: "/api/home/organize/web/auth/login",
    method: "POST",
    data
  });
}
// 验证码获取
export function captcha(data: any) {
  return request({
    url: "/api/home/organize/web/auth/captcha",
    method: "POST",
    data,
    noLoading: true
  });
}
// 验证码重置密码
export function forgetPasswordApi(data: any) {
  return request({
    url: "/api/home/organize/web/auth/forgetPassword",
    method: "POST",
    data,
    noLoading: true
  });
}
// 重置密码
export function resetPassword(data: any) {
  return request({
    url: "/api/home/organize/web/auth/resetPassword",
    method: "POST",
    data,
    noLoading: true
  });
}
// 获取当前登录用户所有按钮权限
export const getPermBtm = () => {
  return request({
    url: "/portal-user/system/user/menuList",
    noLoading: true
  });
};

// 获取用户详细信息
export function getInfo() {
  return request({
    url: "/api/home/organize/web/auth/info",
    method: "POST",
    noLoading: true
  });
}
// 二维码登录临时码
export function temporaryCode() {
  return request({
    url: "/api/home/organize/web/auth/temporaryCode",
    method: "POST",
    noLoading: true
  });
}
// 二维码登录
export function codeLogin(data: any) {
  return request({
    url: "/api/home/organize/web/auth/codeLogin",
    method: "POST",
    data,
    noLoading: true
  });
}
// 退出方法
export function logout() {
  return request({
    url: "/portal-sso/web/logout",
    method: "post",
    noLoading: true
  });
}
// 个人基本信息设置
export function authEdit(data: any) {
  return request({
    url: "/api/home/organize/web/auth/edit",
    method: "POST",
    data,
    noLoading: true
  });
}
// 用户配置表详情
export function userConfigInfo() {
  return request({
    url: "/api/home/organize/web/userConfig/info",
    method: "post",
    noLoading: true
  });
}
// 用户配置表编辑
export function userConfigEdit(data: any) {
  return request({
    url: "/api/home/organize/web/userConfig/edit",
    method: "post",
    data,
    noLoading: true
  });
}
