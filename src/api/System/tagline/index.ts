import request from "@/utils/request";

// 宣传语列表
export function sloganList(data: any) {
  return request({
    url: "/api/home/organize/web/slogan/list",
    method: "POST",
    data
  });
}
// 宣传语新增
export function sloganAdd(data: any) {
  return request({
    url: "/api/home/organize/web/slogan/add",
    method: "POST",
    data
  });
}
// 宣传语编辑
export function sloganEdit(data: any) {
  return request({
    url: "/api/home/organize/web/slogan/edit",
    method: "POST",
    data
  });
}
// 宣传语详情
export function sloganInfo(data: any) {
  return request({
    url: "/api/home/organize/web/slogan/info",
    method: "POST",
    data
  });
}
// 宣传语删除
export function sloganDelete(data: any) {
  return request({
    url: "/api/home/organize/web/slogan/delete",
    method: "POST",
    data
  });
}
