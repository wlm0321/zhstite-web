import request from "@/utils/request";

// 帮助中心文档列表
export function helpCenterAttachList(data: any) {
  return request({
    url: "/api/home/organize/web/helpCenterAttach/list",
    method: "POST",
    data
  });
}
//帮助中心文档新增
export function helpCenterAttachAdd(data: any) {
  return request({
    url: "/api/home/organize/web/helpCenterAttach/add",
    method: "POST",
    data
  });
}
//帮助中心文档删除
export function helpCenterAttachDelete(data: any) {
  return request({
    url: "/api/home/organize/web/helpCenterAttach/delete",
    method: "POST",
    data
  });
}
