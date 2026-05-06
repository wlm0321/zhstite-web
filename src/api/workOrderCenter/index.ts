import request from "@/utils/request";

// 工单-工作台
// 添加工单
export function addOrder(data: any) {
  return request({
    url: "/api/office/organize/web/workbench/add",
    method: "POST",
    data
  });
}
// 工单处理
export function handelOrder(data: any) {
  return request({
    url: "/api/office/organize/web/workbench/deal",
    method: "POST",
    data
  });
}
// 工单完结
export function finishOrder(data: any) {
  return request({
    url: "/api/office/organize/web/workbench/finish",
    method: "POST",
    data
  });
}
// 工单详情
export function orderInfo(data: any) {
  return request({
    url: "/api/office/organize/web/workOrder/info",
    method: "POST",
    data
  });
}
// 最新工单列表
export function newOrderList(data: any) {
  return request({
    url: "/api/office/organize/web/workbench/new/list",
    method: "POST",
    data
  });
}
// 待完结工单列表
export function dealOrderList(data: any) {
  return request({
    url: "/api/office/organize/web/workbench/deal/list",
    method: "POST",
    data
  });
}

// 工单-我的工单
// 我的工单列表
export function myOrderList(data: any) {
  return request({
    url: "/api/office/organize/web/myWorkOrder/list",
    method: "POST",
    data
  });
}
// 提交工单
export function myWorkOrderAdd(data: any) {
  return request({
    url: "/api/office/organize/web/myWorkOrder/add",
    method: "POST",
    data
  });
}
// 取消工单
export function myWorkOrderCancel(data: any) {
  return request({
    url: "/api/office/organize/web/myWorkOrder/cancel",
    method: "POST",
    data
  });
}
// 删除工单
export function myWorkOrderDel(data: any) {
  return request({
    url: "/api/office/organize/web/myWorkOrder/delete",
    method: "POST",
    data
  });
}

// 工单管理
// 工单列表
export function orderManageList(data: any) {
  return request({
    url: "/api/office/organize/web/workOrder/list",
    method: "POST",
    data
  });
}
// 提交工单
export function workOrderAdd(data: any) {
  return request({
    url: "/api/office/organize/web/workOrder/add",
    method: "POST",
    data
  });
}
