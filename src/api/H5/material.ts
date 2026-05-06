/*
 * @Author: zhangdi mkdeeee@gmail.com
 * @Date: 2023-12-14 10:22:36
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2023-12-23 13:45:01
 * @Description:
 * @FilePath: /ztportal-web/src/api/H5/material.ts
 *
 */
import request from "@/utils/request";

// 物资管理汇总
export function h5Collect() {
  return request({
    url: "/api/office/organize/h5/substanceCollect/collect",
    method: "POST",
    noLoading: true
  });
}
// 供应商列表
export function h5SupplierList() {
  return request({
    url: "/api/office/organize/h5/substanceSupplier/list",
    method: "POST",
    noLoading: true
  });
}
// 仓库列表
export function h5WarehouseList() {
  return request({
    url: "/api/office/organize/h5/substanceWarehouse/list",
    method: "POST",
    noLoading: true
  });
}
// 领用部门列表
export function h5OrganizeList() {
  return request({
    url: "/api/office/organize/h5/substanceStock/organize/list",
    method: "POST",
    noLoading: true
  });
}
// 商品列表
export function h5GoodsList() {
  return request({
    url: "/api/office/organize/web/substanceStock/goods/list",
    method: "POST",
    noLoading: true
  });
}
// 物资库存列表（无数据）
export function h5SubstanceStockListNoData() {
  return request({
    url: "/api/office/organize/h5/substanceStock/list",
    method: "POST",
    noLoading: true
  });
}
// 物资库存列表
export function h5SubstanceStockList(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceStock/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 领用人列表
export function h5StaffList(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceStock/staff/list",
    method: "POST",
    noLoading: true,
    data
  });
}
// 入库
export function h5PutInStock(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceStock/putInStock",
    method: "POST",
    noLoading: true,
    data
  });
}
// 出库
export function h5StockRemoval(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceStock/stockRemoval",
    method: "POST",
    noLoading: true,
    data
  });
}
// 供应商添加
export function h5SupplierAdd(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceSupplier/add",
    method: "POST",
    noLoading: true,
    data
  });
}
// 供应商详情
export function h5SupplierInfo(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceSupplier/info",
    method: "POST",
    noLoading: true,
    data
  });
}
// 供应商编辑
export function h5SupplierEdit(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceSupplier/edit",
    method: "POST",
    noLoading: true,
    data
  });
}
// 供应商删除
export function h5SupplierDelete(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceSupplier/delete",
    method: "POST",
    noLoading: true,
    data
  });
}
// 仓库添加
export function h5WarehouseAdd(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceWarehouse/add",
    method: "POST",
    noLoading: true,
    data
  });
}
// 仓库详情
export function h5WarehouseInfo(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceWarehouse/info",
    method: "POST",
    noLoading: true,
    data
  });
}
// 仓库编辑
export function h5WarehouseEdit(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceWarehouse/edit",
    method: "POST",
    noLoading: true,
    data
  });
}
// 仓库删除
export function h5WarehouseDelete(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceWarehouse/delete",
    method: "POST",
    noLoading: true,
    data
  });
}

// 商品添加
export function h5GoodsAdd(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceGoods/add",
    method: "POST",
    noLoading: true,
    data
  });
}
// 商品详情
export function h5GoodsInfo(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceGoods/info",
    method: "POST",
    noLoading: true,
    data
  });
}
// 商品编辑
export function h5GoodsEdit(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceGoods/edit",
    method: "POST",
    noLoading: true,
    data
  });
}
// 商品删除
export function h5GoodsDelete(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceGoods/delete",
    method: "POST",
    noLoading: true,
    data
  });
}
// 库存动态列表
export function dynamicList(data: any) {
  return request({
    url: "/api/office/organize/h5/substanceStock/dynamic/list",
    method: "POST",
    noLoading: true,
    data
  });
}
