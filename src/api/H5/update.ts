import request from "@/utils/request";

// 版本更新列表
export function h5VersionUpdateList(data: any) {
  return request({
    url: "/api/home/organize/h5/versionUpdate/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 版本更新详情
export function h5VersionUpdateInfo(data: any) {
  return request({
    url: "/api/home/organize/h5/versionUpdate/info",
    method: "POST",
    noLoading: true,
    data
  });
}
