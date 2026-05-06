import request from "@/utils/request";

// 默认门户列表
export function portalDefaulList() {
  return request({
    url: "/api/home/organize/web/portal/defaulList",
    method: "POST"
  });
}
// 组织页
export function myScopePortalAndRootOrganizes(data: any) {
  return request({
    url: "/api/home/common/myScopePortalAndRootOrganizes",
    method: "POST",
    data
  });
}
// 组织编辑
export function organizeEdit(data: any) {
  return request({
    url: "/api/home/organize/web/organize/edit",
    method: "POST",
    data
  });
}
