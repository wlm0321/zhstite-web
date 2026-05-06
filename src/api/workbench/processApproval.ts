import request from "@/utils/request";

// 用户可发起的流程列表（有层级）---index首页
export function myWorkflowTierList() {
  return request({
    url: "/api/bpm/common/myWorkflowTierList",
    method: "POST",
    noLoading: true
  });
}

// 用户可管理的流程类型列表
export function myManagerWorkflowTypeList() {
  return request({
    url: "/api/bpm/organize/web/bpm/myManagerWorkflowTypeList",
    method: "POST",
    noLoading: true
  });
}
// 图标配置列表
export function myManagerWorkflowList(data: any) {
  return request({
    url: "/api/bpm/organize/web/bpm/myManagerWorkflowList",
    method: "POST",
    data
  });
}
// 流程图标保存
export function saveIcon(data: any) {
  return request({
    url: "/api/bpm/organize/web/bpm/saveIcon",
    method: "POST",
    data
  });
}
