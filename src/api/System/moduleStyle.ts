import request from "@/utils/request";

// 组件样式列表
export function componentStyleList() {
  return request({
    url: "/api/home/organize/web/component/styleList",
    method: "POST"
  });
}
// 组件列表
export function componentList(data: any) {
  return request({
    url: "/api/home/organize/web/component/list",
    method: "POST",
    data
  });
}
// 组件编辑
export function componentEdit(data: any) {
  return request({
    url: "/api/home/organize/web/component/edit",
    method: "POST",
    data
  });
}
