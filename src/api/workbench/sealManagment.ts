/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-29 16:27:37
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-12-07 09:55:33
 * @Description:
 * @FilePath: \ztportal-web\src\api\workbench\sealManagment.ts
 *
 */
import request from "@/utils/request";

// 管理-印章管理列表
export function sealManagementList(data: any) {
  return request({
    url: "/api/office/organize/web/sealManagement/list",
    method: "POST",
    data
  });
}
// 管理-印章管理新增
export function sealManagementAdd(data: any) {
  return request({
    url: "/api/office/organize/web/sealManagement/add",
    method: "POST",
    data
  });
}
// 管理-印章管理编辑
export function sealManagementEdit(data: any) {
  return request({
    url: "/api/office/organize/web/sealManagement/edit",
    method: "POST",
    data
  });
}
// 管理-印章管理删除
export function sealManagementDelete(data: any) {
  return request({
    url: "/api/office/organize/web/sealManagement/delete",
    method: "POST",
    data
  });
}
// type 印章类别列表
export function officeSealTypeList(data: any) {
  return request({
    url: "/api/office/organize/web/sealType/list",
    method: "POST",
    data
  });
}
// 用印申请记录列表
export function sealApplyRecordList(data: any) {
  return request({
    url: "/api/office/organize/web/sealApplyRecord/list",
    method: "POST",
    data
  });
}
// 用印申请记录详情
export function sealApplyRecordInfo(data: any) {
  return request({
    url: "/api/office/organize/web/sealApplyRecord/info",
    method: "POST",
    data
  });
}
// 印章类别新增
export function sealTypeAdd(data: any) {
  return request({
    url: "/api/office/organize/web/sealType/add",
    method: "POST",
    data
  });
}
// 印章类别编辑
export function sealTypeEdit(data: any) {
  return request({
    url: "/api/office/organize/web/sealType/edit",
    method: "POST",
    data
  });
}
// 印章类别删除
export function sealTypeDelete(data: any) {
  return request({
    url: "/api/office/organize/web/sealType/delete",
    method: "POST",
    data
  });
}
// 印章位置列表
export function sealPositionList(data: any) {
  return request({
    url: "/api/office/organize/web/sealPosition/list",
    method: "POST",
    data
  });
}
// 印章位置新增
export function sealPositionAdd(data: any) {
  return request({
    url: "/api/office/organize/web/sealPosition/add",
    method: "POST",
    data
  });
}
// 印章位置编辑
export function sealPositionEdit(data: any) {
  return request({
    url: "/api/office/organize/web/sealPosition/edit",
    method: "POST",
    data
  });
}
// 印章位置删除
export function sealPositionDelete(data: any) {
  return request({
    url: "/api/office/organize/web/sealPosition/delete",
    method: "POST",
    data
  });
}

// 用印事项分类统计
export function sealReportFormMatteList(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/matte/list",
    method: "POST",
    data
  });
}
// 用印事项分类统计导出
export function sealReportFormMatteExport(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/matte/export",
    method: "POST",
    data
  });
}
// 用印合同分类统计
export function sealReportFormContractList(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/contract/list",
    method: "POST",
    data
  });
}
// 用印合同分类统计导出
export function sealReportFormContractExport(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/contract/export",
    method: "POST",
    data
  });
}
// 建设公章授权表
export function sealJsAuthList(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/sealJsAuthList",
    method: "POST",
    data
  });
}
// 建设公章授权表导出
export function sealJsAuthExport(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/sealJsAuthList",
    method: "POST",
    data
  });
}
// 用印统计表
export function statistics(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/statistics",
    method: "POST",
    data
  });
}
// 用印统计表导出
export function statisticsExport(data: any) {
  return request({
    url: "/api/office/organize/web/seal/reportForm/statistics/export",
    method: "POST",
    data
  });
}
