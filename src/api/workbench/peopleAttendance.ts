import request from "@/utils/request";
/**----------------------------------------------考勤班次接口-------------------------------------------------------- */
// 考勤班次列表
export function attendanceShiftList(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceShift/list",
    method: "POST",
    data
  });
}
// 考勤班次新增
export function attendanceShiftAdd(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceShift/add",
    method: "POST",
    data
  });
}
// 考勤班次删除
export function attendanceShiftDelete(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceShift/delete",
    method: "POST",
    data
  });
}
// 考勤班次详情
export function attendanceShiftInfo(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceShift/info",
    method: "POST",
    data
  });
}
// 考勤班次编辑
export function attendanceShiftEdit(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceShift/edit",
    method: "POST",
    data
  });
}
/**----------------------------------------------考勤组接口-------------------------------------------------------- */
// 人员查询
export function staffScopList(data: any) {
  return request({
    url: "/api/home/organize/web/staff/scopList",
    method: "POST",
    data,
    noLoading: true
  });
}
// 列表
export function attendanceGroupList(data: any, load: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceGroup/list",
    method: "POST",
    data,
    ...load
  });
}
// 详情
export function attendanceGroupInfo(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceGroup/info",
    method: "POST",
    data
  });
}

// 新增
export function attendanceGroupAdd(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceGroup/add",
    method: "POST",
    data
  });
}
// 新增
export function attendanceGroupEdit(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceGroup/edit",
    method: "POST",
    data
  });
}
// 删除
export function attendanceGroupDelete(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceGroup/delete",
    method: "POST",
    data
  });
}
// 今日考勤概览
export function todayStatistic(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceStatistic/todayStatistic",
    method: "POST",
    data
  });
}
// 月考勤统计
export function statistic(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceStatistic/statistic",
    method: "POST",
    data
  });
}
// 考勤记录列表
export function attendanceRecordList(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceRecord/list",
    method: "POST",
    data
  });
}
// 日考勤列表
export function dailyAttendanceList(data: any) {
  return request({
    url: "/api/attendance/organize/web/dailyAttendance/list",
    method: "POST",
    data
  });
}
// 每日考勤汇总
export function dailyAttendanceDayList(data: any) {
  return request({
    url: "/api/attendance/organize/web/dailyAttendance/dayList",
    method: "POST",
    data
  });
}
// 每日考勤汇总导出
export function dayListExport(data: any) {
  return request({
    url: "/api/attendance/organize/web/dailyAttendance/dayListExport",
    method: "POST",
    data
  });
}
// 月考勤统计导出
export function statisticExport(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceStatistic/statisticExport",
    method: "POST",
    data
  });
}
// 月考勤每日统计导出
export function statisticExportForMonth(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceStatistic/statisticExportForMonth",
    method: "POST",
    data
  });
}
// 原始记录导出
export function originalExport(data: any) {
  return request({
    url: "/api/attendance/organize/web/attendanceRecord/export",
    method: "POST",
    data
  });
}
