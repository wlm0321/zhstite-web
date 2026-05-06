import request from "@/utils/request";

// 总部出差动态新增
export function h5businessTripAdd(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTrip/add",
    method: "POST",
    noLoading: true,
    data
  });
}
// 总部出差动态列表
export function h5businessTripList(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTrip/list",
    method: "POST",
    data
  });
}
// 总部出差动态删除
export function h5businessTripDel(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTrip/delete",
    method: "POST",
    noLoading: true,
    data
  });
}
// 总部出差动态编辑
export function h5businessTripEdit(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTrip/edit",
    method: "POST",
    noLoading: true,
    data
  });
}
// 总部出差动态详情
export function h5businessTripInfo(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTrip/info",
    method: "POST",
    noLoading: true,
    data
  });
}
// 经营机构出差动态新增
export function h5businessTripTeamAdd(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTripTeam/add",
    method: "POST",
    noLoading: true,
    data
  });
}
// 经营机构出差动态列表
export function h5businessTripTeamList(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTripTeam/list",
    method: "POST",
    data
  });
}
// 经营机构出差动态删除
export function h5businessTripTeamDel(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTripTeam/delete",
    method: "POST",
    noLoading: true,
    data
  });
}
// 经营机构出差动态详情
export function h5businessTripTeamInfo(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTripTeam/info",
    method: "POST",
    noLoading: true,
    data
  });
}
// 经营机构出差动态编辑
export function h5businessTripTeamEdit(data: any) {
  return request({
    url: "/api/news/organize/h5/businessTripTeam/edit",
    method: "POST",
    noLoading: true,
    data
  });
}
