import * as $math from "mathjs";
import { isArray, isObject } from "@/utils/is";
import enums from "@/utils/enums";
import { cloneDeep } from "lodash";
import { PiniaStore } from "@/store/modules";
import { useGlobalStore } from "@/store/modules/global";
import GetHomeData from "../store/modules/getData/menu.json";
import { systemRouter } from "@/router/modules/systemRouter";
import { workbenchRouter } from "@/router/modules/personPortalRouter";
import { mobileRouter } from "@/router/modules/mobileRouter";
import { workOrderRouter } from "@/router/modules/workOrderRouter";
import { helpRouter } from "@/router/modules/helpRouter";
import { useAuthStore } from "@/store/modules/auth";
import { useUserStore } from "@/store/modules/user";
import { DEFAULT_PRIMARY } from "@/config";
import { ElMessage, ElNotification } from "element-plus";
import { getLightColor, getDarkColor } from "@/utils/color";
import { TreeKey } from "element-plus/es/components/tree/src/tree.type";
import axios from "axios";
// import { enumsType } from "@/hooks/interface";
/**
 * @description 获取localStorage
 * @param {String} key Storage名称
 * @returns {String}
 */
export function localGet(key: string) {
  const value = window.localStorage.getItem(key);
  try {
    return JSON.parse(window.localStorage.getItem(key) as string);
  } catch (error) {
    return value;
  }
}

/**
 * @description 存储localStorage
 * @param {String} key Storage名称
 * @param {*} value Storage值
 * @returns {void}
 */
export function localSet(key: string, value: any) {
  window.localStorage.setItem(key, JSON.stringify(value));
}

/**
 * @description 清除localStorage
 * @param {String} key Storage名称
 * @returns {void}
 */
export function localRemove(key: string) {
  window.localStorage.removeItem(key);
}

/**
 * @description 清除所有localStorage
 * @returns {void}
 */
export function localClear() {
  window.localStorage.clear();
}

/**
 * @description 判断数据类型
 * @param {*} val 需要判断类型的数据
 * @returns {String}
 */
export function isType(val: any) {
  if (val === null) return "null";
  if (typeof val !== "object") return typeof val;
  else return Object.prototype.toString.call(val).slice(8, -1).toLocaleLowerCase();
}

/**
 * @description 生成唯一 uuid
 * @returns {String}
 */
export function generateUUID() {
  let uuid = "";
  for (let i = 0; i < 32; i++) {
    let random = (Math.random() * 16) | 0;
    if (i === 8 || i === 12 || i === 16 || i === 20) uuid += "-";
    uuid += (i === 12 ? 4 : i === 16 ? (random & 3) | 8 : random).toString(16);
  }
  return uuid;
}

/**
 * 判断两个对象是否相同
 * @param {Object} a 要比较的对象一
 * @param {Object} b 要比较的对象二
 * @returns {Boolean} 相同返回 true，反之 false
 */
export function isObjectValueEqual(a: { [key: string]: any }, b: { [key: string]: any }) {
  if (!a || !b) return false;
  let aProps = Object.getOwnPropertyNames(a);
  let bProps = Object.getOwnPropertyNames(b);
  if (aProps.length != bProps.length) return false;
  for (let i = 0; i < aProps.length; i++) {
    let propName = aProps[i];
    let propA = a[propName];
    let propB = b[propName];
    if (!b.hasOwnProperty(propName)) return false;
    if (propA instanceof Object) {
      if (!isObjectValueEqual(propA, propB)) return false;
    } else if (propA !== propB) {
      return false;
    }
  }
  return true;
}

/**
 * @description 生成随机数
 * @param {Number} min 最小值
 * @param {Number} max 最大值
 * @returns {Number}
 */
export function randomNum(min: number, max: number): number {
  let num = Math.floor(Math.random() * (min - max) + max);
  return num;
}

/**
 * @description 获取当前时间对应的提示语
 * @returns {String}
 */
export function getTimeState() {
  let timeNow = new Date();
  let hours = timeNow.getHours();
  if (hours >= 6 && hours <= 10) return `早上好 ⛅`;
  if (hours >= 10 && hours <= 14) return `中午好 🌞`;
  if (hours >= 14 && hours <= 18) return `下午好 🌞`;
  if (hours >= 18 && hours <= 24) return `晚上好 🌛`;
  if (hours >= 0 && hours <= 6) return `凌晨好 🌛`;
}

/**
 * @description 获取浏览器默认语言
 * @returns {String}
 */
export function getBrowserLang() {
  let browserLang = navigator.language ? navigator.language : navigator.browserLanguage;
  let defaultBrowserLang = "";
  if (["cn", "zh", "zh-cn"].includes(browserLang.toLowerCase())) {
    defaultBrowserLang = "zh";
  } else {
    defaultBrowserLang = "en";
  }
  return defaultBrowserLang;
}

/**
 * @description 使用递归扁平化菜单 一维数组，方便添加动态路由
 * @param {Array} menuList 菜单列表
 * @returns {Array}
 */
export function getFlatMenuList(menuList: Menu.MenuOptions[]): Menu.MenuOptions[] {
  let newMenuList: Menu.MenuOptions[] = cloneDeep(menuList);
  return newMenuList.flatMap(item => [item, ...(item.children ? getFlatMenuList(item.children) : [])]);
}
/**
 * @description 使用递归扁平化菜单 一维数组，方便添加动态路由
 * @param {Array} treeList 菜单列表
 * @returns {Array}
 */
export function getTreeLis(treeList: any) {
  let newTreeList: any = cloneDeep(treeList);
  return newTreeList.flatMap((item: any) => [item, ...(item.childrens ? getTreeLis(item.childrens) : [])]);
}
/**
 * @description 使用递归过滤出需要渲染在左侧菜单的列表 (需剔除 isHide == true 的菜单)
 * @param {Array} menuList 菜单列表
 * @returns {Array}
 * */
export function getShowMenuList(menuList: Menu.MenuOptions[]) {
  const userStore = useUserStore();
  const { userInfo } = storeToRefs(userStore);
  let newMenuList: Menu.MenuOptions[] = JSON.parse(JSON.stringify(menuList));
  if (userInfo.value.type === 105) {
    //临时人员账号只有流程审批这一个菜单 0419
    newMenuList = newMenuList.filter((item: any) => item.path === "/workbench/processApproval");
  }
  return newMenuList.filter((item: any) => {
    item.children?.length && (item.children = getShowMenuList(item.children));
    return !item.meta?.isHide && ((item.code && userInfo.value.accessCodes?.includes(item.code)) || !item.code);
  });
}

/**
 * @description 使用递归找出所有面包屑存储到 pinia/vuex 中
 * @param {Array} menuList 菜单列表
 * @param {Array} parent 父级菜单
 * @param {Object} result 处理后的结果
 * @returns {Object}
 */
export const getAllBreadcrumbList = (menuList: Menu.MenuOptions[], parent = [], result: { [key: string]: any } = {}) => {
  for (const item of menuList) {
    result[item.path] = [...parent, item];
    if (item.children) getAllBreadcrumbList(item.children, result[item.path], result);
  }
  return result;
};

/**
 * @description 使用递归处理路由菜单 path，生成一维数组 (第一版本地路由鉴权会用到，该函数暂未使用)
 * @param {Array} menuList 所有菜单列表
 * @param {Array} menuPathArr 菜单地址的一维数组 ['**','**']
 * @returns {Array}
 */
export function getMenuListPath(menuList: Menu.MenuOptions[], menuPathArr: string[] = []): string[] {
  for (const item of menuList) {
    if (typeof item === "object" && item.path) menuPathArr.push(item.path);
    if (item.children?.length) getMenuListPath(item.children, menuPathArr);
  }
  return menuPathArr;
}

/**
 * @description 递归查询当前 path 所对应的菜单对象 (该函数暂未使用)
 * @param {Array} menuList 菜单列表
 * @param {String} path 当前访问地址
 * @returns {Object | null}
 */
export function findMenuByPath(menuList: Menu.MenuOptions[], path: string): Menu.MenuOptions | null {
  for (const item of menuList) {
    if (item.path === path) return item;
    if (item.children) {
      const res = findMenuByPath(item.children, path);
      if (res) return res;
    }
  }
  return null;
}

/**
 * @description 使用递归过滤需要缓存的菜单 name (该函数暂未使用)
 * @param {Array} menuList 所有菜单列表
 * @param {Array} keepAliveNameArr 缓存的菜单 name ['**','**']
 * @returns {Array}
 * */
export function getKeepAliveRouterName(menuList: Menu.MenuOptions[], keepAliveNameArr: string[] = []) {
  menuList.forEach((item: any) => {
    let ifAddAliveName = keepAliveNameArr.findIndex((k: any) => k === item.name);
    item.meta.isKeepAlive && item.name && ifAddAliveName === -1 && keepAliveNameArr.push(item.name);
    item.children?.length && getKeepAliveRouterName(item.children, keepAliveNameArr);
  });
  return keepAliveNameArr;
}

/**
 * @description 格式化表格单元格默认值 (el-table-column)
 * @param {Number} row 行
 * @param {Number} col 列
 * @param {*} callValue 当前单元格值
 * @returns {String}
 * */
export function formatTableColumn(row: number, col: number, callValue: any) {
  // 如果当前值为数组，使用 / 拼接（根据需求自定义）
  if (isArray(callValue)) return callValue.length ? callValue.join(" / ") : "--";
  return callValue ?? "--";
}

/**
 * @description 处理值无数据情况
 * @param {*} callValue 需要处理的值
 * @returns {String}
 * */
export function formatValue(callValue: any) {
  // 如果当前值为数组，使用 / 拼接（根据需求自定义）
  if (isArray(callValue)) return callValue.length ? callValue.join(" / ") : "--";
  return callValue ?? "--";
}

/**
 * @description 处理 prop 为多级嵌套的情况，返回的数据 (列如: prop: user.name)
 * @param {Object} row 当前行数据
 * @param {String} prop 当前 prop
 * @returns {*}
 * */
export function handleRowAccordingToProp(row: { [key: string]: any }, prop: string) {
  if (!prop.includes(".")) return row[prop] ?? "--";
  prop.split(".").forEach(item => (row = row[item] ?? "--"));
  return row;
}
/**
 * @description 处理 tree 返回一维数组
 * @param {Object} row 当前数据
 * @param {String} prop 当前 prop
 * @returns {*}
 * */
export function filterTreeArray(row: any, newArray: any = []) {
  if (row.parent && isObject(row.parent)) {
    newArray.unshift(row.data);
    filterTreeArray(row.parent, newArray);
    return newArray;
  } else {
    return;
  }
}

let TreeKeyArray: TreeKey[] = [];
/**
 *
 * @param row 传进去的数组
 * @param params 进行判断的key
 * @param val 进行判断的value
 * @param returnVal 需要返回的key
 * @param ifTreeKeyArray 是否需要返回 ttreeKey
 * @returns
 */
export function disposeTreeRecursion(row: any, params: any, val: any, returnVal: any, ifTreeKeyArray: boolean = true) {
  for (const item of row) {
    if (item[params] === val) {
      TreeKeyArray.push(item[returnVal]);
      if (ifTreeKeyArray) {
        return { val: item[returnVal], TreeKeyArray: TreeKeyArray };
      } else {
        return item[returnVal];
      }
    } else {
      if (item.childrens?.length) {
        TreeKeyArray.push(item[returnVal]);
        return disposeTreeRecursion(item.childrens, params, val, returnVal);
      }
    }
  }
}
//处理 树 返回每一级 有子集的添加参数
export function relevanceFree(treeVal: any, field: any = "childrens") {
  const itemsWithParams = treeVal.reduce((acc: any, item: any) => {
    if (item[field]?.length) {
      item[field] = relevanceFree(item[field], "childrens");
    }
    if (item[field] && item[field].length) {
      acc.push({ ...item, isChild: false, disabled: item.enableSelect === 0 ? true : false });
    } else {
      acc.push({ ...item, disabled: item.enableSelect === 0 ? true : false });
    }
    return acc;
  }, []);
  return itemsWithParams;
}
/**
 * @description 处理 prop，当 prop 为多级嵌套时 ==> 返回最后一级 prop
 * @param {String} prop 当前 prop
 * @returns {String}
 * */
export function handleProp(prop: string) {
  const propArr = prop.split(".");
  if (propArr.length == 1) return prop;
  return propArr[propArr.length - 1];
}

/**
 * @description 递归查找 callValue 对应的 enum 值
 * */
export function findItemNested(enumData: any, callValue: any, value: string, children: string) {
  return enumData.reduce((accumulator: any, current: any) => {
    if (accumulator) return accumulator;
    if (current[value] === callValue) return current;
    if (current[children]) return findItemNested(current[children], callValue, value, children);
  }, null);
}

// 赋值
export function setVal(post: any, data: any) {
  for (const i in post) {
    for (const a in data) {
      if (i === a) {
        post[i] = data[a];
      }
    }
  }
}

/**
 *
 * @param {string} time 时间戳
 * @param {string} cFormat 自定义返回格式
 * @returns
 */
export function parseTime(time: string | number, cFormat?: string) {
  if (!time) {
    return;
  }
  if (arguments.length === 0) {
    return null;
  }
  if ((time + "").length === 10) {
    time = +time * 1000;
  }
  const format = cFormat || "{y}-{m}-{d} {h}:{i}:{s}";
  let date;
  if (typeof time === "object") {
    date = time;
  } else {
    date = new Date(parseInt(time as string));
  }
  const formatObj: Record<string, number> = {
    y: date.getFullYear(),
    m: date.getMonth() + 1,
    d: date.getDate(),
    h: date.getHours(),
    i: date.getMinutes(),
    s: date.getSeconds(),
    a: date.getDay()
  };
  const time_str: string | number = format.replace(/{(y|m|d|h|i|s|a)+}/g, (result: string | any[], key: string) => {
    let value: number | string = formatObj[key];
    if (key === "a") return ["日", "一", "二", "三", "四", "五", "六"][value];
    if (result.length > 0 && value < 10) {
      value = "0" + value;
    }
    return (value as string) || "0";
  });
  return time_str;
}
/**
 *
 * @param textList 图片对应的数组
 * @returns
 */
export function disposeImgList(textList: any[]) {
  let imgAllList: Record<string, string> = enums.imgAllList;
  if (isArray(textList) && textList.length)
    return textList.reduce((accumulator, current: any) => {
      if (current.text && imgAllList[current.text]) return [...accumulator, { ...current, img: imgAllList[current.text] }];
    }, []);
}
/**
 *
 * @param store
 */
export function clearStore(store: { [s: string]: unknown } | ArrayLike<unknown> | PiniaStore) {
  Object.values(store).map(item => {
    item.$reset();
  });
}
/**
 *
 * @returns
 */
export function useWinSize() {
  const size = ref({ width: window.innerWidth, height: window.innerHeight });
  //窗口变化时候更新 size
  function onResize() {
    size.value = {
      //用窗口的最新宽高更新 width 与 height
      width: window.innerWidth,
      height: window.innerHeight
    };
  }
  //组件 挂载完毕 更新  size
  onMounted(() => {
    window.addEventListener("resize", onResize);
  });
  //组件 要卸载的时候移除 事件监听
  onBeforeUnmount(() => {
    window.removeEventListener("resize", onResize);
  });
  return size;
}
//判断当前路由 对应哪个路由文件
export function currentRouterFile() {
  // 引入 views 文件夹下所有 vue 文件
  const globalStore = useGlobalStore();
  const authStore = useAuthStore();
  //要跳转的路由
  let currentRouter = globalStore.toNextPath;
  let route;
  let routeArray: any = {
    groupHome: GetHomeData.data,
    configurationSystem: systemRouter,
    personPortalRouter: workbenchRouter,
    workOrderRouter: workOrderRouter, //工单系统
    helpRouter: helpRouter,
    h5Router: mobileRouter
    // workbenchConfiguration: workbenchSystemRouter
  };
  let allRouter = [
    ...GetHomeData.data,
    ...systemRouter,
    ...workbenchRouter,
    ...workOrderRouter,
    ...helpRouter,
    // ...companyPortalRouter,
    ...mobileRouter
    // ...workbenchSystemRouter
  ];
  // console.log(allRouter, ...workOrderRouter, "allRouter");
  authStore.setAuthMenList(allRouter);
  //  判断是否有这个路由
  // console.log(authStore.flatMenuListGet);
  let flag = authStore.flatMenuListGet.some(rouI => rouI.path === currentRouter);
  globalStore.setGlobalState("hasRouter", flag);
  authStore.flatMenuListGet.map(item => {
    if (currentRouter === item.path) {
      globalStore.setGlobalState("defaultRouter", item.meta.currentRouteFile);
      if (item.meta.currentRouteFile === "groupHome") {
        let menuJson = routeArray["groupHome"];
        route = menuJson;
      } else {
        route = routeArray[item.meta.currentRouteFile];
      }
    }
  });
  return route || [];
}

// 深拷贝
export function deepClone(val: any) {
  return JSON.parse(JSON.stringify(val));
}

// 按断是pc端还是移动端
export function ifPc() {
  let flag =
    navigator.userAgent.includes("Mobile") ||
    navigator.userAgent.includes("Android") ||
    navigator.userAgent.includes("iPhone") ||
    navigator.userAgent.includes("iPad");
  return flag;
}
const layoutOptions: Recordable<string> = {
  // 布局模式 (纵向：vertical | 经典：classic | 横向：transverse | 分栏：columns)
  groupHome: "transverse", //
  configurationSystem: "classic", //后台管理
  workbenchSystem: "classic", // 工作台配置
  personPortalRouter: "classic", //个人工作台
  companyPortalRouter: "classic", //个人工作台
  workbenchConfiguration: "classic", //个人工作台
  workOrderRouter: "classic", //个人工作台
  helpRouter: "classic" //个人工作台
};
//全局路由回退 跳转 设置
export function routerConfig(val: any) {
  const globalStore = useGlobalStore();
  // 预定义主题颜色
  const colorList: Record<string, themeColorList> = {
    groupHome: {
      primary: DEFAULT_PRIMARY,
      textColor: "#ffffff"
    },

    configurationSystem: {
      // 后台  白黑
      primary: DEFAULT_PRIMARY,
      textColor: "#333333"
    },
    // 个人工作台
    personPortalRouter: {
      primary: globalStore.globalColor as string,
      textColor: "#333333"
    },
    // 工作台配置
    workbenchSystem: {
      primary: globalStore.globalColor as string,
      textColor: "#ffffff"
    },
    //单位门户
    companyPortalRouter: {
      primary: globalStore.globalColor as string,
      textColor: "#333333"
    },
    //工单
    workOrderRouter: {
      primary: globalStore.globalColor as string,
      textColor: "#ffffff"
    },
    helpRouter: {
      primary: globalStore.globalColor as string,
      textColor: "#ffffff"
    },
    h5Router: {
      primary: globalStore.globalColor as string,
      textColor: "#333333"
    },
    workbenchConfiguration: {
      primary: globalStore.globalColor as string,
      textColor: "#ffffff"
    }
  };
  //判断是否是后台
  let allRouter = [
    ...GetHomeData.data,
    ...systemRouter,
    ...workbenchRouter,
    // ...companyPortalRouter,
    ...workOrderRouter, //工单系统
    ...helpRouter,
    ...mobileRouter
    // ...workbenchSystemRouter
  ];
  let currentRouter = allRouter.filter(item => item.path === val);
  if (currentRouter.length) {
    // 已登录页面前进返回
    switch (currentRouter[0]?.meta?.currentRouteFile) {
      case "configurationSystem": //后台管理系统
        globalStore.setGlobalState("navTitle", "configurationSystem");
        break;
      case "workOrderRouter":
        globalStore.setGlobalState("navTitle", "workOrderSystem");
        break;
      case "helpRouter":
        globalStore.setGlobalState("navTitle", "helpSystem");
        break;
      case "workbenchConfiguration":
        globalStore.setGlobalState("navTitle", "workbenchConfiguration");
        break;
      default:
        globalStore.setGlobalState("navTitle", "portalSystem");
        break;
    }
    // console.log(currentRouter[0].meta.currentRouteFile, val);
    globalStore.setGlobalState("layout", layoutOptions[currentRouter[0]?.meta?.currentRouteFile]);
    globalStore.setGlobalState("defaultRouter", currentRouter[0]?.meta?.currentRouteFile);
    changePrimary(
      colorList[currentRouter[0]?.meta.currentRouteFile].primary,
      colorList[currentRouter[0]?.meta.currentRouteFile].textColor
    );
  }
  // console.log(currentRouter);
}
// 修改主题颜色
const changePrimary = (val: string | null, textVal: string | null = "#ffffff") => {
  const globalStore = useGlobalStore();
  const { defaultRouter, isDark } = storeToRefs(globalStore);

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
//全局权限判断
export function accessCodesInclude(val: any) {
  const userStore = useUserStore();
  const { userInfo } = storeToRefs(userStore);
  let flag = val.some((item: string) => {
    return userInfo.value.accessCodes?.includes(item);
  });
  return flag;
}
// 按钮组权限判断
export function limitsOperator(operator: { code: string | boolean }[]) {
  const userStore = useUserStore();
  const { userInfo } = storeToRefs(userStore);
  let newOperator: any = [];
  operator &&
    operator.map((item: { code: string | boolean }) => {
      if (userInfo.value.accessCodes?.includes(item.code as string) || (item.code as boolean) === true) {
        newOperator.push(item);
      }
    });
  return newOperator;
}
// 字符串权限
// 按钮组权限判断
export function stringOperator(operator: string) {
  const userStore = useUserStore();
  const { userInfo } = storeToRefs(userStore);
  return userInfo.value.accessCodes?.includes(operator);
}
/* repeat 替换  */
export function authPeat(val: any) {
  return "*".repeat(val.length);
}

// vue js 监听获取电脑及浏览器缩放比例
export function detectZoom() {
  let ratio = 0;
  const ua = navigator.userAgent.toLowerCase();
  if (window.devicePixelRatio !== undefined) {
    // 电脑浏览器 不适配 缩放
    ratio = window.devicePixelRatio;
  } else if (~ua.indexOf("msie")) {
    // if (window.screen!.deviceXDPI && screen!.logicalXDPI) {
    //   ratio = screen.deviceXDPI / screen.logicalXDPI;
    // }
  } else if (window.outerWidth !== undefined && window.innerWidth !== undefined) {
    ratio = window.outerWidth / window.innerWidth;
  }
  if (ratio) {
    ratio = Math.round(ratio * 100);
  }
  return ratio;
}
// 解决精度丢失问题
export function calculateNum(value: any) {
  // 解决精度丢失问题
  const precision = 14;
  return Number($math.format(value, precision));
}
//导出 报表
export const closeLoading = (status: boolean) => {
  return status;
};
type exportType = "success" | "warning" | "info" | "error" | "";
type positionType = "top-right" | "top-left" | "bottom-right" | "bottom-left";
export const exportStatement = (
  title: string,
  type: exportType,
  dangerouslyUseHTMLString: boolean = true,
  duration: number = 1500,
  onCloseFn: any,
  position: positionType = "bottom-right",
  message: string = '<div class="mb20">数据正在处理中，请稍后...<i class="el-icon-loading"></i></span></span></div></span></span><button id="exportBtn" type="button" class="el-button el-button--primary"><span>取消导出</span></button>'
) => {
  let exportNotify = ElNotification({
    title: title,
    type: type,
    dangerouslyUseHTMLString: dangerouslyUseHTMLString,
    duration: duration,
    position: position,
    message: message,
    onClose: onCloseFn
  });
  return exportNotify;
};
/**
 *
 * @param url 地址
 * @param str 文件名字
 * @returns
 */
export async function downloadRes(url: any, str: string) {
  let strSuffix = str.split(".")[str.split(".").length - 1];
  if (["png", "img", "image", "jpg", "jpeg", "bmp", "gif", "webp", "pdf"].indexOf(strSuffix) !== -1) {
    downloadFile(url, str);
    return;
  }
  axios({
    url,
    method: "GET",
    responseType: "blob" // 重要！
  }).then((response: any) => {
    const blob = new Blob([response.data], { type: "application/octet-stream" });
    const link = document.createElement("a");
    if (link.download !== undefined) {
      // 支持下载属性
      const url = URL.createObjectURL(blob);
      link.setAttribute("href", url);
      link.setAttribute("download", str); // 自定义文件名
      link.setAttribute("target", "_blank");
      link.style.visibility = "hidden";
      document.body.appendChild(link);
      link.click();
      document.body.removeChild(link);
    }
  });
}
const downloadFile = (url: any, fileName: any) => {
  axios({
    url,
    method: "GET",
    responseType: "blob" // 重要！
  }).then((response: any) => {
    const blob = new Blob([response.data], { type: "application/octet-stream" });
    const link = document.createElement("a");
    if (link.download !== undefined) {
      // 支持下载属性
      const url = URL.createObjectURL(blob);
      console.log(url);
      link.setAttribute("href", url);
      link.setAttribute("download", fileName); // 自定义文件名
      link.setAttribute("target", "_blank");
      link.style.visibility = "hidden";
      document.body.appendChild(link);
      link.click();
    }
  });
  // 使用xhr下载文件
  // const xhr = new XMLHttpRequest();
  // xhr.open("GET", url, true);
  // xhr.responseType = "blob";
  // xhr.onload = () => {
  //   // 下载之后生成文件url 模拟a标签点击下载
  //   const url = window.URL.createObjectURL(xhr.response);
  //   const a = document.createElement("a");
  //   a.href = url;
  //   a.download = fileName;
  //   a.click();
  //   document.body.removeChild(a); // 下载完成后，从页面中移除a标签
  // };
  // xhr.send();
};
/** 下载图片 */
export function downloadBase64(dataUrl: string, fileName: string = "download") {
  // 将 base64 字符串转换为 Blob 对象
  const byteCharacters = atob(dataUrl.split(",")[1]);
  const byteArrays = [];
  for (let offset = 0; offset < byteCharacters.length; offset += 10240) {
    const slice = byteCharacters.slice(offset, offset + 10240);
    const byteNumbers = new Array(slice.length);
    for (let i = 0; i < slice.length; i++) {
      byteNumbers[i] = slice.charCodeAt(i);
    }
    const byteArray = new Uint8Array(byteNumbers);
    byteArrays.push(byteArray);
  }
  const blob = new Blob(byteArrays, { type: "application/octet-stream" });
  const link = document.createElement("a");
  const url = URL.createObjectURL(blob);
  link.setAttribute("href", url);
  link.setAttribute("download", fileName); // 自定义文件名
  link.setAttribute("target", "_blank");
  link.style.visibility = "hidden";
  document.body.appendChild(link);
  link.click();
}

export function filterUnit(val: any) {
  if (val === 0) return "0 B";
  var k = 1024;
  var sizes = ["B", "KB", "MB", "GB", "PB", "TB", "EB", "ZB", "YB"],
    i = Math.floor(Math.log(val) / Math.log(k));
  return (val / Math.pow(k, i)).toPrecision(3) + "" + sizes[i];
}
