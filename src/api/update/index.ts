import request from "@/utils/request";

// 版本更新列表
export function versionUpdateList() {
  return request({
    url: "/api/home/organize/web/versionUpdate/list",
    method: "POST"
    // data
  });
}
// 版本更新新增
export function versionUpdateAdd(data: any) {
  return request({
    url: "/api/home/organize/web/versionUpdate/add",
    method: "POST",
    data
  });
}
// 版本更新删除
export function versionUpdateDel(data: any) {
  return request({
    url: "/api/home/organize/web/versionUpdate/delete",
    method: "POST",
    data
  });
}
// 版本更新详情
export function versionUpdateInfo(data: any) {
  return request({
    url: "/api/home/organize/web/versionUpdate/info",
    method: "POST",
    data
  });
}
// 版本更新编辑
export function versionUpdateEdit(data: any) {
  return request({
    url: "/api/home/organize/web/versionUpdate/edit",
    method: "POST",
    data
  });
}
