var __create = Object.create;
var __defProp = Object.defineProperty;
var __getOwnPropDesc = Object.getOwnPropertyDescriptor;
var __getOwnPropNames = Object.getOwnPropertyNames;
var __getProtoOf = Object.getPrototypeOf;
var __hasOwnProp = Object.prototype.hasOwnProperty;
var __commonJS = (cb, mod) => function __require() {
  return mod || (0, cb[__getOwnPropNames(cb)[0]])((mod = { exports: {} }).exports, mod), mod.exports;
};
var __copyProps = (to, from, except, desc) => {
  if (from && typeof from === "object" || typeof from === "function") {
    for (let key of __getOwnPropNames(from))
      if (!__hasOwnProp.call(to, key) && key !== except)
        __defProp(to, key, { get: () => from[key], enumerable: !(desc = __getOwnPropDesc(from, key)) || desc.enumerable });
  }
  return to;
};
var __toESM = (mod, isNodeMode, target) => (target = mod != null ? __create(__getProtoOf(mod)) : {}, __copyProps(
  // If the importer is in node compatibility mode or this is not an ESM
  // file that has been converted to a CommonJS file using a Babel-
  // compatible transform (i.e. "__esModule" has not been set), then set
  // "default" to the CommonJS "module.exports" for node compatibility.
  isNodeMode || !mod || !mod.__esModule ? __defProp(target, "default", { value: mod, enumerable: true }) : target,
  mod
));

// package.json
var require_package = __commonJS({
  "package.json"(exports, module) {
    module.exports = {
      name: "admin",
      private: false,
      version: "0.0.1",
      description: "vue3\u540E\u53F0\u7BA1\u7406\u7CFB\u7EDF\u6A21\u677F",
      author: "wocwin",
      type: "module",
      scripts: {
        serve: "vite --mode dev",
        dev: "vue-tsc --noEmit && vite build --mode dev",
        "build:prod": "vue-tsc --noEmit --skipLibCheck && cross-env NODE_OPTIONS=--max_old_space_size=4096  vite build --mode prod",
        "build:test": "vue-tsc --noEmit --skipLibCheck  && cross-env NODE_OPTIONS=--max_old_space_size=4096  vite build   --mode dev",
        sit: "vue-tsc --noEmit && vite build --mode sit",
        uat: "vue-tsc --noEmit && vite build --mode uat",
        prod: "vue-tsc --noEmit && vite build --mode prod",
        "fix-memory-limit": "cross-env LIMIT=8192 increase-memory-limit",
        "lint:prettier": 'prettier --write "src/**/*.{js,ts,json,tsx,css,less,scss,vue,html,md}"',
        deploy: "deploy.sh",
        preview: "vite preview"
      },
      dependencies: {
        "@element-plus/icons-vue": "^2.1.0",
        "@fullcalendar/core": "^6.1.9",
        "@fullcalendar/daygrid": "^6",
        "@fullcalendar/interaction": "^6.1.9",
        "@fullcalendar/timegrid": "^6.1.9",
        "@fullcalendar/vue3": "^6.1.9",
        "@gausszhou/vue3-drag-resize-rotate": "^3.0.1",
        "@tencentcloud/chat": "^3.2.1",
        "@tinymce/tinymce-vue": "^5",
        "@vue-office/docx": "^1.6.2",
        "@vue-office/excel": "^1.7.8",
        "@vue-office/pdf": "^2.0.2",
        "@vueuse/core": "^10.4.1",
        "@wangeditor/editor": "^5.1.23",
        "@wangeditor/editor-for-vue": "^5.1.12",
        "@wocwin/t-ui-plus": "1.3.0",
        "ali-oss": "^6.18.1",
        "amfe-flexible": "^2.2.1",
        "animate.css": "^4.1.1",
        axios: "^1.3.4",
        clipboard: "^2.0.11",
        dayjs: "^1.11.7",
        "default-passive-events": "^2.0.0",
        "docx-preview": "^0.1.20",
        "driver.js": "^0.9.8",
        "element-china-area-data": "^6.0.0",
        "element-plus": "^2.7.2",
        "file-saver": "^2.0.5",
        "increase-memory-limit": "^1.0.7",
        "js-base64": "^3.7.5",
        "js-md5": "0.7.3",
        jszip: "^3.10.1",
        lodash: "^4.17.21",
        mathjs: "^12.2.1",
        mitt: "^3.0.0",
        moment: "^2.30.1",
        nprogress: "^0.2.0",
        "pdfjs-dist": "2.0.943",
        pinia: "^2.0.33",
        "pinia-plugin-persistedstate": "^3.1.0",
        "postcss-pxtorem": "^6.0.0",
        "print-js": "^1.6.0",
        "qrcode.vue": "^3.4.1",
        "qrcodejs2-fix": "^0.0.1",
        qs: "^6.11.1",
        sortablejs: "^1.15.0",
        swiper: "^11.0.3",
        tinymce: "^6.7.2",
        html2canvas: "^1.4.1",
        typescript: "5.1.6",
        vant: "^4.7.3",
        vconsole: "^3.15.1",
        vue: "^3.2.47",
        "vue-awesome-swiper": "^5.0.1",
        "vue-demi": "^0.14.8",
        "vue-i18n": "9",
        "vue-jsonp": "^2.0.0",
        "vue-masonry": "^0.16.0",
        "vue-router": "^4.0.0-beta.13",
        vuedraggable: "^4.1.0"
      },
      devDependencies: {
        "@commitlint/cli": "^17.4.4",
        "@commitlint/config-conventional": "^17.4.4",
        "@types/js-cookie": "^3.0.3",
        "@types/js-md5": "^0.7.0",
        "@types/nprogress": "^0.2.0",
        "@types/qs": "^6.9.7",
        "@types/sortablejs": "^1.15.1",
        "@typescript-eslint/eslint-plugin": "^5.55.0",
        "@typescript-eslint/parser": "^5.55.0",
        "@vitejs/plugin-vue": "^4.1.0",
        "@vitejs/plugin-vue-jsx": "^3.0.1",
        "@vue/compiler-sfc": "^3.4.21",
        autoprefixer: "^10.4.16",
        "cross-env": "^7.0.3",
        "cz-git": "^1.6.1",
        czg: "^1.6.1",
        eslint: "^8.36.0",
        "eslint-config-prettier": "^8.7.0",
        "eslint-plugin-prettier": "^4.2.1",
        "eslint-plugin-vue": "^9.9.0",
        husky: "^8.0.3",
        "js-cookie": "^3.0.1",
        jsencrypt: "3.0.0-rc.1",
        "lint-staged": "^13.2.0",
        postcss: "^8.4.21",
        "postcss-html": "^1.5.0",
        prettier: "^2.8.4",
        "rollup-plugin-visualizer": "^5.9.0",
        sass: "^1.62.0",
        "standard-version": "^9.5.0",
        stylelint: "^15.2.0",
        "stylelint-config-html": "^1.1.0",
        "stylelint-config-prettier": "^9.0.5",
        "stylelint-config-recess-order": "^4.0.0",
        "stylelint-config-recommended-scss": "^9.0.1",
        "stylelint-config-recommended-vue": "^1.4.0",
        "stylelint-config-standard": "^30.0.1",
        "stylelint-config-standard-scss": "^7.0.1",
        "unplugin-auto-import": "^0.17.1",
        "unplugin-vue-components": "^0.25.2",
        "unplugin-vue-setup-extend-plus": "^1.0.0",
        vite: "^4.3.9",
        "vite-plugin-compression": "^0.5.1",
        "vite-plugin-eslint": "^1.8.1",
        "vite-plugin-html": "^3.2.0",
        "vite-plugin-qiankun": "^1.0.15",
        "vite-plugin-resolve-externals": "^0.2.2",
        "vite-plugin-vue-setup-extend": "^0.4.0",
        "vue-tsc": "^1.2.0"
      }
    };
  }
});

// vite.config.ts
import { defineConfig, loadEnv } from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/vite/dist/node/index.js";
import { resolve } from "path";

// build/plugins.ts
import { createHtmlPlugin } from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/vite-plugin-html/dist/index.mjs";
import Components from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/unplugin-vue-components/dist/vite.mjs";
import { VantResolver } from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/unplugin-vue-components/dist/resolvers.mjs";
import vue from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/@vitejs/plugin-vue/dist/index.mjs";
import vueJsx from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/@vitejs/plugin-vue-jsx/dist/index.mjs";
import eslintPlugin from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/vite-plugin-eslint/dist/index.mjs";
import viteCompression from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/vite-plugin-compression/dist/index.mjs";
import vueSetupExtend from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/unplugin-vue-setup-extend-plus/dist/vite.js";
import AutoImport from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/unplugin-auto-import/dist/vite.js";
import resolveExternalsPlugin from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/vite-plugin-resolve-externals/src/index.js";
import qiankun from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/vite-plugin-qiankun/dist/index.js";
var packName = require_package().name;
var createVitePlugins = () => {
  return [
    vue(),
    Components({
      resolvers: [VantResolver()]
    }),
    // vue 可以使用 jsx/tsx 语法
    vueJsx(),
    // esLint 报错信息显示在浏览器界面上
    eslintPlugin(),
    // name 可以写在 script 标签上
    vueSetupExtend({}),
    // createSvgIconsPlugin({
    //   // 指定需要缓存的图标文件夹目录
    //   iconDirs: [resolve(process.cwd(), "src/assets/svgIcons")],
    //   // 指定symbolId格式
    //   symbolId: "icon-[dir]-[name]",
    //   //svgo额外配置，具体配置参考https://github.com/svg/svgo
    //   svgoOptions: {
    //     plugins: [
    //       {
    //         name: "removeAttrs",
    //         params: { attrs: ["class", "data-name", "fill", "stroke"] }
    //       }
    //     ]
    //   }
    // }),
    AutoImport({
      imports: ["vue", "vue-router", "pinia"],
      // 自动导入vue、vue-router、pinia相关API
      dts: "src/auto-import.d.ts"
      // 生成 `auto-import.d.ts` 全局声明
    }),
    // 配置qiankun
    qiankun(`${packName}`, {
      useDevMode: true
    }),
    // 创建打包压缩配置
    viteCompression({
      verbose: true,
      disable: false,
      // 不禁用压缩
      deleteOriginFile: false,
      // 压缩后是否删除原文件
      threshold: 10240,
      // 压缩前最小文件大小
      algorithm: "gzip",
      // 压缩算法
      ext: ".gz"
      // 文件类型
    }),
    // 解决高德地图---找不到名称“AMap”
    resolveExternalsPlugin({
      AMap: "AMap"
    }),
    // 注入变量到 html 文件
    createHtmlPlugin({
      inject: {
        data: { title: "\u96C6\u56E2\u95E8\u6237" }
      }
    })
    // visualizer({
    //   open: true, //注意这里要设置为true，否则无效
    //   gzipSize: true,
    //   brotliSize: true
    // })
  ];
};

// vite.config.ts
var import_package = __toESM(require_package(), 1);
import autoprefixer from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/autoprefixer/lib/autoprefixer.js";
import postCssPxToRem from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/postcss-pxtorem/index.js";
import dayjs from "file:///D:/2021.11.9/%E5%B7%A5%E4%BD%9C/ztportal-web/node_modules/dayjs/dayjs.min.js";
var __vite_injected_original_dirname = "D:\\2021.11.9\\\u5DE5\u4F5C\\ztportal-web";
var { dependencies, devDependencies, name, version } = import_package.default;
var __APP_INFO__ = {
  pkg: { dependencies, devDependencies, name, version },
  lastBuildTime: dayjs().format("YYYY-MM-DD HH:mm:ss")
};
var vite_config_default = defineConfig(({ mode }) => {
  const root = process.cwd();
  const env = loadEnv(mode, root);
  let fileName = "dist";
  fileName = env.VITE_APP_NAME;
  return {
    base: env.VITE_MODE === "production" ? "./" : "/",
    root,
    // optimizeDeps: {
    //   include: optimizeDepsElementPlusIncludes
    // },
    resolve: {
      alias: {
        "@": resolve(__vite_injected_original_dirname, "./src"),
        "vue-i18n": "vue-i18n/dist/vue-i18n.cjs.js"
      },
      extensions: [".js", ".ts", ".jsx", ".tsx", ".json", ".vue", ".mjs"]
    },
    define: {
      __APP_INFO__: JSON.stringify(__APP_INFO__)
    },
    css: {
      preprocessorOptions: {
        scss: {
          additionalData: `@import "@/styles/var.scss";`
        }
      },
      postcss: {
        plugins: [
          autoprefixer({
            overrideBrowserslist: ["Android 4.1", "iOS 7.1", "Chrome > 31", "ff > 31", "ie >= 8"]
          }),
          postCssPxToRem({
            // 自适应，px>rem转换
            rootValue: 32,
            // 75表示750设计稿，37.5表示375设计稿 // 1rem的大小
            unitPrecision: 6,
            //px变为rem后保留的小数位数
            propList: ["*"],
            // 需要转换的属性，这里选择全部都进行转换
            selectorBlackList: [],
            // 过滤掉van-开头的class，不进行rem转换
            minPixelValue: 5,
            //px小于6px时不替换为rem
            // exclude: // // 忽略包文件转换rem
            exclude: /^((?!h5).)*$/
          })
        ]
      }
    },
    server: {
      headers: {
        "Access-Control-Allow-Origin": "*"
      },
      host: "0.0.0.0",
      port: 3300,
      open: true,
      cors: true,
      https: false,
      proxy: {
        "^/api": {
          target: `https://portal.zhihanyun.com/`,
          // target: `https://zt.zjzhongtian.com/`,
          changeOrigin: true
          // rewrite: p => p.replace(/^\/web/, "")
        },
        "^/tracks": {
          target: `https://apis.map.qq.com/`,
          changeOrigin: true
          // rewrite: p => p.replace(/^\/tracks/, "")
        }
        // "^/portal-user": {
        //   target: `http://10.0.10.240:8172`,
        //   changeOrigin: true,
        //   rewrite: p => p.replace(/^\/portal-user/, "/portal-user")
        // },
        // "^/portal-sso": {
        //   target: `http://10.0.10.240:8171`,
        //   changeOrigin: true,
        //   rewrite: p => p.replace(/^\/portal-sso/, "/portal-sso")
        // }
      }
    },
    plugins: createVitePlugins(),
    build: {
      sourcemap: false,
      outDir: fileName,
      minify: "terser",
      // esbuild打包速度最快，terser打包体积最小。
      // assetsInlineLimit: 4000, // 小于该值 图片将打包成Base64
      terserOptions: {
        compress: {
          // warnings: false,
          drop_console: false,
          //打包时删除console
          drop_debugger: true
          //打包时删除 debugger
          // pure_funcs: ["console.log"]
        },
        output: {
          // 去掉注释内容
          comments: true
        }
      },
      reportCompressedSize: false,
      // 禁用 gzip 压缩大小报告，可略微减少打包时间
      // 规定触发警告的 chunk 大小
      chunkSizeWarningLimit: 2500,
      rollupOptions: {
        output: {
          // js最小拆包
          manualChunks(id) {
            var _a;
            if (id.includes("node_modules")) {
              return (_a = id.toString().split("node_modules/")[1].split("/")[0]) == null ? void 0 : _a.toString();
            }
          },
          // 静态资源分类和包装
          chunkFileNames: (chunkInfo) => {
            const facadeModuleId = chunkInfo.facadeModuleId ? chunkInfo.facadeModuleId.split("/") : [];
            const fileName2 = facadeModuleId[facadeModuleId.length - 2] || "[name]";
            return `js/${fileName2}/[name].[hash].js`;
          },
          entryFileNames: "assets/js/[name]-[hash].js",
          assetFileNames: "assets/[ext]/[name]-[hash].[ext]"
        }
      }
    }
  };
});
export {
  vite_config_default as default
};
//# sourceMappingURL=data:application/json;base64,ewogICJ2ZXJzaW9uIjogMywKICAic291cmNlcyI6IFsicGFja2FnZS5qc29uIiwgInZpdGUuY29uZmlnLnRzIiwgImJ1aWxkL3BsdWdpbnMudHMiXSwKICAic291cmNlc0NvbnRlbnQiOiBbIntcclxuICBcIm5hbWVcIjogXCJhZG1pblwiLFxyXG4gIFwicHJpdmF0ZVwiOiBmYWxzZSxcclxuICBcInZlcnNpb25cIjogXCIwLjAuMVwiLFxyXG4gIFwiZGVzY3JpcHRpb25cIjogXCJ2dWUzXHU1NDBFXHU1M0YwXHU3QkExXHU3NDA2XHU3Q0ZCXHU3RURGXHU2QTIxXHU2NzdGXCIsXHJcbiAgXCJhdXRob3JcIjogXCJ3b2N3aW5cIixcclxuICBcInR5cGVcIjogXCJtb2R1bGVcIixcclxuICBcInNjcmlwdHNcIjoge1xyXG4gICAgXCJzZXJ2ZVwiOiBcInZpdGUgLS1tb2RlIGRldlwiLFxyXG4gICAgXCJkZXZcIjogXCJ2dWUtdHNjIC0tbm9FbWl0ICYmIHZpdGUgYnVpbGQgLS1tb2RlIGRldlwiLFxyXG4gICAgXCJidWlsZDpwcm9kXCI6IFwidnVlLXRzYyAtLW5vRW1pdCAtLXNraXBMaWJDaGVjayAmJiBjcm9zcy1lbnYgTk9ERV9PUFRJT05TPS0tbWF4X29sZF9zcGFjZV9zaXplPTQwOTYgIHZpdGUgYnVpbGQgLS1tb2RlIHByb2RcIixcclxuICAgIFwiYnVpbGQ6dGVzdFwiOiBcInZ1ZS10c2MgLS1ub0VtaXQgLS1za2lwTGliQ2hlY2sgICYmIGNyb3NzLWVudiBOT0RFX09QVElPTlM9LS1tYXhfb2xkX3NwYWNlX3NpemU9NDA5NiAgdml0ZSBidWlsZCAgIC0tbW9kZSBkZXZcIixcclxuICAgIFwic2l0XCI6IFwidnVlLXRzYyAtLW5vRW1pdCAmJiB2aXRlIGJ1aWxkIC0tbW9kZSBzaXRcIixcclxuICAgIFwidWF0XCI6IFwidnVlLXRzYyAtLW5vRW1pdCAmJiB2aXRlIGJ1aWxkIC0tbW9kZSB1YXRcIixcclxuICAgIFwicHJvZFwiOiBcInZ1ZS10c2MgLS1ub0VtaXQgJiYgdml0ZSBidWlsZCAtLW1vZGUgcHJvZFwiLFxyXG4gICAgXCJmaXgtbWVtb3J5LWxpbWl0XCI6IFwiY3Jvc3MtZW52IExJTUlUPTgxOTIgaW5jcmVhc2UtbWVtb3J5LWxpbWl0XCIsXHJcbiAgICBcImxpbnQ6cHJldHRpZXJcIjogXCJwcmV0dGllciAtLXdyaXRlIFxcXCJzcmMvKiovKi57anMsdHMsanNvbix0c3gsY3NzLGxlc3Msc2Nzcyx2dWUsaHRtbCxtZH1cXFwiXCIsXHJcbiAgICBcImRlcGxveVwiOiBcImRlcGxveS5zaFwiLFxyXG4gICAgXCJwcmV2aWV3XCI6IFwidml0ZSBwcmV2aWV3XCJcclxuICB9LFxyXG4gIFwiZGVwZW5kZW5jaWVzXCI6IHtcclxuICAgIFwiQGVsZW1lbnQtcGx1cy9pY29ucy12dWVcIjogXCJeMi4xLjBcIixcclxuICAgIFwiQGZ1bGxjYWxlbmRhci9jb3JlXCI6IFwiXjYuMS45XCIsXHJcbiAgICBcIkBmdWxsY2FsZW5kYXIvZGF5Z3JpZFwiOiBcIl42XCIsXHJcbiAgICBcIkBmdWxsY2FsZW5kYXIvaW50ZXJhY3Rpb25cIjogXCJeNi4xLjlcIixcclxuICAgIFwiQGZ1bGxjYWxlbmRhci90aW1lZ3JpZFwiOiBcIl42LjEuOVwiLFxyXG4gICAgXCJAZnVsbGNhbGVuZGFyL3Z1ZTNcIjogXCJeNi4xLjlcIixcclxuICAgIFwiQGdhdXNzemhvdS92dWUzLWRyYWctcmVzaXplLXJvdGF0ZVwiOiBcIl4zLjAuMVwiLFxyXG4gICAgXCJAdGVuY2VudGNsb3VkL2NoYXRcIjogXCJeMy4yLjFcIixcclxuICAgIFwiQHRpbnltY2UvdGlueW1jZS12dWVcIjogXCJeNVwiLFxyXG4gICAgXCJAdnVlLW9mZmljZS9kb2N4XCI6IFwiXjEuNi4yXCIsXHJcbiAgICBcIkB2dWUtb2ZmaWNlL2V4Y2VsXCI6IFwiXjEuNy44XCIsXHJcbiAgICBcIkB2dWUtb2ZmaWNlL3BkZlwiOiBcIl4yLjAuMlwiLFxyXG4gICAgXCJAdnVldXNlL2NvcmVcIjogXCJeMTAuNC4xXCIsXHJcbiAgICBcIkB3YW5nZWRpdG9yL2VkaXRvclwiOiBcIl41LjEuMjNcIixcclxuICAgIFwiQHdhbmdlZGl0b3IvZWRpdG9yLWZvci12dWVcIjogXCJeNS4xLjEyXCIsXHJcbiAgICBcIkB3b2N3aW4vdC11aS1wbHVzXCI6IFwiMS4zLjBcIixcclxuICAgIFwiYWxpLW9zc1wiOiBcIl42LjE4LjFcIixcclxuICAgIFwiYW1mZS1mbGV4aWJsZVwiOiBcIl4yLjIuMVwiLFxyXG4gICAgXCJhbmltYXRlLmNzc1wiOiBcIl40LjEuMVwiLFxyXG4gICAgXCJheGlvc1wiOiBcIl4xLjMuNFwiLFxyXG4gICAgXCJjbGlwYm9hcmRcIjogXCJeMi4wLjExXCIsXHJcbiAgICBcImRheWpzXCI6IFwiXjEuMTEuN1wiLFxyXG4gICAgXCJkZWZhdWx0LXBhc3NpdmUtZXZlbnRzXCI6IFwiXjIuMC4wXCIsXHJcbiAgICBcImRvY3gtcHJldmlld1wiOiBcIl4wLjEuMjBcIixcclxuICAgIFwiZHJpdmVyLmpzXCI6IFwiXjAuOS44XCIsXHJcbiAgICBcImVsZW1lbnQtY2hpbmEtYXJlYS1kYXRhXCI6IFwiXjYuMC4wXCIsXHJcbiAgICBcImVsZW1lbnQtcGx1c1wiOiBcIl4yLjcuMlwiLFxyXG4gICAgXCJmaWxlLXNhdmVyXCI6IFwiXjIuMC41XCIsXHJcbiAgICBcImluY3JlYXNlLW1lbW9yeS1saW1pdFwiOiBcIl4xLjAuN1wiLFxyXG4gICAgXCJqcy1iYXNlNjRcIjogXCJeMy43LjVcIixcclxuICAgIFwianMtbWQ1XCI6IFwiMC43LjNcIixcclxuICAgIFwianN6aXBcIjogXCJeMy4xMC4xXCIsXHJcbiAgICBcImxvZGFzaFwiOiBcIl40LjE3LjIxXCIsXHJcbiAgICBcIm1hdGhqc1wiOiBcIl4xMi4yLjFcIixcclxuICAgIFwibWl0dFwiOiBcIl4zLjAuMFwiLFxyXG4gICAgXCJtb21lbnRcIjogXCJeMi4zMC4xXCIsXHJcbiAgICBcIm5wcm9ncmVzc1wiOiBcIl4wLjIuMFwiLFxyXG4gICAgXCJwZGZqcy1kaXN0XCI6IFwiMi4wLjk0M1wiLFxyXG4gICAgXCJwaW5pYVwiOiBcIl4yLjAuMzNcIixcclxuICAgIFwicGluaWEtcGx1Z2luLXBlcnNpc3RlZHN0YXRlXCI6IFwiXjMuMS4wXCIsXHJcbiAgICBcInBvc3Rjc3MtcHh0b3JlbVwiOiBcIl42LjAuMFwiLFxyXG4gICAgXCJwcmludC1qc1wiOiBcIl4xLjYuMFwiLFxyXG4gICAgXCJxcmNvZGUudnVlXCI6IFwiXjMuNC4xXCIsXHJcbiAgICBcInFyY29kZWpzMi1maXhcIjogXCJeMC4wLjFcIixcclxuICAgIFwicXNcIjogXCJeNi4xMS4xXCIsXHJcbiAgICBcInNvcnRhYmxlanNcIjogXCJeMS4xNS4wXCIsXHJcbiAgICBcInN3aXBlclwiOiBcIl4xMS4wLjNcIixcclxuICAgIFwidGlueW1jZVwiOiBcIl42LjcuMlwiLFxyXG4gICAgXCJodG1sMmNhbnZhc1wiOiBcIl4xLjQuMVwiLFxyXG4gICAgXCJ0eXBlc2NyaXB0XCI6IFwiNS4xLjZcIixcclxuICAgIFwidmFudFwiOiBcIl40LjcuM1wiLFxyXG4gICAgXCJ2Y29uc29sZVwiOiBcIl4zLjE1LjFcIixcclxuICAgIFwidnVlXCI6IFwiXjMuMi40N1wiLFxyXG4gICAgXCJ2dWUtYXdlc29tZS1zd2lwZXJcIjogXCJeNS4wLjFcIixcclxuICAgIFwidnVlLWRlbWlcIjogXCJeMC4xNC44XCIsXHJcbiAgICBcInZ1ZS1pMThuXCI6IFwiOVwiLFxyXG4gICAgXCJ2dWUtanNvbnBcIjogXCJeMi4wLjBcIixcclxuICAgIFwidnVlLW1hc29ucnlcIjogXCJeMC4xNi4wXCIsXHJcbiAgICBcInZ1ZS1yb3V0ZXJcIjogXCJeNC4wLjAtYmV0YS4xM1wiLFxyXG4gICAgXCJ2dWVkcmFnZ2FibGVcIjogXCJeNC4xLjBcIlxyXG4gIH0sXHJcbiAgXCJkZXZEZXBlbmRlbmNpZXNcIjoge1xyXG4gICAgXCJAY29tbWl0bGludC9jbGlcIjogXCJeMTcuNC40XCIsXHJcbiAgICBcIkBjb21taXRsaW50L2NvbmZpZy1jb252ZW50aW9uYWxcIjogXCJeMTcuNC40XCIsXHJcbiAgICBcIkB0eXBlcy9qcy1jb29raWVcIjogXCJeMy4wLjNcIixcclxuICAgIFwiQHR5cGVzL2pzLW1kNVwiOiBcIl4wLjcuMFwiLFxyXG4gICAgXCJAdHlwZXMvbnByb2dyZXNzXCI6IFwiXjAuMi4wXCIsXHJcbiAgICBcIkB0eXBlcy9xc1wiOiBcIl42LjkuN1wiLFxyXG4gICAgXCJAdHlwZXMvc29ydGFibGVqc1wiOiBcIl4xLjE1LjFcIixcclxuICAgIFwiQHR5cGVzY3JpcHQtZXNsaW50L2VzbGludC1wbHVnaW5cIjogXCJeNS41NS4wXCIsXHJcbiAgICBcIkB0eXBlc2NyaXB0LWVzbGludC9wYXJzZXJcIjogXCJeNS41NS4wXCIsXHJcbiAgICBcIkB2aXRlanMvcGx1Z2luLXZ1ZVwiOiBcIl40LjEuMFwiLFxyXG4gICAgXCJAdml0ZWpzL3BsdWdpbi12dWUtanN4XCI6IFwiXjMuMC4xXCIsXHJcbiAgICBcIkB2dWUvY29tcGlsZXItc2ZjXCI6IFwiXjMuNC4yMVwiLFxyXG4gICAgXCJhdXRvcHJlZml4ZXJcIjogXCJeMTAuNC4xNlwiLFxyXG4gICAgXCJjcm9zcy1lbnZcIjogXCJeNy4wLjNcIixcclxuICAgIFwiY3otZ2l0XCI6IFwiXjEuNi4xXCIsXHJcbiAgICBcImN6Z1wiOiBcIl4xLjYuMVwiLFxyXG4gICAgXCJlc2xpbnRcIjogXCJeOC4zNi4wXCIsXHJcbiAgICBcImVzbGludC1jb25maWctcHJldHRpZXJcIjogXCJeOC43LjBcIixcclxuICAgIFwiZXNsaW50LXBsdWdpbi1wcmV0dGllclwiOiBcIl40LjIuMVwiLFxyXG4gICAgXCJlc2xpbnQtcGx1Z2luLXZ1ZVwiOiBcIl45LjkuMFwiLFxyXG4gICAgXCJodXNreVwiOiBcIl44LjAuM1wiLFxyXG4gICAgXCJqcy1jb29raWVcIjogXCJeMy4wLjFcIixcclxuICAgIFwianNlbmNyeXB0XCI6IFwiMy4wLjAtcmMuMVwiLFxyXG4gICAgXCJsaW50LXN0YWdlZFwiOiBcIl4xMy4yLjBcIixcclxuICAgIFwicG9zdGNzc1wiOiBcIl44LjQuMjFcIixcclxuICAgIFwicG9zdGNzcy1odG1sXCI6IFwiXjEuNS4wXCIsXHJcbiAgICBcInByZXR0aWVyXCI6IFwiXjIuOC40XCIsXHJcbiAgICBcInJvbGx1cC1wbHVnaW4tdmlzdWFsaXplclwiOiBcIl41LjkuMFwiLFxyXG4gICAgXCJzYXNzXCI6IFwiXjEuNjIuMFwiLFxyXG4gICAgXCJzdGFuZGFyZC12ZXJzaW9uXCI6IFwiXjkuNS4wXCIsXHJcbiAgICBcInN0eWxlbGludFwiOiBcIl4xNS4yLjBcIixcclxuICAgIFwic3R5bGVsaW50LWNvbmZpZy1odG1sXCI6IFwiXjEuMS4wXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctcHJldHRpZXJcIjogXCJeOS4wLjVcIixcclxuICAgIFwic3R5bGVsaW50LWNvbmZpZy1yZWNlc3Mtb3JkZXJcIjogXCJeNC4wLjBcIixcclxuICAgIFwic3R5bGVsaW50LWNvbmZpZy1yZWNvbW1lbmRlZC1zY3NzXCI6IFwiXjkuMC4xXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctcmVjb21tZW5kZWQtdnVlXCI6IFwiXjEuNC4wXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctc3RhbmRhcmRcIjogXCJeMzAuMC4xXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctc3RhbmRhcmQtc2Nzc1wiOiBcIl43LjAuMVwiLFxyXG4gICAgXCJ1bnBsdWdpbi1hdXRvLWltcG9ydFwiOiBcIl4wLjE3LjFcIixcclxuICAgIFwidW5wbHVnaW4tdnVlLWNvbXBvbmVudHNcIjogXCJeMC4yNS4yXCIsXHJcbiAgICBcInVucGx1Z2luLXZ1ZS1zZXR1cC1leHRlbmQtcGx1c1wiOiBcIl4xLjAuMFwiLFxyXG4gICAgXCJ2aXRlXCI6IFwiXjQuMy45XCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLWNvbXByZXNzaW9uXCI6IFwiXjAuNS4xXCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLWVzbGludFwiOiBcIl4xLjguMVwiLFxyXG4gICAgXCJ2aXRlLXBsdWdpbi1odG1sXCI6IFwiXjMuMi4wXCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLXFpYW5rdW5cIjogXCJeMS4wLjE1XCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLXJlc29sdmUtZXh0ZXJuYWxzXCI6IFwiXjAuMi4yXCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLXZ1ZS1zZXR1cC1leHRlbmRcIjogXCJeMC40LjBcIixcclxuICAgIFwidnVlLXRzY1wiOiBcIl4xLjIuMFwiXHJcbiAgfVxyXG59XHJcbiIsICJjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfZGlybmFtZSA9IFwiRDpcXFxcMjAyMS4xMS45XFxcXFx1NURFNVx1NEY1Q1xcXFx6dHBvcnRhbC13ZWJcIjtjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfZmlsZW5hbWUgPSBcIkQ6XFxcXDIwMjEuMTEuOVxcXFxcdTVERTVcdTRGNUNcXFxcenRwb3J0YWwtd2ViXFxcXHZpdGUuY29uZmlnLnRzXCI7Y29uc3QgX192aXRlX2luamVjdGVkX29yaWdpbmFsX2ltcG9ydF9tZXRhX3VybCA9IFwiZmlsZTovLy9EOi8yMDIxLjExLjkvJUU1JUI3JUE1JUU0JUJEJTlDL3p0cG9ydGFsLXdlYi92aXRlLmNvbmZpZy50c1wiO2ltcG9ydCB7IGRlZmluZUNvbmZpZywgbG9hZEVudiwgQ29uZmlnRW52LCBVc2VyQ29uZmlnIH0gZnJvbSBcInZpdGVcIjtcclxuaW1wb3J0IHsgcmVzb2x2ZSB9IGZyb20gXCJwYXRoXCI7XHJcbi8vIGltcG9ydCB7IHdyYXBwZXJFbnYgfSBmcm9tIFwiLi9idWlsZC9nZXRFbnZcIjtcclxuaW1wb3J0IHsgY3JlYXRlVml0ZVBsdWdpbnMgfSBmcm9tIFwiLi9idWlsZC9wbHVnaW5zXCI7XHJcbmltcG9ydCBhdXRvcHJlZml4ZXIgZnJvbSBcImF1dG9wcmVmaXhlclwiO1xyXG5pbXBvcnQgcG9zdENzc1B4VG9SZW0gZnJvbSBcInBvc3Rjc3MtcHh0b3JlbVwiO1xyXG5pbXBvcnQgcGtnIGZyb20gXCIuL3BhY2thZ2UuanNvblwiO1xyXG5pbXBvcnQgZGF5anMgZnJvbSBcImRheWpzXCI7XHJcbi8vIGltcG9ydCBmcyBmcm9tIFwiZnNcIjtcclxuLy8gaHR0cHM6Ly92aXRlanMuZGV2L2NvbmZpZy9cclxuY29uc3QgeyBkZXBlbmRlbmNpZXMsIGRldkRlcGVuZGVuY2llcywgbmFtZSwgdmVyc2lvbiB9ID0gcGtnO1xyXG5jb25zdCBfX0FQUF9JTkZPX18gPSB7XHJcbiAgcGtnOiB7IGRlcGVuZGVuY2llcywgZGV2RGVwZW5kZW5jaWVzLCBuYW1lLCB2ZXJzaW9uIH0sXHJcbiAgbGFzdEJ1aWxkVGltZTogZGF5anMoKS5mb3JtYXQoXCJZWVlZLU1NLUREIEhIOm1tOnNzXCIpXHJcbn07XHJcbi8vIGxldCBSZWdFeHA7XHJcbmV4cG9ydCBkZWZhdWx0IGRlZmluZUNvbmZpZygoeyBtb2RlIH06IENvbmZpZ0Vudik6IFVzZXJDb25maWcgPT4ge1xyXG4gIGNvbnN0IHJvb3QgPSBwcm9jZXNzLmN3ZCgpO1xyXG4gIGNvbnN0IGVudiA9IGxvYWRFbnYobW9kZSwgcm9vdCk7XHJcbiAgbGV0IGZpbGVOYW1lID0gXCJkaXN0XCI7XHJcbiAgLy8gXHU1MTdDXHU1QkI5XHU2MDI3XHVGRjBDXHU0RUU1XHU5NjMyXHU2MjUzXHU1MzA1XHU1RDI5XHU2RTgzXHJcbiAgZmlsZU5hbWUgPSBlbnYuVklURV9BUFBfTkFNRTtcclxuICByZXR1cm4ge1xyXG4gICAgYmFzZTogZW52LlZJVEVfTU9ERSA9PT0gXCJwcm9kdWN0aW9uXCIgPyBcIi4vXCIgOiBcIi9cIixcclxuICAgIHJvb3QsXHJcbiAgICAvLyBvcHRpbWl6ZURlcHM6IHtcclxuICAgIC8vICAgaW5jbHVkZTogb3B0aW1pemVEZXBzRWxlbWVudFBsdXNJbmNsdWRlc1xyXG4gICAgLy8gfSxcclxuICAgIHJlc29sdmU6IHtcclxuICAgICAgYWxpYXM6IHtcclxuICAgICAgICBcIkBcIjogcmVzb2x2ZShfX2Rpcm5hbWUsIFwiLi9zcmNcIiksXHJcbiAgICAgICAgXCJ2dWUtaTE4blwiOiBcInZ1ZS1pMThuL2Rpc3QvdnVlLWkxOG4uY2pzLmpzXCJcclxuICAgICAgfSxcclxuICAgICAgZXh0ZW5zaW9uczogW1wiLmpzXCIsIFwiLnRzXCIsIFwiLmpzeFwiLCBcIi50c3hcIiwgXCIuanNvblwiLCBcIi52dWVcIiwgXCIubWpzXCJdXHJcbiAgICB9LFxyXG4gICAgZGVmaW5lOiB7XHJcbiAgICAgIF9fQVBQX0lORk9fXzogSlNPTi5zdHJpbmdpZnkoX19BUFBfSU5GT19fKVxyXG4gICAgfSxcclxuICAgIGNzczoge1xyXG4gICAgICBwcmVwcm9jZXNzb3JPcHRpb25zOiB7XHJcbiAgICAgICAgc2Nzczoge1xyXG4gICAgICAgICAgYWRkaXRpb25hbERhdGE6IGBAaW1wb3J0IFwiQC9zdHlsZXMvdmFyLnNjc3NcIjtgXHJcbiAgICAgICAgfVxyXG4gICAgICB9LFxyXG4gICAgICBwb3N0Y3NzOiB7XHJcbiAgICAgICAgcGx1Z2luczogW1xyXG4gICAgICAgICAgYXV0b3ByZWZpeGVyKHtcclxuICAgICAgICAgICAgb3ZlcnJpZGVCcm93c2Vyc2xpc3Q6IFtcIkFuZHJvaWQgNC4xXCIsIFwiaU9TIDcuMVwiLCBcIkNocm9tZSA+IDMxXCIsIFwiZmYgPiAzMVwiLCBcImllID49IDhcIl1cclxuICAgICAgICAgIH0pLFxyXG4gICAgICAgICAgcG9zdENzc1B4VG9SZW0oe1xyXG4gICAgICAgICAgICAvLyBcdTgxRUFcdTkwMDJcdTVFOTRcdUZGMENweD5yZW1cdThGNkNcdTYzNjJcclxuICAgICAgICAgICAgcm9vdFZhbHVlOiAzMiwgLy8gNzVcdTg4NjhcdTc5M0E3NTBcdThCQkVcdThCQTFcdTdBM0ZcdUZGMEMzNy41XHU4ODY4XHU3OTNBMzc1XHU4QkJFXHU4QkExXHU3QTNGIC8vIDFyZW1cdTc2ODRcdTU5MjdcdTVDMEZcclxuICAgICAgICAgICAgdW5pdFByZWNpc2lvbjogNiwgLy9weFx1NTNEOFx1NEUzQXJlbVx1NTQwRVx1NEZERFx1NzU1OVx1NzY4NFx1NUMwRlx1NjU3MFx1NEY0RFx1NjU3MFxyXG4gICAgICAgICAgICBwcm9wTGlzdDogW1wiKlwiXSwgLy8gXHU5NzAwXHU4OTgxXHU4RjZDXHU2MzYyXHU3Njg0XHU1QzVFXHU2MDI3XHVGRjBDXHU4RkQ5XHU5MUNDXHU5MDA5XHU2MkU5XHU1MTY4XHU5MEU4XHU5MEZEXHU4RkRCXHU4ODRDXHU4RjZDXHU2MzYyXHJcbiAgICAgICAgICAgIHNlbGVjdG9yQmxhY2tMaXN0OiBbXSwgLy8gXHU4RkM3XHU2RUU0XHU2Mzg5dmFuLVx1NUYwMFx1NTkzNFx1NzY4NGNsYXNzXHVGRjBDXHU0RTBEXHU4RkRCXHU4ODRDcmVtXHU4RjZDXHU2MzYyXHJcbiAgICAgICAgICAgIG1pblBpeGVsVmFsdWU6IDUsIC8vcHhcdTVDMEZcdTRFOEU2cHhcdTY1RjZcdTRFMERcdTY2RkZcdTYzNjJcdTRFM0FyZW1cclxuICAgICAgICAgICAgLy8gZXhjbHVkZTogLy8gLy8gXHU1RkZEXHU3NTY1XHU1MzA1XHU2NTg3XHU0RUY2XHU4RjZDXHU2MzYycmVtXHJcbiAgICAgICAgICAgIGV4Y2x1ZGU6IC9eKCg/IWg1KS4pKiQvXHJcbiAgICAgICAgICB9KVxyXG4gICAgICAgIF1cclxuICAgICAgfVxyXG4gICAgfSxcclxuICAgIHNlcnZlcjoge1xyXG4gICAgICBoZWFkZXJzOiB7XHJcbiAgICAgICAgXCJBY2Nlc3MtQ29udHJvbC1BbGxvdy1PcmlnaW5cIjogXCIqXCJcclxuICAgICAgfSxcclxuICAgICAgaG9zdDogXCIwLjAuMC4wXCIsXHJcbiAgICAgIHBvcnQ6IDMzMDAsXHJcbiAgICAgIG9wZW46IHRydWUsXHJcbiAgICAgIGNvcnM6IHRydWUsXHJcbiAgICAgIGh0dHBzOiBmYWxzZSxcclxuICAgICAgcHJveHk6IHtcclxuICAgICAgICBcIl4vYXBpXCI6IHtcclxuICAgICAgICAgIHRhcmdldDogYGh0dHBzOi8vcG9ydGFsLnpoaWhhbnl1bi5jb20vYCxcclxuICAgICAgICAgIC8vIHRhcmdldDogYGh0dHBzOi8venQuemp6aG9uZ3RpYW4uY29tL2AsXHJcbiAgICAgICAgICBjaGFuZ2VPcmlnaW46IHRydWVcclxuICAgICAgICAgIC8vIHJld3JpdGU6IHAgPT4gcC5yZXBsYWNlKC9eXFwvd2ViLywgXCJcIilcclxuICAgICAgICB9LFxyXG4gICAgICAgIFwiXi90cmFja3NcIjoge1xyXG4gICAgICAgICAgdGFyZ2V0OiBgaHR0cHM6Ly9hcGlzLm1hcC5xcS5jb20vYCxcclxuICAgICAgICAgIGNoYW5nZU9yaWdpbjogdHJ1ZVxyXG4gICAgICAgICAgLy8gcmV3cml0ZTogcCA9PiBwLnJlcGxhY2UoL15cXC90cmFja3MvLCBcIlwiKVxyXG4gICAgICAgIH1cclxuICAgICAgICAvLyBcIl4vcG9ydGFsLXVzZXJcIjoge1xyXG4gICAgICAgIC8vICAgdGFyZ2V0OiBgaHR0cDovLzEwLjAuMTAuMjQwOjgxNzJgLFxyXG4gICAgICAgIC8vICAgY2hhbmdlT3JpZ2luOiB0cnVlLFxyXG4gICAgICAgIC8vICAgcmV3cml0ZTogcCA9PiBwLnJlcGxhY2UoL15cXC9wb3J0YWwtdXNlci8sIFwiL3BvcnRhbC11c2VyXCIpXHJcbiAgICAgICAgLy8gfSxcclxuICAgICAgICAvLyBcIl4vcG9ydGFsLXNzb1wiOiB7XHJcbiAgICAgICAgLy8gICB0YXJnZXQ6IGBodHRwOi8vMTAuMC4xMC4yNDA6ODE3MWAsXHJcbiAgICAgICAgLy8gICBjaGFuZ2VPcmlnaW46IHRydWUsXHJcbiAgICAgICAgLy8gICByZXdyaXRlOiBwID0+IHAucmVwbGFjZSgvXlxcL3BvcnRhbC1zc28vLCBcIi9wb3J0YWwtc3NvXCIpXHJcbiAgICAgICAgLy8gfVxyXG4gICAgICB9XHJcbiAgICB9LFxyXG4gICAgcGx1Z2luczogY3JlYXRlVml0ZVBsdWdpbnMoKSxcclxuICAgIGJ1aWxkOiB7XHJcbiAgICAgIHNvdXJjZW1hcDogZmFsc2UsXHJcbiAgICAgIG91dERpcjogZmlsZU5hbWUsXHJcbiAgICAgIG1pbmlmeTogXCJ0ZXJzZXJcIiwgLy8gZXNidWlsZFx1NjI1M1x1NTMwNVx1OTAxRlx1NUVBNlx1NjcwMFx1NUZFQlx1RkYwQ3RlcnNlclx1NjI1M1x1NTMwNVx1NEY1M1x1NzlFRlx1NjcwMFx1NUMwRlx1MzAwMlxyXG4gICAgICAvLyBhc3NldHNJbmxpbmVMaW1pdDogNDAwMCwgLy8gXHU1QzBGXHU0RThFXHU4QkU1XHU1MDNDIFx1NTZGRVx1NzI0N1x1NUMwNlx1NjI1M1x1NTMwNVx1NjIxMEJhc2U2NFxyXG4gICAgICB0ZXJzZXJPcHRpb25zOiB7XHJcbiAgICAgICAgY29tcHJlc3M6IHtcclxuICAgICAgICAgIC8vIHdhcm5pbmdzOiBmYWxzZSxcclxuICAgICAgICAgIGRyb3BfY29uc29sZTogZmFsc2UsIC8vXHU2MjUzXHU1MzA1XHU2NUY2XHU1MjIwXHU5NjY0Y29uc29sZVxyXG4gICAgICAgICAgZHJvcF9kZWJ1Z2dlcjogdHJ1ZSAvL1x1NjI1M1x1NTMwNVx1NjVGNlx1NTIyMFx1OTY2NCBkZWJ1Z2dlclxyXG4gICAgICAgICAgLy8gcHVyZV9mdW5jczogW1wiY29uc29sZS5sb2dcIl1cclxuICAgICAgICB9LFxyXG4gICAgICAgIG91dHB1dDoge1xyXG4gICAgICAgICAgLy8gXHU1M0JCXHU2Mzg5XHU2Q0U4XHU5MUNBXHU1MTg1XHU1QkI5XHJcbiAgICAgICAgICBjb21tZW50czogdHJ1ZVxyXG4gICAgICAgIH1cclxuICAgICAgfSxcclxuICAgICAgcmVwb3J0Q29tcHJlc3NlZFNpemU6IGZhbHNlLCAvLyBcdTc5ODFcdTc1MjggZ3ppcCBcdTUzOEJcdTdGMjlcdTU5MjdcdTVDMEZcdTYyQTVcdTU0NEFcdUZGMENcdTUzRUZcdTc1NjVcdTVGQUVcdTUxQ0ZcdTVDMTFcdTYyNTNcdTUzMDVcdTY1RjZcdTk1RjRcclxuICAgICAgLy8gXHU4OUM0XHU1QjlBXHU4OUU2XHU1M0QxXHU4QjY2XHU1NDRBXHU3Njg0IGNodW5rIFx1NTkyN1x1NUMwRlxyXG4gICAgICBjaHVua1NpemVXYXJuaW5nTGltaXQ6IDI1MDAsXHJcbiAgICAgIHJvbGx1cE9wdGlvbnM6IHtcclxuICAgICAgICBvdXRwdXQ6IHtcclxuICAgICAgICAgIC8vIGpzXHU2NzAwXHU1QzBGXHU2MkM2XHU1MzA1XHJcbiAgICAgICAgICBtYW51YWxDaHVua3MoaWQpIHtcclxuICAgICAgICAgICAgaWYgKGlkLmluY2x1ZGVzKFwibm9kZV9tb2R1bGVzXCIpKSB7XHJcbiAgICAgICAgICAgICAgcmV0dXJuIGlkLnRvU3RyaW5nKCkuc3BsaXQoXCJub2RlX21vZHVsZXMvXCIpWzFdLnNwbGl0KFwiL1wiKVswXT8udG9TdHJpbmcoKTtcclxuICAgICAgICAgICAgfVxyXG4gICAgICAgICAgfSxcclxuICAgICAgICAgIC8vIFx1OTc1OVx1NjAwMVx1OEQ0NFx1NkU5MFx1NTIwNlx1N0M3Qlx1NTQ4Q1x1NTMwNVx1ODhDNVxyXG4gICAgICAgICAgY2h1bmtGaWxlTmFtZXM6IGNodW5rSW5mbyA9PiB7XHJcbiAgICAgICAgICAgIGNvbnN0IGZhY2FkZU1vZHVsZUlkID0gY2h1bmtJbmZvLmZhY2FkZU1vZHVsZUlkID8gY2h1bmtJbmZvLmZhY2FkZU1vZHVsZUlkLnNwbGl0KFwiL1wiKSA6IFtdO1xyXG4gICAgICAgICAgICBjb25zdCBmaWxlTmFtZSA9IGZhY2FkZU1vZHVsZUlkW2ZhY2FkZU1vZHVsZUlkLmxlbmd0aCAtIDJdIHx8IFwiW25hbWVdXCI7XHJcbiAgICAgICAgICAgIHJldHVybiBganMvJHtmaWxlTmFtZX0vW25hbWVdLltoYXNoXS5qc2A7XHJcbiAgICAgICAgICB9LFxyXG4gICAgICAgICAgZW50cnlGaWxlTmFtZXM6IFwiYXNzZXRzL2pzL1tuYW1lXS1baGFzaF0uanNcIixcclxuICAgICAgICAgIGFzc2V0RmlsZU5hbWVzOiBcImFzc2V0cy9bZXh0XS9bbmFtZV0tW2hhc2hdLltleHRdXCJcclxuICAgICAgICB9XHJcbiAgICAgIH1cclxuICAgIH1cclxuICB9O1xyXG59KTtcclxuIiwgImNvbnN0IF9fdml0ZV9pbmplY3RlZF9vcmlnaW5hbF9kaXJuYW1lID0gXCJEOlxcXFwyMDIxLjExLjlcXFxcXHU1REU1XHU0RjVDXFxcXHp0cG9ydGFsLXdlYlxcXFxidWlsZFwiO2NvbnN0IF9fdml0ZV9pbmplY3RlZF9vcmlnaW5hbF9maWxlbmFtZSA9IFwiRDpcXFxcMjAyMS4xMS45XFxcXFx1NURFNVx1NEY1Q1xcXFx6dHBvcnRhbC13ZWJcXFxcYnVpbGRcXFxccGx1Z2lucy50c1wiO2NvbnN0IF9fdml0ZV9pbmplY3RlZF9vcmlnaW5hbF9pbXBvcnRfbWV0YV91cmwgPSBcImZpbGU6Ly8vRDovMjAyMS4xMS45LyVFNSVCNyVBNSVFNCVCRCU5Qy96dHBvcnRhbC13ZWIvYnVpbGQvcGx1Z2lucy50c1wiOy8qXHJcbiAqICBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTAgICBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTAgXHUyNTBDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTEwIFx1MjUwQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUxMCBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTBcclxuICogIFx1MjUwMkVzY1x1MjUwMiAgIFx1MjUwMiBGMVx1MjUwMiBGMlx1MjUwMiBGM1x1MjUwMiBGNFx1MjUwMiBcdTI1MDIgRjVcdTI1MDIgRjZcdTI1MDIgRjdcdTI1MDIgRjhcdTI1MDIgXHUyNTAyIEY5XHUyNTAyRjEwXHUyNTAyRjExXHUyNTAyRjEyXHUyNTAyIFx1MjUwMlAvU1x1MjUwMlMgTFx1MjUwMlAvQlx1MjUwMiAgXHUyNTBDXHUyNTEwICAgIFx1MjUwQ1x1MjUxMCAgICBcdTI1MENcdTI1MTBcclxuICogIFx1MjUxNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxOCAgIFx1MjUxNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxOCBcdTI1MTRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTggXHUyNTE0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTE4IFx1MjUxNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxOCAgXHUyNTE0XHUyNTE4ICAgIFx1MjUxNFx1MjUxOCAgICBcdTI1MTRcdTI1MThcclxuICogIFx1MjUwQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxMCBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTAgXHUyNTBDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTEwXHJcbiAqICBcdTI1MDJ+IGBcdTI1MDIhIDFcdTI1MDJAIDJcdTI1MDIjIDNcdTI1MDIkIDRcdTI1MDIlIDVcdTI1MDJeIDZcdTI1MDImIDdcdTI1MDIqIDhcdTI1MDIoIDlcdTI1MDIpIDBcdTI1MDJfIC1cdTI1MDIrID1cdTI1MDIgQmFjU3AgXHUyNTAyIFx1MjUwMkluc1x1MjUwMkhvbVx1MjUwMlBVcFx1MjUwMiBcdTI1MDJOIExcdTI1MDIgLyBcdTI1MDIgKiBcdTI1MDIgLSBcdTI1MDJcclxuICogIFx1MjUxQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUyNCBcdTI1MUNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1M0NcdTI1MDBcdTI1MDBcdTI1MDBcdTI1M0NcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MjQgXHUyNTFDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTI0XHJcbiAqICBcdTI1MDIgVGFiIFx1MjUwMiBRIFx1MjUwMiBXIFx1MjUwMiBFIFx1MjUwMiBSIFx1MjUwMiBUIFx1MjUwMiBZIFx1MjUwMiBVIFx1MjUwMiBJIFx1MjUwMiBPIFx1MjUwMiBQIFx1MjUwMnsgW1x1MjUwMn0gXVx1MjUwMiB8IFxcIFx1MjUwMiBcdTI1MDJEZWxcdTI1MDJFbmRcdTI1MDJQRG5cdTI1MDIgXHUyNTAyIDcgXHUyNTAyIDggXHUyNTAyIDkgXHUyNTAyICAgXHUyNTAyXHJcbiAqICBcdTI1MUNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MjQgXHUyNTE0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTE4IFx1MjUxQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyNCArIFx1MjUwMlxyXG4gKiAgXHUyNTAyIENhcHMgXHUyNTAyIEEgXHUyNTAyIFMgXHUyNTAyIEQgXHUyNTAyIEYgXHUyNTAyIEcgXHUyNTAyIEggXHUyNTAyIEogXHUyNTAyIEsgXHUyNTAyIEwgXHUyNTAyOiA7XHUyNTAyXCIgJ1x1MjUwMiBFbnRlciAgXHUyNTAyICAgICAgICAgICAgICAgXHUyNTAyIDQgXHUyNTAyIDUgXHUyNTAyIDYgXHUyNTAyICAgXHUyNTAyXHJcbiAqICBcdTI1MUNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MjQgICAgIFx1MjUwQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUxMCAgICAgXHUyNTFDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTI0XHJcbiAqICBcdTI1MDIgU2hpZnQgIFx1MjUwMiBaIFx1MjUwMiBYIFx1MjUwMiBDIFx1MjUwMiBWIFx1MjUwMiBCIFx1MjUwMiBOIFx1MjUwMiBNIFx1MjUwMjwgLFx1MjUwMj4gLlx1MjUwMj8gL1x1MjUwMiAgU2hpZnQgICBcdTI1MDIgICAgIFx1MjUwMiBcdTIxOTEgXHUyNTAyICAgICBcdTI1MDIgMSBcdTI1MDIgMiBcdTI1MDIgMyBcdTI1MDIgICBcdTI1MDJcclxuICogIFx1MjUxQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUyNCBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1M0NcdTI1MDBcdTI1MDBcdTI1MDBcdTI1M0NcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTAgXHUyNTFDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTI0IEVcdTI1MDJcdTI1MDJcclxuICogIFx1MjUwMiBDdHJsXHUyNTAyICAgIFx1MjUwMkFsdCBcdTI1MDIgICAgICAgICBTcGFjZSAgICAgICAgIFx1MjUwMiBBbHRcdTI1MDIgICAgXHUyNTAyICAgIFx1MjUwMkN0cmxcdTI1MDIgXHUyNTAyIFx1MjE5MCBcdTI1MDIgXHUyMTkzIFx1MjUwMiBcdTIxOTIgXHUyNTAyIFx1MjUwMiAgIDAgICBcdTI1MDIgLiBcdTI1MDJcdTIxOTBcdTI1MDBcdTI1MThcdTI1MDJcclxuICogIFx1MjUxNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxOCBcdTI1MTRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTggXHUyNTE0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTE4XHJcbiAqL1xyXG5cclxuLypcclxuICogQEF1dGhvcjogd2FuZ2xpbWluZyA5NjIxNTcwNzNAcXEuY29tXHJcbiAqIEBEYXRlOiAyMDIzLTA4LTExIDEwOjEyOjQxXHJcbiAqIEBMYXN0RWRpdG9yczogd2FuZ2xpbWluZyA5NjIxNTcwNzNAcXEuY29tXHJcbiAqIEBMYXN0RWRpdFRpbWU6IDIwMjMtMDgtMTEgMTA6NTk6MjJcclxuICogQERlc2NyaXB0aW9uOlxyXG4gKiBARmlsZVBhdGg6IFxcd29jd2luLWFkbWluXFxidWlsZFxccGx1Z2lucy50c1xyXG4gKlxyXG4gKi9cclxuaW1wb3J0IHsgUGx1Z2luT3B0aW9uIH0gZnJvbSBcInZpdGVcIjtcclxuaW1wb3J0IHsgY3JlYXRlSHRtbFBsdWdpbiB9IGZyb20gXCJ2aXRlLXBsdWdpbi1odG1sXCI7XHJcbmltcG9ydCBDb21wb25lbnRzIGZyb20gXCJ1bnBsdWdpbi12dWUtY29tcG9uZW50cy92aXRlXCI7XHJcbmltcG9ydCB7IFZhbnRSZXNvbHZlciB9IGZyb20gXCJ1bnBsdWdpbi12dWUtY29tcG9uZW50cy9yZXNvbHZlcnNcIjtcclxuaW1wb3J0IHZ1ZSBmcm9tIFwiQHZpdGVqcy9wbHVnaW4tdnVlXCI7XHJcbmltcG9ydCB2dWVKc3ggZnJvbSBcIkB2aXRlanMvcGx1Z2luLXZ1ZS1qc3hcIjtcclxuaW1wb3J0IGVzbGludFBsdWdpbiBmcm9tIFwidml0ZS1wbHVnaW4tZXNsaW50XCI7XHJcbmltcG9ydCB2aXRlQ29tcHJlc3Npb24gZnJvbSBcInZpdGUtcGx1Z2luLWNvbXByZXNzaW9uXCI7XHJcbmltcG9ydCB2dWVTZXR1cEV4dGVuZCBmcm9tIFwidW5wbHVnaW4tdnVlLXNldHVwLWV4dGVuZC1wbHVzL3ZpdGVcIjtcclxuaW1wb3J0IEF1dG9JbXBvcnQgZnJvbSBcInVucGx1Z2luLWF1dG8taW1wb3J0L3ZpdGVcIjsgLy8gXHU4MUVBXHU1MkE4XHU1QkZDXHU1MTY1XHJcbmltcG9ydCByZXNvbHZlRXh0ZXJuYWxzUGx1Z2luIGZyb20gXCJ2aXRlLXBsdWdpbi1yZXNvbHZlLWV4dGVybmFsc1wiO1xyXG4vLyBpbXBvcnQgeyB2aXN1YWxpemVyIH0gZnJvbSBcInJvbGx1cC1wbHVnaW4tdmlzdWFsaXplclwiO1xyXG4vLyBcdTkxNERcdTdGNkVxaWFua3VuXHJcbi8vIGltcG9ydCB7IHJlc29sdmUgfSBmcm9tIFwibm9kZTpwYXRoXCI7XHJcbmltcG9ydCBxaWFua3VuIGZyb20gXCJ2aXRlLXBsdWdpbi1xaWFua3VuXCI7XHJcbi8vIHN2Zy1pY29uXHU2M0QyXHU0RUY2XHJcbi8vIGltcG9ydCB7IGNyZWF0ZVN2Z0ljb25zUGx1Z2luIH0gZnJvbSBcInZpdGUtcGx1Z2luLXN2Zy1pY29uc1wiOyAvL1x1NjVFMFx1NjU0OFxyXG5jb25zdCBwYWNrTmFtZSA9IHJlcXVpcmUoXCIuLi9wYWNrYWdlXCIpLm5hbWU7XHJcblxyXG4vKipcclxuICogXHU1MjFCXHU1RUZBIHZpdGUgXHU2M0QyXHU0RUY2XHJcbiAqIEBwYXJhbSB2aXRlRW52XHJcbiAqL1xyXG5leHBvcnQgY29uc3QgY3JlYXRlVml0ZVBsdWdpbnMgPSAoKTogKFBsdWdpbk9wdGlvbiB8IFBsdWdpbk9wdGlvbltdKVtdID0+IHtcclxuICByZXR1cm4gW1xyXG4gICAgdnVlKCksXHJcbiAgICBDb21wb25lbnRzKHtcclxuICAgICAgcmVzb2x2ZXJzOiBbVmFudFJlc29sdmVyKCldXHJcbiAgICB9KSxcclxuICAgIC8vIHZ1ZSBcdTUzRUZcdTRFRTVcdTRGN0ZcdTc1MjgganN4L3RzeCBcdThCRURcdTZDRDVcclxuICAgIHZ1ZUpzeCgpLFxyXG4gICAgLy8gZXNMaW50IFx1NjJBNVx1OTUxOVx1NEZFMVx1NjA2Rlx1NjYzRVx1NzkzQVx1NTcyOFx1NkQ0Rlx1ODlDOFx1NTY2OFx1NzU0Q1x1OTc2Mlx1NEUwQVxyXG4gICAgZXNsaW50UGx1Z2luKCksXHJcbiAgICAvLyBuYW1lIFx1NTNFRlx1NEVFNVx1NTE5OVx1NTcyOCBzY3JpcHQgXHU2ODA3XHU3QjdFXHU0RTBBXHJcbiAgICB2dWVTZXR1cEV4dGVuZCh7fSksXHJcbiAgICAvLyBjcmVhdGVTdmdJY29uc1BsdWdpbih7XHJcbiAgICAvLyAgIC8vIFx1NjMwN1x1NUI5QVx1OTcwMFx1ODk4MVx1N0YxM1x1NUI1OFx1NzY4NFx1NTZGRVx1NjgwN1x1NjU4N1x1NEVGNlx1NTkzOVx1NzZFRVx1NUY1NVxyXG4gICAgLy8gICBpY29uRGlyczogW3Jlc29sdmUocHJvY2Vzcy5jd2QoKSwgXCJzcmMvYXNzZXRzL3N2Z0ljb25zXCIpXSxcclxuICAgIC8vICAgLy8gXHU2MzA3XHU1QjlBc3ltYm9sSWRcdTY4M0NcdTVGMEZcclxuICAgIC8vICAgc3ltYm9sSWQ6IFwiaWNvbi1bZGlyXS1bbmFtZV1cIixcclxuICAgIC8vICAgLy9zdmdvXHU5ODlEXHU1OTE2XHU5MTREXHU3RjZFXHVGRjBDXHU1MTc3XHU0RjUzXHU5MTREXHU3RjZFXHU1M0MyXHU4MDAzaHR0cHM6Ly9naXRodWIuY29tL3N2Zy9zdmdvXHJcbiAgICAvLyAgIHN2Z29PcHRpb25zOiB7XHJcbiAgICAvLyAgICAgcGx1Z2luczogW1xyXG4gICAgLy8gICAgICAge1xyXG4gICAgLy8gICAgICAgICBuYW1lOiBcInJlbW92ZUF0dHJzXCIsXHJcbiAgICAvLyAgICAgICAgIHBhcmFtczogeyBhdHRyczogW1wiY2xhc3NcIiwgXCJkYXRhLW5hbWVcIiwgXCJmaWxsXCIsIFwic3Ryb2tlXCJdIH1cclxuICAgIC8vICAgICAgIH1cclxuICAgIC8vICAgICBdXHJcbiAgICAvLyAgIH1cclxuICAgIC8vIH0pLFxyXG4gICAgQXV0b0ltcG9ydCh7XHJcbiAgICAgIGltcG9ydHM6IFtcInZ1ZVwiLCBcInZ1ZS1yb3V0ZXJcIiwgXCJwaW5pYVwiXSwgLy8gXHU4MUVBXHU1MkE4XHU1QkZDXHU1MTY1dnVlXHUzMDAxdnVlLXJvdXRlclx1MzAwMXBpbmlhXHU3NkY4XHU1MTczQVBJXHJcbiAgICAgIGR0czogXCJzcmMvYXV0by1pbXBvcnQuZC50c1wiIC8vIFx1NzUxRlx1NjIxMCBgYXV0by1pbXBvcnQuZC50c2AgXHU1MTY4XHU1QzQwXHU1OEYwXHU2NjBFXHJcbiAgICB9KSxcclxuICAgIC8vIFx1OTE0RFx1N0Y2RXFpYW5rdW5cclxuICAgIHFpYW5rdW4oYCR7cGFja05hbWV9YCwge1xyXG4gICAgICB1c2VEZXZNb2RlOiB0cnVlXHJcbiAgICB9KSxcclxuICAgIC8vIFx1NTIxQlx1NUVGQVx1NjI1M1x1NTMwNVx1NTM4Qlx1N0YyOVx1OTE0RFx1N0Y2RVxyXG4gICAgdml0ZUNvbXByZXNzaW9uKHtcclxuICAgICAgdmVyYm9zZTogdHJ1ZSxcclxuICAgICAgZGlzYWJsZTogZmFsc2UsIC8vIFx1NEUwRFx1Nzk4MVx1NzUyOFx1NTM4Qlx1N0YyOVxyXG4gICAgICBkZWxldGVPcmlnaW5GaWxlOiBmYWxzZSwgLy8gXHU1MzhCXHU3RjI5XHU1NDBFXHU2NjJGXHU1NDI2XHU1MjIwXHU5NjY0XHU1MzlGXHU2NTg3XHU0RUY2XHJcbiAgICAgIHRocmVzaG9sZDogMTAyNDAsIC8vIFx1NTM4Qlx1N0YyOVx1NTI0RFx1NjcwMFx1NUMwRlx1NjU4N1x1NEVGNlx1NTkyN1x1NUMwRlxyXG4gICAgICBhbGdvcml0aG06IFwiZ3ppcFwiLCAvLyBcdTUzOEJcdTdGMjlcdTdCOTdcdTZDRDVcclxuICAgICAgZXh0OiBcIi5nelwiIC8vIFx1NjU4N1x1NEVGNlx1N0M3Qlx1NTc4QlxyXG4gICAgfSksXHJcbiAgICAvLyBcdTg5RTNcdTUxQjNcdTlBRDhcdTVGQjdcdTU3MzBcdTU2RkUtLS1cdTYyN0VcdTRFMERcdTUyMzBcdTU0MERcdTc5RjBcdTIwMUNBTWFwXHUyMDFEXHJcbiAgICByZXNvbHZlRXh0ZXJuYWxzUGx1Z2luKHtcclxuICAgICAgQU1hcDogXCJBTWFwXCJcclxuICAgIH0pLFxyXG4gICAgLy8gXHU2Q0U4XHU1MTY1XHU1M0Q4XHU5MUNGXHU1MjMwIGh0bWwgXHU2NTg3XHU0RUY2XHJcbiAgICBjcmVhdGVIdG1sUGx1Z2luKHtcclxuICAgICAgaW5qZWN0OiB7XHJcbiAgICAgICAgZGF0YTogeyB0aXRsZTogXCJcdTk2QzZcdTU2RTJcdTk1RThcdTYyMzdcIiB9XHJcbiAgICAgIH1cclxuICAgIH0pXHJcbiAgICAvLyB2aXN1YWxpemVyKHtcclxuICAgIC8vICAgb3BlbjogdHJ1ZSwgLy9cdTZDRThcdTYxMEZcdThGRDlcdTkxQ0NcdTg5ODFcdThCQkVcdTdGNkVcdTRFM0F0cnVlXHVGRjBDXHU1NDI2XHU1MjE5XHU2NUUwXHU2NTQ4XHJcbiAgICAvLyAgIGd6aXBTaXplOiB0cnVlLFxyXG4gICAgLy8gICBicm90bGlTaXplOiB0cnVlXHJcbiAgICAvLyB9KVxyXG4gIF07XHJcbn07XHJcbiJdLAogICJtYXBwaW5ncyI6ICI7Ozs7Ozs7Ozs7Ozs7Ozs7Ozs7Ozs7Ozs7OztBQUFBO0FBQUE7QUFBQTtBQUFBLE1BQ0UsTUFBUTtBQUFBLE1BQ1IsU0FBVztBQUFBLE1BQ1gsU0FBVztBQUFBLE1BQ1gsYUFBZTtBQUFBLE1BQ2YsUUFBVTtBQUFBLE1BQ1YsTUFBUTtBQUFBLE1BQ1IsU0FBVztBQUFBLFFBQ1QsT0FBUztBQUFBLFFBQ1QsS0FBTztBQUFBLFFBQ1AsY0FBYztBQUFBLFFBQ2QsY0FBYztBQUFBLFFBQ2QsS0FBTztBQUFBLFFBQ1AsS0FBTztBQUFBLFFBQ1AsTUFBUTtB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
