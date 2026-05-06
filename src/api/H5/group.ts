import request from "@/utils/request";

// 集团总部下的一级组织
export function h5OrganizeList(data: any) {
  return request({
    url: "/api/news/organize/h5/groupInformation/tab/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// // 文件通知列表
export function h5groupInformation(data: any) {
  return request({
    url: "/api/news/organize/h5/groupInformation/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 集团信息详情
export function h5groupInformationInfo(data: any) {
  return request({
    url: "/api/news/organize/h5/groupInformation/info",
    method: "POST",
    noLoading: true,
    data
  });
}
