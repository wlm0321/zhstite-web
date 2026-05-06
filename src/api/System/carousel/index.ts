import request from "@/utils/request";

// 轮播图列表
export function bannerList(data: any) {
  return request({
    url: "/api/home/organize/web/banner/list",
    method: "POST",
    data
  });
}
// 轮播图编辑
export function bannerEdit(data: any) {
  return request({
    url: "/api/home/organize/web/banner/edit",
    method: "POST",
    data
  });
}
// 轮播图详情
export function bannerInfo(data: any) {
  return request({
    url: "/api/home/organize/web/banner/info",
    method: "POST",
    data
  });
}
// 轮播图删除
export function bannerDelete(data: any) {
  return request({
    url: "/api/home/organize/web/banner/delete",
    method: "POST",
    data
  });
}
// 轮播图新增
export function bannerAdd(data: any) {
  return request({
    url: "/api/home/organize/web/banner/add",
    method: "POST",
    data
  });
}
