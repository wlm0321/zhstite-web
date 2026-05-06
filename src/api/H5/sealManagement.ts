import request from "@/utils/request";

// 用印申请记录列表
export function h5SealApplyRecordList(data: any) {
  return request({
    url: "/api/office/organize/h5/sealApplyRecord/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 用印申请记录详情
export function h5SealApplyRecordInfo(data: any) {
  return request({
    url: "/api/office/organize/h5/sealApplyRecord/info",
    method: "POST",
    noLoading: true,
    data
  });
}
