import request from "@/utils/request";

// 我所在公司列表
export function myCompanyList() {
  return request({
    url: "/api/home/common/myCompanyList",
    method: "POST",
    noLoading: true
  });
}
// 我所在公司下部门列表（不含项目部）
export function myCompanyOrganizeList() {
  return request({
    url: "/api/home/common/myCompanyOrganizeList",
    method: "POST",
    noLoading: true
  });
}

// 会议地点列表
export function meetingPlaceList(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingPlace/list",
    method: "POST",
    data
  });
}
// 会议地点列表（20240606换新）传accesscode
export function meetingPlaceScopList(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingPlace/scopList",
    method: "POST",
    data
  });
}
// 会议地点新增
export function meetingPlaceAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingPlace/add",
    method: "POST",
    data
  });
}
// 会议地点编辑
export function meetingPlaceEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingPlace/edit",
    method: "POST",
    data
  });
}
// 会议地点删除
export function meetingPlaceDelete(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingPlace/delete",
    method: "POST",
    data
  });
}

/**--------------------------------------------------设备维护/**-------------------------------------------------- */
// 会议设备列表
export function meetingEquipmentlist(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingEquipment/list",
    method: "POST",
    data
  });
}
// 会议设备新增
export function meetingEquipmentAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingEquipment/add",
    method: "POST",
    data
  });
}
// 会议设备编辑
export function meetingEquipmentEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingEquipment/edit",
    method: "POST",
    data
  });
}
// 会议设备删除
export function meetingEquipmentDelete(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingEquipment/delete",
    method: "POST",
    data
  });
}
/**--------------------------------------------------会议室管理/**-------------------------------------------------- */
// 会议室列表
export function meetingRoomList(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRoom/list",
    method: "POST",
    data
  });
}
// 视频会议房间列表
export function lineMeetingRoomList(data: any) {
  return request({
    url: "/api/meeting/organize/h5/lineMeetingRoom/list",
    method: "POST",
    data
  });
}
// 会议室新增
export function meetingRoomAdd(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRoom/add",
    method: "POST",
    data
  });
}
// 会议室编辑
export function meetingRoomEdit(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRoom/edit",
    method: "POST",
    data
  });
}
// 会议室删除
export function meetingRoomDelete(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRoom/delete",
    method: "POST",
    data
  });
}
/**--------------------------------------------------会议列表/**-------------------------------------------------- */
// 会议列表新增
export function meetingRecordAdd(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRecord/add",
    method: "POST",
    data
  });
}
// 会议室新增查询会议室列表
export function meetingRoomChoicelist(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRoom/choicelist",
    method: "POST",
    data
  });
}
// 会议列表列表
export function meetingRecordList(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRecord/list",
    method: "POST",
    data
  });
}
// 会议列表列表 h5
export function meetingh5RecordList(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRecord/list",
    method: "POST",
    data
  });
}
// 会议列表详情
export function meetingRecordInfo(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRecord/info",
    method: "POST",
    data
  });
}
// 会议记录详情 h5
export function meetingRecordh5Info(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRecord/info",
    method: "POST",
    data
  });
}
// 会议列表删除
export function meetingRecordDelete(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRecord/delete",
    method: "POST",
    data
  });
}
// 会议列表删除 h5
export function meetingRecordH5Delete(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRecord/delete",
    method: "POST",
    data
  });
}
// 会议列表撤销
export function meetingRecordCancel(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRecord/cancel",
    method: "POST",
    data
  });
}
// 会议列表撤销h5
export function meetingRecordH5Cancel(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRecord/cancel",
    method: "POST",
    data
  });
}
/**--------------------------------------------------会议日程/**-------------------------------------------------- */
// 会议日程列表
export function meetingRecordSchedule(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRecord/schedule",
    method: "POST",
    data
  });
}
// 会议日程 会议室列表
export function meetingRecordRoomList() {
  return request({
    url: "/api/meeting/organize/web/meetingRecord/room/list",
    method: "POST"
  });
}
/**--------------------------------------------------会议签到/**-------------------------------------------------- */
// 会议签到记录列表
export function meetingRecordSingList(data: any) {
  return request({
    url: "/api/meeting/organize/web/meetingRecord/sing/list",
    method: "POST",
    data
  });
}
// 我有权限的门户单位列表（包含集团）
export function myScopePortalAndRootOrganizes() {
  return request({
    url: "/api/home/common/myScopePortalAndRootOrganizes",
    method: "POST"
  });
}
// 会议签到记录列表 H5
export function meetingSignRecordList(data: any) {
  return request({
    url: "/api/meeting/h5/organize/meetingSignRecord/list",
    method: "POST",
    data
  });
}
// 会议签到 H5
export function meetingSignRecordSign(data: any) {
  return request({
    url: "/api/meeting/h5/organize/meetingSignRecord/sign",
    method: "POST",
    data
  });
}
// 会议 签到详情 H5
export function meetingSignRecordSignInfo(data: any) {
  return request({
    url: "/api/meeting/h5/organize/meetingSignRecord/sign/info",
    method: "POST",
    data
  });
}
// 0902 新增会议日程
/**--------------------------------------------------会议日程/**-------------------------------------------------- */
// 会议 签到详情 H5
export function meetingRecordh5Schedule(data: any) {
  return request({
    url: "/api/meeting/organize/h5/meetingRecord/schedule",
    method: "POST",
    data
  });
}
