/*
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-14 17:36:31
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-23 11:44:08
 * @Description:
 * @FilePath: \ztportal-web\src\typings\global.d.ts
 *
 */
/* Menu */
// import { enumsType } from "@/hooks/interface";
declare namespace Menu {
  interface MenuOptions {
    path: string;
    name: string;
    router?: string;
    component?: string | (() => Promise<unknown>);
    redirect?: string;
    meta: MetaProps;
    code?: string | boolean;
    children?: MenuOptions[];
  }
  interface MetaProps {
    icon: string;
    title: string;
    activeMenu?: string;
    isLink?: string;
    isHide: boolean;
    isFull: boolean;
    isAffix: boolean;
    isH5?: boolean;
    isKeepAlive: boolean;
    KeepAlive?: boolean;
    isMenu: boolean;
    iconName?: string;
    currentRouteFile: string;
  }
}
interface themeColorList {
  primary: string;
  textColor: string;
}
/* FileType */
declare namespace File {
  type ImageMimeType =
    | "image/apng"
    | "image/bmp"
    | "image/gif"
    | "image/jpeg"
    | "image/pjpeg"
    | "image/png"
    | "image/svg+xml"
    | "image/tiff"
    | "image/webp"
    | "image/x-icon";

  type ExcelMimeType = "application/vnd.ms-excel" | "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
}

/* Vite */
declare type Recordable<T = any> = Record<string, T>;

declare interface ViteEnv {
  VITE_USER_NODE_ENV: "development" | "production" | "sit";
  VITE_GLOB_APP_TITLE: string;
  VITE_PORT: number;
  VITE_OPEN: boolean;
  VITE_REPORT: boolean;
  VITE_BUILD_COMPRESS: "gzip" | "brotli" | "gzip,brotli" | "none";
  VITE_BUILD_COMPRESS_DELETE_ORIGIN_FILE: boolean;
  VITE_PUBLIC_PATH: string;
  VITE_API_URL: string;
  VITE_PROXY: [string, string][];
}

interface ImportMetaEnv extends ViteEnv {
  __: unknown;
}

/* __APP_INFO__ */
declare const __APP_INFO__: {
  pkg: {
    name: string;
    version: string;
    dependencies: Recordable<string>;
    devDependencies: Recordable<string>;
  };
  lastBuildTime: string;
};

declare type bulletinTextList = Record<enumsType.bulletinTextType, string>;
declare namespace Enums {
  interface labelValue<T> {
    text?: T;
    img?: T;
  }
}
