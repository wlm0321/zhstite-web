import request from "@/utils/request";

// 我的工单列表
export function h5WorkOrderList(data: any) {
  return request({
    url: "/api/office/organize/h5/workOrder/list",
    method: "POST",
    data
  });
}
// 工单详情
export function h5WorkOrderInfo(data: any) {
  return request({
    url: "/api/office/organize/h5/workOrder/info",
    method: "POST",
    data
  });
}
// 提交工单
export function h5WorkOrderAdd(data: any) {
  return request({
    url: "/api/office/organize/h5/workOrder/add",
    method: "POST",
    data
  });
}
// 工单取消
export function h5WorkOrderCancel(data: any) {
  return request({
    url: "/api/office/organize/h5/workOrder/cancel",
    method: "POST",
    data
  });
}
// 工单删除
export function h5WorkOrderDel(data: any) {
  return request({
    url: "/api/office/organize/h5/workOrder/delete",
    method: "POST",
    data
  });
}
