import request from "@/utils/request";

// 司机列表
export function driverList(data: any) {
  return request({
    url: "/api/meeting/organize/web/driver/list",
    method: "POST",
    data
  });
}
// 司机新增
export function driverAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/driver/add",
    method: "POST",
    data
  });
}
// 司机批量新增
export function driverBatchAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/driver/batchAdd",
    method: "POST",
    data
  });
}
// 司机取消
export function driverCancel(data: any) {
  return request({
    url: "/api/meeting/organize/web/driver/cancel",
    method: "POST",
    data
  });
}
// 我所在公司列表
export function myCompanyList() {
  return request({
    url: "/api/home/common/myCompanyList",
    method: "POST"
  });
}
// 司机选 车辆列表
export function driverCarList(data: any) {
  return request({
    url: "/api/meeting/organize/web/driver/car/list",
    method: "POST",
    data
  });
}
// 分配车辆
export function assignmentCar(data: any) {
  return request({
    url: "/api/meeting/organize/web/driver/assignmentCar",
    method: "POST",
    data
  });
}
