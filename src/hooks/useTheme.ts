/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-01-17 14:44:15
 * @Description:
 * @FilePath: \ztportal-web\src\hooks\useTheme.ts
 *
 */
import { storeToRefs } from "pinia";
import { Theme } from "./interface";
import { ElMessage } from "element-plus";
import { DEFAULT_PRIMARY } from "@/config";
import { useGlobalStore } from "@/store/modules/global";
import { getLightColor, getDarkColor } from "@/utils/color";
import { asideTheme, AsideThemeType } from "@/styles/theme/aside";
import { nextDefaultHome } from "@/router/modules/dynamicRouter";
// import mittBus from "@/utils/mittBus";
// 预定义主题颜色
// const colorList: Record<string, themeColorList> = {
//   groupHome: {
//     primary: DEFAULT_PRIMARY,
//     textColor: "#ffffff"
//   },
//   configurationSystem: {
//     // 后台  白黑
//     primary: DEFAULT_PRIMARY,
//     textColor: "#333333"
//   },
//   // 个人工作台
//   workbench: {
//     primary: globalStore.globalColor as string,
//     textColor: "#333333"
//   },
//   // 工作台配置
//   workbenchSystem: {
//     primary: globalStore.globalColor as string,
//     textColor: "#ffffff"
//   },
//   //单位门户
//   companyPortal: {
//     primary: globalStore.globalColor as string,
//     textColor: "#333333"
//   },
//   //个人信息
//   information: {
//     primary: DEFAULT_PRIMARY,
//     textColor: "#ffffff"
//   },
//   //消息
//   message: {
//     primary: DEFAULT_PRIMARY,
//     textColor: "#ffffff"
//   }
// };

// const layoutOptions: Recordable<string> = {
//   // 布局模式 (纵向：vertical | 经典：classic | 横向：transverse | 分栏：columns)
//   groupHome: "transverse", //
//   information: "transverse", // 个人信息
//   message: "transverse", //消息列表
//   configurationSystem: "classic", //后台管理
//   workbenchSystem: "classic", // 工作台配置
//   workbench: "classic", //个人工作台
//   companyPortal: "classic" //个人工作台
// };

/**
 * @description 全局主题 hooks
 * */
export const useTheme = () => {
  const globalStore = useGlobalStore();
  const { primary, isDark, isGrey, isWeak, asideInverted, layout, defaultRouter } = storeToRefs(globalStore);

  // 切换暗黑模式 ==> 并带修改主题颜色、侧边栏颜色
  const switchDark = () => {
    const body = document.documentElement as HTMLElement;
    if (isDark.value) body.setAttribute("class", "dark");
    else body.setAttribute("class", "");
    changePrimary(primary.value);
    setAsideTheme();
  };

  // 修改主题颜色
  const changePrimary = (val: string | null, textVal: string | null = "#ffffff") => {
    if (!val) {
      val = DEFAULT_PRIMARY;
      ElMessage({ type: "success", message: `主题颜色已重置为 ${DEFAULT_PRIMARY}` });
    }
    if (defaultRouter.value === "configurationSystem") {
      //后台管理系统 底白 字蓝
      globalStore.setGlobalState("headerBkColor", "#ffffff");
    } else {
      //其他 个人工作台 门户 跟着主题色走
      globalStore.setGlobalState("headerBkColor", val);
    }
    // 计算主题颜色变化
    document.documentElement.style.setProperty("--el-color-primary", val);
    document.documentElement.style.setProperty("--el-menu-text-color", textVal);
    document.documentElement.style.setProperty(
      "--el-color-primary-dark-2",
      isDark.value ? `${getLightColor(val, 0.2)}` : `${getDarkColor(val, 0.3)}`
    );
    for (let i = 1; i <= 9; i++) {
      const primaryColor = isDark.value ? `${getDarkColor(val, i / 10)}` : `${getLightColor(val, i / 10)}`;
      document.documentElement.style.setProperty(`--el-color-primary-light-${i}`, primaryColor);
    }
    globalStore.setGlobalState("primary", val);
    globalStore.setGlobalState("textPrimay", textVal);
  };

  // 灰色和弱色切换
  const changeGreyOrWeak = (type: Theme.GreyOrWeakType, value: boolean) => {
    const body = document.body as HTMLElement;
    if (!value) return body.removeAttribute("style");
    const styles: Record<Theme.GreyOrWeakType, string> = {
      grey: "filter: grayscale(1)",
      weak: "filter: invert(80%)"
    };
    body.setAttribute("style", styles[type]);
    const propName = type === "grey" ? "isWeak" : "isGrey";
    globalStore.setGlobalState(propName, false);
  };

  // 设置侧边栏样式 ==> light、inverted、dark
  const setAsideTheme = () => {
    // 默认所有侧边栏为 light 模式
    let type: AsideThemeType = "light";
    // transverse 布局下菜单栏为 inverted 模式
    if (layout.value == "transverse") type = "inverted";
    // 侧边栏反转色目前只支持在 vertical 布局模式下生效
    if (layout.value == "vertical" && asideInverted.value) type = "inverted";
    // 侧边栏 dark 模式
    if (isDark.value) type = "dark";
    const theme = asideTheme[type!];
    // Object.entries() 方法返回一个给定对象自身可枚举属性的键值对数组。
    for (const [key, value] of Object.entries(theme)) {
      document.documentElement.style.setProperty(key, value);
    }
  };

  // init theme
  const initTheme = () => {
    switchDark();
    if (isGrey.value) changeGreyOrWeak("grey", true);
    if (isWeak.value) changeGreyOrWeak("weak", true);
  };
  // const reload: Function = inject("reload") as Function;
  const configurationSystem = async (val: string) => {
    await nextDefaultHome("/" + val);
    // 路由跳转 处理
  };
  return {
    initTheme,
    switchDark,
    changePrimary,
    changeGreyOrWeak,
    setAsideTheme,
    configurationSystem
  };
};
