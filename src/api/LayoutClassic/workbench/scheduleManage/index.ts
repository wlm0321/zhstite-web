import request from "@/utils/request";

// 日程记录列表
export function scheduleRecordList(data: any) {
  return request({ url: "/api/schedules/organize/web/scheduleRecord/list", method: "POST", data });
}
// 日程记录新增
export function scheduleRecordAdd(data: any) {
  return request({ url: "/api/schedules/organize/web/scheduleRecord/add", method: "POST", data });
}
// 日程记录详情
export function scheduleRecordInfo(data: any) {
  return request({ url: "/api/schedules/organize/web/scheduleRecord/info", method: "POST", data, noLoading: true });
}
// 日程记录删除
export function scheduleRecordDelete(data: any) {
  return request({ url: "/api/schedules/organize/web/scheduleRecord/delete", method: "POST", data });
}
