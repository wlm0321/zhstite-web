import request from "@/utils/request";

// 通讯地址列表(有层级)
export function levelList(data: any) {
  return request({
    url: "/api/home/organize/web/mailingAddress/levelList",
    method: "POST",
    data
  });
}
// 通讯地址新增
export function mailingAddressAdd(data: any) {
  return request({
    url: "/api/home/organize/web/mailingAddress/add",
    method: "POST",
    data
  });
}
// 通讯地址编辑
export function mailingAddressEdit(data: any) {
  return request({
    url: "/api/home/organize/web/mailingAddress/edit",
    method: "POST",
    data
  });
}
// 通讯地址删除
export function mailingAddressDelete(data: any) {
  return request({
    url: "/api/home/organize/web/mailingAddress/delete",
    method: "POST",
    data
  });
}
