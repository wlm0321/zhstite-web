import request from "@/utils/request";

// 门户主题列表
export function portalThemeList() {
  return request({
    url: "/api/home/organize/web/portal/themeList",
    method: "POST"
  });
}
// 门户布局列表
export function portalLayoutList() {
  return request({
    url: "/api/home/organize/web/portal/layoutList",
    method: "POST"
  });
}
