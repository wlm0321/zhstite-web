import request from "@/utils/request";

// 我所在门户列表列表
export function h5OrganizeList() {
  return request({
    url: "/api/news/organize/h5/fileNotice/portalAndRootOrganize/list",
    method: "POST",
    noLoading: true
  });
}
// 文件通知列表
export function h5FileNoticeList(data: any) {
  return request({
    url: "/api/news/organize/h5/fileNotice/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 文件通知详情
export function h5FileNoticeInfo(data: any) {
  return request({
    url: "/api/news/organize/h5/fileNotice/info",
    method: "POST",
    noLoading: true,
    data
  });
}
