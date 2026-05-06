/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-04 14:27:59
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 16:25:27
 * @Description:
 * @FilePath: \ztportal-web\src\api\System\visibleConfiguration\index.ts
 *
 */
import request from "@/utils/request";
//员工可见配置列表
export const staffVisibleConfigList = (data: any) => {
  return request({ url: "/api/home/organize/web/staffVisibleConfig/list", method: "POST", data });
};
//员工可见配置 新增
export const staffVisibleConfigEdit = (data: any) => {
  return request({ url: "/api/home/organize/web/staffVisibleConfig/edit", method: "POST", data });
};
//员工可见配置 编辑
export const staffVisibleConfigAdd = (data: any) => {
  return request({ url: "/api/home/organize/web/staffVisibleConfig/add", method: "POST", data });
};
//员工可见配置 删除
export const staffVisibleConfigDelete = (data: any) => {
  return request({ url: "/api/home/organize/web/staffVisibleConfig/delete", method: "POST", data });
};
//门户单位列表（不含权限）
export const portalOrganizes = () => {
  return request({ url: "/api/home/common/portalOrganizes", method: "POST", noLoading: true });
};
