import request from "@/utils/request";

// 枚举列表
// 102:验证码类型,103:汽车颜色,104:专车标识,105:汽车类型
export function enumsList(data: any) {
  return request({
    url: "/api/meeting/common/enums",
    method: "POST",
    data,
    noLoading: true
  });
}
// 我所在公司列表
export function myCompanyList() {
  return request({
    url: "/api/home/common/myCompanyList",
    method: "POST",
    noLoading: true
  });
}
// 我的用车-列表
export function myUseCarList(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/myUseCar/list",
    method: "POST",
    data
  });
}
// 我的用车-申请用车
export function myUseCarAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/myUseCar/add",
    method: "POST",
    data
  });
}
// 我的用车-编辑
export function myUseCarEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/myUseCar/edit",
    method: "POST",
    data
  });
}
// 我的用车-删除
export function myUseCarDel(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/myUseCar/delete",
    method: "POST",
    data
  });
}
// 我的用车-撤销申请
export function myUseCarWithdrawnApply(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/myUseCar/withdrawnApply",
    method: "POST",
    data
  });
}
// 我的用车-重新提交
export function myUseCarRecommit(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/myUseCar/recommit",
    method: "POST",
    data
  });
}
// <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
// 车务管理-列表
export function dispatchCarList(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/list",
    method: "POST",
    data
  });
}
// 车务管理-新增派车
export function dispatchCarAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/add",
    method: "POST",
    data
  });
}
// 车务管理-编辑派车
export function dispatchCarEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/edit",
    method: "POST",
    data
  });
}
// 车务管理-删除派车
export function dispatchCarDel(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/delete",
    method: "POST",
    data
  });
}
// 车务管理-撤销派车
export function dispatchCarTaskRecession(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/taskRecession",
    method: "POST",
    data
  });
}
// 车务管理-派车审批
export function dispatchCarApproval(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/approval",
    method: "POST",
    data
  });
}
// 车务管理-详情
export function dispatchCarInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/info",
    method: "POST",
    data
  });
}
// 车务管理-车辆列表
export function dispatchDialogCarList() {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/car/list",
    method: "POST",
    noLoading: true
  });
}
// 车务管理-司机列表
export function dispatchDialogDriverList() {
  return request({
    url: "/api/meeting/organize/web/dispatchCar/driver/list",
    method: "POST",
    noLoading: true
  });
}
// 车务管理-审批配置
export function carApprovalSet(data: any) {
  return request({
    url: "/api/meeting/organize/web/approvalSet/approvalSet",
    method: "POST",
    data
  });
}
// 车务管理-审批配置列表
export function carApprovalSetList() {
  return request({
    url: "/api/meeting/organize/web/approvalSet/fullList",
    method: "POST"
  });
}

// 车辆新增
export function carAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/car/add",
    method: "POST",
    data
  });
}
// 车辆列表
export function carList(data: any) {
  return request({
    url: "/api/meeting/organize/web/car/list",
    method: "POST",
    data
  });
}
// 车辆详情
export function carInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/car/info",
    method: "POST",
    data
  });
}
// 车辆编辑
export function carEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/car/edit",
    method: "POST",
    data
  });
}
// 车辆删除
export function carDel(data: any) {
  return request({
    url: "/api/meeting/organize/web/car/delete",
    method: "POST",
    data
  });
}

// 维修保养
//#region
//车辆管理-维修保养-列表
export function carMaintenanceList(data: any) {
  return request({
    url: "/api/meeting/organize/web/carMaintenance/list",
    method: "POST",
    data
  });
}
//车辆管理-维修保养-详情
export function carMaintenanceInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/carMaintenance/info",
    method: "POST",
    data
  });
}
//车辆管理-维修保养-审批
export function carMaintenanceApproval(data: any) {
  return request({
    url: "/api/meeting/organize/web/carMaintenance/approval",
    method: "POST",
    data
  });
}
//车辆管理-维修保养-新增
export function carMaintenanceAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/carMaintenance/add",
    method: "POST",
    data
  });
}
//车辆管理-维修保养-新增 车辆列表
export function carMaintenanceCarList() {
  return request({
    url: "/api/meeting/organize/web/carMaintenance/car/list",
    method: "POST"
  });
}
//车辆管理-维修保养-新增 司机列表
export function carMaintenanceDriverList() {
  return request({
    url: "/api/meeting/organize/web/carMaintenance/driver/list",
    method: "POST"
  });
}
//车辆管理-维修保养-新增 合作公司列表
export function carMaintenanceCooperateCompanyList() {
  return request({
    url: "/api/meeting/organize/web/carMaintenance/cooperateCompany/list",
    method: "POST"
  });
}
//#endregion

// 加油申请
//#region
//车辆管理-加油申请-列表
export function carRefuelList(data: any) {
  return request({
    url: "/api/meeting/organize/web/carRefuel/list",
    method: "POST",
    data
  });
}
//车辆管理-加油申请-详情
export function carRefuelInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/carRefuel/info",
    method: "POST",
    data
  });
}
//车辆管理-加油申请-编辑
export function carRefuelEdit(data: any) {
  return request({
    url: " /api/meeting/organize/web/carRefuel/edit",
    method: "POST",
    data
  });
}
//车辆管理-加油申请-审批
export function carRefuelApproval(data: any) {
  return request({
    url: "/api/meeting/organize/web/carRefuel/approval",
    method: "POST",
    data
  });
}
//车辆管理-加油申请-新增
export function carRefuelAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/carRefuel/add",
    method: "POST",
    data
  });
}
//车辆管理-加油申请-删除
export function carRefuelDel(data: any) {
  return request({
    url: "/api/meeting/organize/web/carRefuel/delete",
    method: "POST",
    data
  });
}
//车辆管理-加油申请-导入
export function carRefuelImport(data: any) {
  return request({
    url: "/api/meeting/organize/web/carRefuel/importListForHistory",
    method: "POST",
    data
  });
}
//车辆管理-加油申请-新增-车辆列表
export function carRefuelCarList() {
  return request({
    url: "/api/meeting/organize/web/carRefuel/car/list",
    method: "POST"
  });
}
//车辆管理-加油申请-新增-司机列表
export function carRefuelDriverList() {
  return request({
    url: "/api/meeting/organize/web/carRefuel/driver/list",
    method: "POST"
  });
}
//#endregion

// 保险记录
//#region
//车辆管理-保险记录-列表
export function carInsuranceList(data: any) {
  return request({
    url: "/api/meeting/organize/web/carInsurance/list",
    method: "POST",
    data
  });
}
//车辆管理-保险记录-新增
export function carInsuranceAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/carInsurance/add",
    method: "POST",
    data
  });
}
//车辆管理-保险记录-编辑
export function carInsuranceEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/carInsurance/edit",
    method: "POST",
    data
  });
}
//车辆管理-保险记录-编辑
export function carInsuranceDel(data: any) {
  return request({
    url: "/api/meeting/organize/web/carInsurance/delete",
    method: "POST",
    data
  });
}
//车辆管理-保险记录-详情
export function carInsuranceInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/carInsurance/info",
    method: "POST",
    data
  });
}
//车辆管理-保险记录-新增-车辆列表
export function carInsuranceCarList() {
  return request({
    url: "/api/meeting/organize/web/carInsurance/car/list",
    method: "POST",
    noLoading: true
  });
}
//#endregion

// 其他申请
//#region
//车辆其他列表
export function carOtherItem(data: any) {
  return request({
    url: "/api/meeting/organize/web/carOtherItem/list",
    method: "POST",
    data
  });
}
//车辆其他详情
export function carOtherItemInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/carOtherItem/info",
    method: "POST",
    data
  });
}
//车辆其他审批
export function carOtherItemApproval(data: any) {
  return request({
    url: "/api/meeting/organize/web/carOtherItem/approval",
    method: "POST",
    data
  });
}
//车辆其他新增
export function carOtherItemAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/carOtherItem/add",
    method: "POST",
    data
  });
}
//车辆其他
export function carOtherItemEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/carOtherItem/edit",
    method: "POST",
    data
  });
}
//车辆其他新增 车辆列表
export function carOtherItemCarList() {
  return request({
    url: "/api/meeting/organize/web/carOtherItem/car/list",
    method: "POST"
  });
}
//车辆其他新增 司机列表
export function carOtherItemDriverList() {
  return request({
    url: "/api/meeting/organize/web/carOtherItem/driver/list",
    method: "POST"
  });
}
//#endregion

// 合作公司
//#region
// 合作公司列表
export function cooperateCompanyList(data: any) {
  return request({
    url: "/api/meeting/organize/web/cooperateCompany/list",
    method: "POST",
    data
  });
}
export function cooperateCompanyAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/cooperateCompany/add",
    method: "POST",
    data
  });
}
export function cooperateCompanyDel(data: any) {
  return request({
    url: "/api/meeting/organize/web/cooperateCompany/delete",
    method: "POST",
    data
  });
}
export function cooperateCompanyInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/cooperateCompany/info",
    method: "POST",
    data
  });
}
export function cooperateCompanyEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/cooperateCompany/edit",
    method: "POST",
    data
  });
}
//#endregion

// 出车核销(司机上报)
//#region
// 司机上报列表
export function driverReportList(data: any) {
  return request({
    url: "/api/meeting/organize/web/driverReport/list",
    method: "POST",
    data
  });
}
// 司机上报删除
export function driverReportDel(data: any) {
  return request({
    url: "/api/meeting/organize/web/driverReport/delete",
    method: "POST",
    data
  });
}
// 司机上报详情
export function driverReportInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/driverReport/info",
    method: "POST",
    data
  });
}
// 司机上报确认
export function driverReportConfirm(data: any) {
  return request({
    url: "/api/meeting/organize/web/driverReport/confirm",
    method: "POST",
    data
  });
}
// 司机上报批量确认
export function driverReportBatchConfirm(data: any) {
  return request({
    url: "/api/meeting/organize/web/driverReport/batchConfirm",
    method: "POST",
    data
  });
}
// 司机上报导出记录
export function driverReportExportList(data: any) {
  return request({
    url: "/api/meeting/organize/web/driverReport/exportList",
    method: "POST",
    data
  });
}
//#endregion
