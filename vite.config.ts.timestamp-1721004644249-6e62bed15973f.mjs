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
        "build:prod": "vue-tsc --noEmit --skipLibCheck && cross-env NODE_OPTIONS=--max_old_space_size=8192  vite build --mode prod",
        "build:test": "vue-tsc --noEmit --skipLibCheck  && cross-env NODE_OPTIONS=--max_old_space_size=8192  vite build   --mode dev",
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
          target: `http://portal.zhihanyun.com/`,
          // target: `https://zt.zjzhongtian.com/`,
          changeOrigin: true
          // rewrite: p => p.replace(/^\/web/, "")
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
          // drop_console: false, //打包时删除console
          // drop_debugger: true, //打包时删除 debugger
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
      chunkSizeWarningLimit: 2e3,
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
//# sourceMappingURL=data:application/json;base64,ewogICJ2ZXJzaW9uIjogMywKICAic291cmNlcyI6IFsicGFja2FnZS5qc29uIiwgInZpdGUuY29uZmlnLnRzIiwgImJ1aWxkL3BsdWdpbnMudHMiXSwKICAic291cmNlc0NvbnRlbnQiOiBbIntcclxuICBcIm5hbWVcIjogXCJhZG1pblwiLFxyXG4gIFwicHJpdmF0ZVwiOiBmYWxzZSxcclxuICBcInZlcnNpb25cIjogXCIwLjAuMVwiLFxyXG4gIFwiZGVzY3JpcHRpb25cIjogXCJ2dWUzXHU1NDBFXHU1M0YwXHU3QkExXHU3NDA2XHU3Q0ZCXHU3RURGXHU2QTIxXHU2NzdGXCIsXHJcbiAgXCJhdXRob3JcIjogXCJ3b2N3aW5cIixcclxuICBcInR5cGVcIjogXCJtb2R1bGVcIixcclxuICBcInNjcmlwdHNcIjoge1xyXG4gICAgXCJzZXJ2ZVwiOiBcInZpdGUgLS1tb2RlIGRldlwiLFxyXG4gICAgXCJkZXZcIjogXCJ2dWUtdHNjIC0tbm9FbWl0ICYmIHZpdGUgYnVpbGQgLS1tb2RlIGRldlwiLFxyXG4gICAgXCJidWlsZDpwcm9kXCI6IFwidnVlLXRzYyAtLW5vRW1pdCAtLXNraXBMaWJDaGVjayAmJiBjcm9zcy1lbnYgTk9ERV9PUFRJT05TPS0tbWF4X29sZF9zcGFjZV9zaXplPTgxOTIgIHZpdGUgYnVpbGQgLS1tb2RlIHByb2RcIixcclxuICAgIFwiYnVpbGQ6dGVzdFwiOiBcInZ1ZS10c2MgLS1ub0VtaXQgLS1za2lwTGliQ2hlY2sgICYmIGNyb3NzLWVudiBOT0RFX09QVElPTlM9LS1tYXhfb2xkX3NwYWNlX3NpemU9ODE5MiAgdml0ZSBidWlsZCAgIC0tbW9kZSBkZXZcIixcclxuICAgIFwic2l0XCI6IFwidnVlLXRzYyAtLW5vRW1pdCAmJiB2aXRlIGJ1aWxkIC0tbW9kZSBzaXRcIixcclxuICAgIFwidWF0XCI6IFwidnVlLXRzYyAtLW5vRW1pdCAmJiB2aXRlIGJ1aWxkIC0tbW9kZSB1YXRcIixcclxuICAgIFwicHJvZFwiOiBcInZ1ZS10c2MgLS1ub0VtaXQgJiYgdml0ZSBidWlsZCAtLW1vZGUgcHJvZFwiLFxyXG4gICAgXCJmaXgtbWVtb3J5LWxpbWl0XCI6IFwiY3Jvc3MtZW52IExJTUlUPTgxOTIgaW5jcmVhc2UtbWVtb3J5LWxpbWl0XCIsXHJcbiAgICBcImxpbnQ6cHJldHRpZXJcIjogXCJwcmV0dGllciAtLXdyaXRlIFxcXCJzcmMvKiovKi57anMsdHMsanNvbix0c3gsY3NzLGxlc3Msc2Nzcyx2dWUsaHRtbCxtZH1cXFwiXCIsXHJcbiAgICBcImRlcGxveVwiOiBcImRlcGxveS5zaFwiLFxyXG4gICAgXCJwcmV2aWV3XCI6IFwidml0ZSBwcmV2aWV3XCJcclxuICB9LFxyXG4gIFwiZGVwZW5kZW5jaWVzXCI6IHtcclxuICAgIFwiQGVsZW1lbnQtcGx1cy9pY29ucy12dWVcIjogXCJeMi4xLjBcIixcclxuICAgIFwiQGZ1bGxjYWxlbmRhci9jb3JlXCI6IFwiXjYuMS45XCIsXHJcbiAgICBcIkBmdWxsY2FsZW5kYXIvZGF5Z3JpZFwiOiBcIl42XCIsXHJcbiAgICBcIkBmdWxsY2FsZW5kYXIvaW50ZXJhY3Rpb25cIjogXCJeNi4xLjlcIixcclxuICAgIFwiQGZ1bGxjYWxlbmRhci90aW1lZ3JpZFwiOiBcIl42LjEuOVwiLFxyXG4gICAgXCJAZnVsbGNhbGVuZGFyL3Z1ZTNcIjogXCJeNi4xLjlcIixcclxuICAgIFwiQGdhdXNzemhvdS92dWUzLWRyYWctcmVzaXplLXJvdGF0ZVwiOiBcIl4zLjAuMVwiLFxyXG4gICAgXCJAdGVuY2VudGNsb3VkL2NoYXRcIjogXCJeMy4yLjFcIixcclxuICAgIFwiQHRpbnltY2UvdGlueW1jZS12dWVcIjogXCJeNVwiLFxyXG4gICAgXCJAdnVlLW9mZmljZS9kb2N4XCI6IFwiXjEuNi4yXCIsXHJcbiAgICBcIkB2dWUtb2ZmaWNlL2V4Y2VsXCI6IFwiXjEuNy44XCIsXHJcbiAgICBcIkB2dWUtb2ZmaWNlL3BkZlwiOiBcIl4yLjAuMlwiLFxyXG4gICAgXCJAdnVldXNlL2NvcmVcIjogXCJeMTAuNC4xXCIsXHJcbiAgICBcIkB3YW5nZWRpdG9yL2VkaXRvclwiOiBcIl41LjEuMjNcIixcclxuICAgIFwiQHdhbmdlZGl0b3IvZWRpdG9yLWZvci12dWVcIjogXCJeNS4xLjEyXCIsXHJcbiAgICBcIkB3b2N3aW4vdC11aS1wbHVzXCI6IFwiMS4zLjBcIixcclxuICAgIFwiYWxpLW9zc1wiOiBcIl42LjE4LjFcIixcclxuICAgIFwiYW1mZS1mbGV4aWJsZVwiOiBcIl4yLjIuMVwiLFxyXG4gICAgXCJhbmltYXRlLmNzc1wiOiBcIl40LjEuMVwiLFxyXG4gICAgXCJheGlvc1wiOiBcIl4xLjMuNFwiLFxyXG4gICAgXCJjbGlwYm9hcmRcIjogXCJeMi4wLjExXCIsXHJcbiAgICBcImRheWpzXCI6IFwiXjEuMTEuN1wiLFxyXG4gICAgXCJkZWZhdWx0LXBhc3NpdmUtZXZlbnRzXCI6IFwiXjIuMC4wXCIsXHJcbiAgICBcImRvY3gtcHJldmlld1wiOiBcIl4wLjEuMjBcIixcclxuICAgIFwiZHJpdmVyLmpzXCI6IFwiXjAuOS44XCIsXHJcbiAgICBcImVsZW1lbnQtY2hpbmEtYXJlYS1kYXRhXCI6IFwiXjYuMC4wXCIsXHJcbiAgICBcImVsZW1lbnQtcGx1c1wiOiBcIl4yLjcuMlwiLFxyXG4gICAgXCJmaWxlLXNhdmVyXCI6IFwiXjIuMC41XCIsXHJcbiAgICBcImluY3JlYXNlLW1lbW9yeS1saW1pdFwiOiBcIl4xLjAuN1wiLFxyXG4gICAgXCJqcy1iYXNlNjRcIjogXCJeMy43LjVcIixcclxuICAgIFwianMtbWQ1XCI6IFwiMC43LjNcIixcclxuICAgIFwianN6aXBcIjogXCJeMy4xMC4xXCIsXHJcbiAgICBcImxvZGFzaFwiOiBcIl40LjE3LjIxXCIsXHJcbiAgICBcIm1hdGhqc1wiOiBcIl4xMi4yLjFcIixcclxuICAgIFwibWl0dFwiOiBcIl4zLjAuMFwiLFxyXG4gICAgXCJtb21lbnRcIjogXCJeMi4zMC4xXCIsXHJcbiAgICBcIm5wcm9ncmVzc1wiOiBcIl4wLjIuMFwiLFxyXG4gICAgXCJwZGZqcy1kaXN0XCI6IFwiMi4wLjk0M1wiLFxyXG4gICAgXCJwaW5pYVwiOiBcIl4yLjAuMzNcIixcclxuICAgIFwicGluaWEtcGx1Z2luLXBlcnNpc3RlZHN0YXRlXCI6IFwiXjMuMS4wXCIsXHJcbiAgICBcInBvc3Rjc3MtcHh0b3JlbVwiOiBcIl42LjAuMFwiLFxyXG4gICAgXCJwcmludC1qc1wiOiBcIl4xLjYuMFwiLFxyXG4gICAgXCJxcmNvZGUudnVlXCI6IFwiXjMuNC4xXCIsXHJcbiAgICBcInFyY29kZWpzMi1maXhcIjogXCJeMC4wLjFcIixcclxuICAgIFwicXNcIjogXCJeNi4xMS4xXCIsXHJcbiAgICBcInNvcnRhYmxlanNcIjogXCJeMS4xNS4wXCIsXHJcbiAgICBcInN3aXBlclwiOiBcIl4xMS4wLjNcIixcclxuICAgIFwidGlueW1jZVwiOiBcIl42LjcuMlwiLFxyXG4gICAgXCJ0eXBlc2NyaXB0XCI6IFwiNS4xLjZcIixcclxuICAgIFwidmFudFwiOiBcIl40LjcuM1wiLFxyXG4gICAgXCJ2Y29uc29sZVwiOiBcIl4zLjE1LjFcIixcclxuICAgIFwidnVlXCI6IFwiXjMuMi40N1wiLFxyXG4gICAgXCJ2dWUtYXdlc29tZS1zd2lwZXJcIjogXCJeNS4wLjFcIixcclxuICAgIFwidnVlLWRlbWlcIjogXCJeMC4xNC44XCIsXHJcbiAgICBcInZ1ZS1pMThuXCI6IFwiOVwiLFxyXG4gICAgXCJ2dWUtanNvbnBcIjogXCJeMi4wLjBcIixcclxuICAgIFwidnVlLW1hc29ucnlcIjogXCJeMC4xNi4wXCIsXHJcbiAgICBcInZ1ZS1yb3V0ZXJcIjogXCJeNC4wLjAtYmV0YS4xM1wiLFxyXG4gICAgXCJ2dWVkcmFnZ2FibGVcIjogXCJeNC4xLjBcIlxyXG4gIH0sXHJcbiAgXCJkZXZEZXBlbmRlbmNpZXNcIjoge1xyXG4gICAgXCJAY29tbWl0bGludC9jbGlcIjogXCJeMTcuNC40XCIsXHJcbiAgICBcIkBjb21taXRsaW50L2NvbmZpZy1jb252ZW50aW9uYWxcIjogXCJeMTcuNC40XCIsXHJcbiAgICBcIkB0eXBlcy9qcy1jb29raWVcIjogXCJeMy4wLjNcIixcclxuICAgIFwiQHR5cGVzL2pzLW1kNVwiOiBcIl4wLjcuMFwiLFxyXG4gICAgXCJAdHlwZXMvbnByb2dyZXNzXCI6IFwiXjAuMi4wXCIsXHJcbiAgICBcIkB0eXBlcy9xc1wiOiBcIl42LjkuN1wiLFxyXG4gICAgXCJAdHlwZXMvc29ydGFibGVqc1wiOiBcIl4xLjE1LjFcIixcclxuICAgIFwiQHR5cGVzY3JpcHQtZXNsaW50L2VzbGludC1wbHVnaW5cIjogXCJeNS41NS4wXCIsXHJcbiAgICBcIkB0eXBlc2NyaXB0LWVzbGludC9wYXJzZXJcIjogXCJeNS41NS4wXCIsXHJcbiAgICBcIkB2aXRlanMvcGx1Z2luLXZ1ZVwiOiBcIl40LjEuMFwiLFxyXG4gICAgXCJAdml0ZWpzL3BsdWdpbi12dWUtanN4XCI6IFwiXjMuMC4xXCIsXHJcbiAgICBcIkB2dWUvY29tcGlsZXItc2ZjXCI6IFwiXjMuNC4yMVwiLFxyXG4gICAgXCJhdXRvcHJlZml4ZXJcIjogXCJeMTAuNC4xNlwiLFxyXG4gICAgXCJjcm9zcy1lbnZcIjogXCJeNy4wLjNcIixcclxuICAgIFwiY3otZ2l0XCI6IFwiXjEuNi4xXCIsXHJcbiAgICBcImN6Z1wiOiBcIl4xLjYuMVwiLFxyXG4gICAgXCJlc2xpbnRcIjogXCJeOC4zNi4wXCIsXHJcbiAgICBcImVzbGludC1jb25maWctcHJldHRpZXJcIjogXCJeOC43LjBcIixcclxuICAgIFwiZXNsaW50LXBsdWdpbi1wcmV0dGllclwiOiBcIl40LjIuMVwiLFxyXG4gICAgXCJlc2xpbnQtcGx1Z2luLXZ1ZVwiOiBcIl45LjkuMFwiLFxyXG4gICAgXCJodXNreVwiOiBcIl44LjAuM1wiLFxyXG4gICAgXCJqcy1jb29raWVcIjogXCJeMy4wLjFcIixcclxuICAgIFwianNlbmNyeXB0XCI6IFwiMy4wLjAtcmMuMVwiLFxyXG4gICAgXCJsaW50LXN0YWdlZFwiOiBcIl4xMy4yLjBcIixcclxuICAgIFwicG9zdGNzc1wiOiBcIl44LjQuMjFcIixcclxuICAgIFwicG9zdGNzcy1odG1sXCI6IFwiXjEuNS4wXCIsXHJcbiAgICBcInByZXR0aWVyXCI6IFwiXjIuOC40XCIsXHJcbiAgICBcInJvbGx1cC1wbHVnaW4tdmlzdWFsaXplclwiOiBcIl41LjkuMFwiLFxyXG4gICAgXCJzYXNzXCI6IFwiXjEuNjIuMFwiLFxyXG4gICAgXCJzdGFuZGFyZC12ZXJzaW9uXCI6IFwiXjkuNS4wXCIsXHJcbiAgICBcInN0eWxlbGludFwiOiBcIl4xNS4yLjBcIixcclxuICAgIFwic3R5bGVsaW50LWNvbmZpZy1odG1sXCI6IFwiXjEuMS4wXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctcHJldHRpZXJcIjogXCJeOS4wLjVcIixcclxuICAgIFwic3R5bGVsaW50LWNvbmZpZy1yZWNlc3Mtb3JkZXJcIjogXCJeNC4wLjBcIixcclxuICAgIFwic3R5bGVsaW50LWNvbmZpZy1yZWNvbW1lbmRlZC1zY3NzXCI6IFwiXjkuMC4xXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctcmVjb21tZW5kZWQtdnVlXCI6IFwiXjEuNC4wXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctc3RhbmRhcmRcIjogXCJeMzAuMC4xXCIsXHJcbiAgICBcInN0eWxlbGludC1jb25maWctc3RhbmRhcmQtc2Nzc1wiOiBcIl43LjAuMVwiLFxyXG4gICAgXCJ1bnBsdWdpbi1hdXRvLWltcG9ydFwiOiBcIl4wLjE3LjFcIixcclxuICAgIFwidW5wbHVnaW4tdnVlLWNvbXBvbmVudHNcIjogXCJeMC4yNS4yXCIsXHJcbiAgICBcInVucGx1Z2luLXZ1ZS1zZXR1cC1leHRlbmQtcGx1c1wiOiBcIl4xLjAuMFwiLFxyXG4gICAgXCJ2aXRlXCI6IFwiXjQuMy45XCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLWNvbXByZXNzaW9uXCI6IFwiXjAuNS4xXCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLWVzbGludFwiOiBcIl4xLjguMVwiLFxyXG4gICAgXCJ2aXRlLXBsdWdpbi1odG1sXCI6IFwiXjMuMi4wXCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLXFpYW5rdW5cIjogXCJeMS4wLjE1XCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLXJlc29sdmUtZXh0ZXJuYWxzXCI6IFwiXjAuMi4yXCIsXHJcbiAgICBcInZpdGUtcGx1Z2luLXZ1ZS1zZXR1cC1leHRlbmRcIjogXCJeMC40LjBcIixcclxuICAgIFwidnVlLXRzY1wiOiBcIl4xLjIuMFwiXHJcbiAgfVxyXG59XHJcbiIsICJjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfZGlybmFtZSA9IFwiRDpcXFxcMjAyMS4xMS45XFxcXFx1NURFNVx1NEY1Q1xcXFx6dHBvcnRhbC13ZWJcIjtjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfZmlsZW5hbWUgPSBcIkQ6XFxcXDIwMjEuMTEuOVxcXFxcdTVERTVcdTRGNUNcXFxcenRwb3J0YWwtd2ViXFxcXHZpdGUuY29uZmlnLnRzXCI7Y29uc3QgX192aXRlX2luamVjdGVkX29yaWdpbmFsX2ltcG9ydF9tZXRhX3VybCA9IFwiZmlsZTovLy9EOi8yMDIxLjExLjkvJUU1JUI3JUE1JUU0JUJEJTlDL3p0cG9ydGFsLXdlYi92aXRlLmNvbmZpZy50c1wiO2ltcG9ydCB7IGRlZmluZUNvbmZpZywgbG9hZEVudiwgQ29uZmlnRW52LCBVc2VyQ29uZmlnIH0gZnJvbSBcInZpdGVcIjtcclxuaW1wb3J0IHsgcmVzb2x2ZSB9IGZyb20gXCJwYXRoXCI7XHJcbi8vIGltcG9ydCB7IHdyYXBwZXJFbnYgfSBmcm9tIFwiLi9idWlsZC9nZXRFbnZcIjtcclxuaW1wb3J0IHsgY3JlYXRlVml0ZVBsdWdpbnMgfSBmcm9tIFwiLi9idWlsZC9wbHVnaW5zXCI7XHJcbmltcG9ydCBhdXRvcHJlZml4ZXIgZnJvbSBcImF1dG9wcmVmaXhlclwiO1xyXG5pbXBvcnQgcG9zdENzc1B4VG9SZW0gZnJvbSBcInBvc3Rjc3MtcHh0b3JlbVwiO1xyXG5pbXBvcnQgcGtnIGZyb20gXCIuL3BhY2thZ2UuanNvblwiO1xyXG5pbXBvcnQgZGF5anMgZnJvbSBcImRheWpzXCI7XHJcbi8vIGltcG9ydCBmcyBmcm9tIFwiZnNcIjtcclxuLy8gaHR0cHM6Ly92aXRlanMuZGV2L2NvbmZpZy9cclxuY29uc3QgeyBkZXBlbmRlbmNpZXMsIGRldkRlcGVuZGVuY2llcywgbmFtZSwgdmVyc2lvbiB9ID0gcGtnO1xyXG5jb25zdCBfX0FQUF9JTkZPX18gPSB7XHJcbiAgcGtnOiB7IGRlcGVuZGVuY2llcywgZGV2RGVwZW5kZW5jaWVzLCBuYW1lLCB2ZXJzaW9uIH0sXHJcbiAgbGFzdEJ1aWxkVGltZTogZGF5anMoKS5mb3JtYXQoXCJZWVlZLU1NLUREIEhIOm1tOnNzXCIpXHJcbn07XHJcbi8vIGxldCBSZWdFeHA7XHJcbmV4cG9ydCBkZWZhdWx0IGRlZmluZUNvbmZpZygoeyBtb2RlIH06IENvbmZpZ0Vudik6IFVzZXJDb25maWcgPT4ge1xyXG4gIGNvbnN0IHJvb3QgPSBwcm9jZXNzLmN3ZCgpO1xyXG4gIGNvbnN0IGVudiA9IGxvYWRFbnYobW9kZSwgcm9vdCk7XHJcbiAgLy8gY29uc3Qgb3B0aW1pemVEZXBzRWxlbWVudFBsdXNJbmNsdWRlcyA9IFtcImVsZW1lbnQtcGx1cy9lc1wiLCBcIkB2dWVtYXAvdnVlLWFtYXAvZXNcIl07XHJcbiAgLy8gZnMucmVhZGRpclN5bmMoXCJub2RlX21vZHVsZXMvZWxlbWVudC1wbHVzL2VzL2NvbXBvbmVudHNcIikubWFwKGRpcm5hbWUgPT4ge1xyXG4gIC8vICAgZnMuYWNjZXNzKGBub2RlX21vZHVsZXMvZWxlbWVudC1wbHVzL2VzL2NvbXBvbmVudHMvJHtkaXJuYW1lfS9zdHlsZS9jc3MubWpzYCwgZXJyID0+IHtcclxuICAvLyAgICAgaWYgKCFlcnIpIHtcclxuICAvLyAgICAgICBvcHRpbWl6ZURlcHNFbGVtZW50UGx1c0luY2x1ZGVzLnB1c2goYGVsZW1lbnQtcGx1cy9lcy9jb21wb25lbnRzLyR7ZGlybmFtZX0vc3R5bGUvY3NzYCk7XHJcbiAgLy8gICAgIH1cclxuICAvLyAgIH0pO1xyXG4gIC8vIH0pO1xyXG4gIC8vIGNvbnN0IHZpdGVFbnYgPSB3cmFwcGVyRW52KGVudik7XHJcbiAgbGV0IGZpbGVOYW1lID0gXCJkaXN0XCI7XHJcbiAgLy8gXHU1MTdDXHU1QkI5XHU2MDI3XHVGRjBDXHU0RUU1XHU5NjMyXHU2MjUzXHU1MzA1XHU1RDI5XHU2RTgzXHJcbiAgZmlsZU5hbWUgPSBlbnYuVklURV9BUFBfTkFNRTtcclxuICByZXR1cm4ge1xyXG4gICAgYmFzZTogZW52LlZJVEVfTU9ERSA9PT0gXCJwcm9kdWN0aW9uXCIgPyBcIi4vXCIgOiBcIi9cIixcclxuICAgIHJvb3QsXHJcbiAgICAvLyBvcHRpbWl6ZURlcHM6IHtcclxuICAgIC8vICAgaW5jbHVkZTogb3B0aW1pemVEZXBzRWxlbWVudFBsdXNJbmNsdWRlc1xyXG4gICAgLy8gfSxcclxuICAgIHJlc29sdmU6IHtcclxuICAgICAgYWxpYXM6IHtcclxuICAgICAgICBcIkBcIjogcmVzb2x2ZShfX2Rpcm5hbWUsIFwiLi9zcmNcIiksXHJcbiAgICAgICAgXCJ2dWUtaTE4blwiOiBcInZ1ZS1pMThuL2Rpc3QvdnVlLWkxOG4uY2pzLmpzXCJcclxuICAgICAgfSxcclxuICAgICAgZXh0ZW5zaW9uczogW1wiLmpzXCIsIFwiLnRzXCIsIFwiLmpzeFwiLCBcIi50c3hcIiwgXCIuanNvblwiLCBcIi52dWVcIiwgXCIubWpzXCJdXHJcbiAgICB9LFxyXG4gICAgZGVmaW5lOiB7XHJcbiAgICAgIF9fQVBQX0lORk9fXzogSlNPTi5zdHJpbmdpZnkoX19BUFBfSU5GT19fKVxyXG4gICAgfSxcclxuICAgIGNzczoge1xyXG4gICAgICBwcmVwcm9jZXNzb3JPcHRpb25zOiB7XHJcbiAgICAgICAgc2Nzczoge1xyXG4gICAgICAgICAgYWRkaXRpb25hbERhdGE6IGBAaW1wb3J0IFwiQC9zdHlsZXMvdmFyLnNjc3NcIjtgXHJcbiAgICAgICAgfVxyXG4gICAgICB9LFxyXG4gICAgICBwb3N0Y3NzOiB7XHJcbiAgICAgICAgcGx1Z2luczogW1xyXG4gICAgICAgICAgYXV0b3ByZWZpeGVyKHtcclxuICAgICAgICAgICAgb3ZlcnJpZGVCcm93c2Vyc2xpc3Q6IFtcIkFuZHJvaWQgNC4xXCIsIFwiaU9TIDcuMVwiLCBcIkNocm9tZSA+IDMxXCIsIFwiZmYgPiAzMVwiLCBcImllID49IDhcIl1cclxuICAgICAgICAgIH0pLFxyXG4gICAgICAgICAgcG9zdENzc1B4VG9SZW0oe1xyXG4gICAgICAgICAgICAvLyBcdTgxRUFcdTkwMDJcdTVFOTRcdUZGMENweD5yZW1cdThGNkNcdTYzNjJcclxuICAgICAgICAgICAgcm9vdFZhbHVlOiAzMiwgLy8gNzVcdTg4NjhcdTc5M0E3NTBcdThCQkVcdThCQTFcdTdBM0ZcdUZGMEMzNy41XHU4ODY4XHU3OTNBMzc1XHU4QkJFXHU4QkExXHU3QTNGIC8vIDFyZW1cdTc2ODRcdTU5MjdcdTVDMEZcclxuICAgICAgICAgICAgdW5pdFByZWNpc2lvbjogNiwgLy9weFx1NTNEOFx1NEUzQXJlbVx1NTQwRVx1NEZERFx1NzU1OVx1NzY4NFx1NUMwRlx1NjU3MFx1NEY0RFx1NjU3MFxyXG4gICAgICAgICAgICBwcm9wTGlzdDogW1wiKlwiXSwgLy8gXHU5NzAwXHU4OTgxXHU4RjZDXHU2MzYyXHU3Njg0XHU1QzVFXHU2MDI3XHVGRjBDXHU4RkQ5XHU5MUNDXHU5MDA5XHU2MkU5XHU1MTY4XHU5MEU4XHU5MEZEXHU4RkRCXHU4ODRDXHU4RjZDXHU2MzYyXHJcbiAgICAgICAgICAgIHNlbGVjdG9yQmxhY2tMaXN0OiBbXSwgLy8gXHU4RkM3XHU2RUU0XHU2Mzg5dmFuLVx1NUYwMFx1NTkzNFx1NzY4NGNsYXNzXHVGRjBDXHU0RTBEXHU4RkRCXHU4ODRDcmVtXHU4RjZDXHU2MzYyXHJcbiAgICAgICAgICAgIG1pblBpeGVsVmFsdWU6IDUsIC8vcHhcdTVDMEZcdTRFOEU2cHhcdTY1RjZcdTRFMERcdTY2RkZcdTYzNjJcdTRFM0FyZW1cclxuICAgICAgICAgICAgLy8gZXhjbHVkZTogLy8gLy8gXHU1RkZEXHU3NTY1XHU1MzA1XHU2NTg3XHU0RUY2XHU4RjZDXHU2MzYycmVtXHJcbiAgICAgICAgICAgIGV4Y2x1ZGU6IC9eKCg/IWg1KS4pKiQvXHJcbiAgICAgICAgICB9KVxyXG4gICAgICAgIF1cclxuICAgICAgfVxyXG4gICAgfSxcclxuICAgIHNlcnZlcjoge1xyXG4gICAgICBoZWFkZXJzOiB7XHJcbiAgICAgICAgXCJBY2Nlc3MtQ29udHJvbC1BbGxvdy1PcmlnaW5cIjogXCIqXCJcclxuICAgICAgfSxcclxuICAgICAgaG9zdDogXCIwLjAuMC4wXCIsXHJcbiAgICAgIHBvcnQ6IDMzMDAsXHJcbiAgICAgIG9wZW46IHRydWUsXHJcbiAgICAgIGNvcnM6IHRydWUsXHJcbiAgICAgIGh0dHBzOiBmYWxzZSxcclxuICAgICAgcHJveHk6IHtcclxuICAgICAgICBcIl4vYXBpXCI6IHtcclxuICAgICAgICAgIHRhcmdldDogYGh0dHA6Ly9wb3J0YWwuemhpaGFueXVuLmNvbS9gLFxyXG4gICAgICAgICAgLy8gdGFyZ2V0OiBgaHR0cHM6Ly96dC56anpob25ndGlhbi5jb20vYCxcclxuICAgICAgICAgIGNoYW5nZU9yaWdpbjogdHJ1ZVxyXG4gICAgICAgICAgLy8gcmV3cml0ZTogcCA9PiBwLnJlcGxhY2UoL15cXC93ZWIvLCBcIlwiKVxyXG4gICAgICAgIH1cclxuICAgICAgICAvLyBcIl4vcG9ydGFsLXVzZXJcIjoge1xyXG4gICAgICAgIC8vICAgdGFyZ2V0OiBgaHR0cDovLzEwLjAuMTAuMjQwOjgxNzJgLFxyXG4gICAgICAgIC8vICAgY2hhbmdlT3JpZ2luOiB0cnVlLFxyXG4gICAgICAgIC8vICAgcmV3cml0ZTogcCA9PiBwLnJlcGxhY2UoL15cXC9wb3J0YWwtdXNlci8sIFwiL3BvcnRhbC11c2VyXCIpXHJcbiAgICAgICAgLy8gfSxcclxuICAgICAgICAvLyBcIl4vcG9ydGFsLXNzb1wiOiB7XHJcbiAgICAgICAgLy8gICB0YXJnZXQ6IGBodHRwOi8vMTAuMC4xMC4yNDA6ODE3MWAsXHJcbiAgICAgICAgLy8gICBjaGFuZ2VPcmlnaW46IHRydWUsXHJcbiAgICAgICAgLy8gICByZXdyaXRlOiBwID0+IHAucmVwbGFjZSgvXlxcL3BvcnRhbC1zc28vLCBcIi9wb3J0YWwtc3NvXCIpXHJcbiAgICAgICAgLy8gfVxyXG4gICAgICB9XHJcbiAgICB9LFxyXG4gICAgcGx1Z2luczogY3JlYXRlVml0ZVBsdWdpbnMoKSxcclxuICAgIGJ1aWxkOiB7XHJcbiAgICAgIHNvdXJjZW1hcDogZmFsc2UsXHJcbiAgICAgIG91dERpcjogZmlsZU5hbWUsXHJcbiAgICAgIG1pbmlmeTogXCJ0ZXJzZXJcIiwgLy8gZXNidWlsZFx1NjI1M1x1NTMwNVx1OTAxRlx1NUVBNlx1NjcwMFx1NUZFQlx1RkYwQ3RlcnNlclx1NjI1M1x1NTMwNVx1NEY1M1x1NzlFRlx1NjcwMFx1NUMwRlx1MzAwMlxyXG4gICAgICAvLyBhc3NldHNJbmxpbmVMaW1pdDogNDAwMCwgLy8gXHU1QzBGXHU0RThFXHU4QkU1XHU1MDNDIFx1NTZGRVx1NzI0N1x1NUMwNlx1NjI1M1x1NTMwNVx1NjIxMEJhc2U2NFxyXG4gICAgICB0ZXJzZXJPcHRpb25zOiB7XHJcbiAgICAgICAgY29tcHJlc3M6IHtcclxuICAgICAgICAgIC8vIHdhcm5pbmdzOiBmYWxzZSxcclxuICAgICAgICAgIC8vIGRyb3BfY29uc29sZTogZmFsc2UsIC8vXHU2MjUzXHU1MzA1XHU2NUY2XHU1MjIwXHU5NjY0Y29uc29sZVxyXG4gICAgICAgICAgLy8gZHJvcF9kZWJ1Z2dlcjogdHJ1ZSwgLy9cdTYyNTNcdTUzMDVcdTY1RjZcdTUyMjBcdTk2NjQgZGVidWdnZXJcclxuICAgICAgICAgIC8vIHB1cmVfZnVuY3M6IFtcImNvbnNvbGUubG9nXCJdXHJcbiAgICAgICAgfSxcclxuICAgICAgICBvdXRwdXQ6IHtcclxuICAgICAgICAgIC8vIFx1NTNCQlx1NjM4OVx1NkNFOFx1OTFDQVx1NTE4NVx1NUJCOVxyXG4gICAgICAgICAgY29tbWVudHM6IHRydWVcclxuICAgICAgICB9XHJcbiAgICAgIH0sXHJcbiAgICAgIHJlcG9ydENvbXByZXNzZWRTaXplOiBmYWxzZSwgLy8gXHU3OTgxXHU3NTI4IGd6aXAgXHU1MzhCXHU3RjI5XHU1OTI3XHU1QzBGXHU2MkE1XHU1NDRBXHVGRjBDXHU1M0VGXHU3NTY1XHU1RkFFXHU1MUNGXHU1QzExXHU2MjUzXHU1MzA1XHU2NUY2XHU5NUY0XHJcbiAgICAgIC8vIFx1ODlDNFx1NUI5QVx1ODlFNlx1NTNEMVx1OEI2Nlx1NTQ0QVx1NzY4NCBjaHVuayBcdTU5MjdcdTVDMEZcclxuICAgICAgY2h1bmtTaXplV2FybmluZ0xpbWl0OiAyMDAwLFxyXG4gICAgICByb2xsdXBPcHRpb25zOiB7XHJcbiAgICAgICAgb3V0cHV0OiB7XHJcbiAgICAgICAgICAvLyBqc1x1NjcwMFx1NUMwRlx1NjJDNlx1NTMwNVxyXG4gICAgICAgICAgbWFudWFsQ2h1bmtzKGlkKSB7XHJcbiAgICAgICAgICAgIGlmIChpZC5pbmNsdWRlcyhcIm5vZGVfbW9kdWxlc1wiKSkge1xyXG4gICAgICAgICAgICAgIHJldHVybiBpZC50b1N0cmluZygpLnNwbGl0KFwibm9kZV9tb2R1bGVzL1wiKVsxXS5zcGxpdChcIi9cIilbMF0/LnRvU3RyaW5nKCk7XHJcbiAgICAgICAgICAgIH1cclxuICAgICAgICAgIH0sXHJcbiAgICAgICAgICAvLyBcdTk3NTlcdTYwMDFcdThENDRcdTZFOTBcdTUyMDZcdTdDN0JcdTU0OENcdTUzMDVcdTg4QzVcclxuICAgICAgICAgIGNodW5rRmlsZU5hbWVzOiBjaHVua0luZm8gPT4ge1xyXG4gICAgICAgICAgICBjb25zdCBmYWNhZGVNb2R1bGVJZCA9IGNodW5rSW5mby5mYWNhZGVNb2R1bGVJZCA/IGNodW5rSW5mby5mYWNhZGVNb2R1bGVJZC5zcGxpdChcIi9cIikgOiBbXTtcclxuICAgICAgICAgICAgY29uc3QgZmlsZU5hbWUgPSBmYWNhZGVNb2R1bGVJZFtmYWNhZGVNb2R1bGVJZC5sZW5ndGggLSAyXSB8fCBcIltuYW1lXVwiO1xyXG4gICAgICAgICAgICByZXR1cm4gYGpzLyR7ZmlsZU5hbWV9L1tuYW1lXS5baGFzaF0uanNgO1xyXG4gICAgICAgICAgfSxcclxuICAgICAgICAgIGVudHJ5RmlsZU5hbWVzOiBcImFzc2V0cy9qcy9bbmFtZV0tW2hhc2hdLmpzXCIsXHJcbiAgICAgICAgICBhc3NldEZpbGVOYW1lczogXCJhc3NldHMvW2V4dF0vW25hbWVdLVtoYXNoXS5bZXh0XVwiXHJcbiAgICAgICAgfVxyXG4gICAgICB9XHJcbiAgICB9XHJcbiAgfTtcclxufSk7XHJcbiIsICJjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfZGlybmFtZSA9IFwiRDpcXFxcMjAyMS4xMS45XFxcXFx1NURFNVx1NEY1Q1xcXFx6dHBvcnRhbC13ZWJcXFxcYnVpbGRcIjtjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfZmlsZW5hbWUgPSBcIkQ6XFxcXDIwMjEuMTEuOVxcXFxcdTVERTVcdTRGNUNcXFxcenRwb3J0YWwtd2ViXFxcXGJ1aWxkXFxcXHBsdWdpbnMudHNcIjtjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfaW1wb3J0X21ldGFfdXJsID0gXCJmaWxlOi8vL0Q6LzIwMjEuMTEuOS8lRTUlQjclQTUlRTQlQkQlOUMvenRwb3J0YWwtd2ViL2J1aWxkL3BsdWdpbnMudHNcIjsvKlxyXG4gKiAgXHUyNTBDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTEwICAgXHUyNTBDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTEwIFx1MjUwQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUxMCBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTAgXHUyNTBDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTEwXHJcbiAqICBcdTI1MDJFc2NcdTI1MDIgICBcdTI1MDIgRjFcdTI1MDIgRjJcdTI1MDIgRjNcdTI1MDIgRjRcdTI1MDIgXHUyNTAyIEY1XHUyNTAyIEY2XHUyNTAyIEY3XHUyNTAyIEY4XHUyNTAyIFx1MjUwMiBGOVx1MjUwMkYxMFx1MjUwMkYxMVx1MjUwMkYxMlx1MjUwMiBcdTI1MDJQL1NcdTI1MDJTIExcdTI1MDJQL0JcdTI1MDIgIFx1MjUwQ1x1MjUxMCAgICBcdTI1MENcdTI1MTAgICAgXHUyNTBDXHUyNTEwXHJcbiAqICBcdTI1MTRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTggICBcdTI1MTRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTggXHUyNTE0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTE4IFx1MjUxNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxOCBcdTI1MTRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTggIFx1MjUxNFx1MjUxOCAgICBcdTI1MTRcdTI1MTggICAgXHUyNTE0XHUyNTE4XHJcbiAqICBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTAgXHUyNTBDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTJDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTEwIFx1MjUwQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUxMFxyXG4gKiAgXHUyNTAyfiBgXHUyNTAyISAxXHUyNTAyQCAyXHUyNTAyIyAzXHUyNTAyJCA0XHUyNTAyJSA1XHUyNTAyXiA2XHUyNTAyJiA3XHUyNTAyKiA4XHUyNTAyKCA5XHUyNTAyKSAwXHUyNTAyXyAtXHUyNTAyKyA9XHUyNTAyIEJhY1NwIFx1MjUwMiBcdTI1MDJJbnNcdTI1MDJIb21cdTI1MDJQVXBcdTI1MDIgXHUyNTAyTiBMXHUyNTAyIC8gXHUyNTAyICogXHUyNTAyIC0gXHUyNTAyXHJcbiAqICBcdTI1MUNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MjQgXHUyNTFDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTI0IFx1MjUxQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyNFxyXG4gKiAgXHUyNTAyIFRhYiBcdTI1MDIgUSBcdTI1MDIgVyBcdTI1MDIgRSBcdTI1MDIgUiBcdTI1MDIgVCBcdTI1MDIgWSBcdTI1MDIgVSBcdTI1MDIgSSBcdTI1MDIgTyBcdTI1MDIgUCBcdTI1MDJ7IFtcdTI1MDJ9IF1cdTI1MDIgfCBcXCBcdTI1MDIgXHUyNTAyRGVsXHUyNTAyRW5kXHUyNTAyUERuXHUyNTAyIFx1MjUwMiA3IFx1MjUwMiA4IFx1MjUwMiA5IFx1MjUwMiAgIFx1MjUwMlxyXG4gKiAgXHUyNTFDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTJDXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTI0IFx1MjUxNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxOCBcdTI1MUNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1M0NcdTI1MDBcdTI1MDBcdTI1MDBcdTI1M0NcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MjQgKyBcdTI1MDJcclxuICogIFx1MjUwMiBDYXBzIFx1MjUwMiBBIFx1MjUwMiBTIFx1MjUwMiBEIFx1MjUwMiBGIFx1MjUwMiBHIFx1MjUwMiBIIFx1MjUwMiBKIFx1MjUwMiBLIFx1MjUwMiBMIFx1MjUwMjogO1x1MjUwMlwiICdcdTI1MDIgRW50ZXIgIFx1MjUwMiAgICAgICAgICAgICAgIFx1MjUwMiA0IFx1MjUwMiA1IFx1MjUwMiA2IFx1MjUwMiAgIFx1MjUwMlxyXG4gKiAgXHUyNTFDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTJDXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTI0ICAgICBcdTI1MENcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTAgICAgIFx1MjUxQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyNFxyXG4gKiAgXHUyNTAyIFNoaWZ0ICBcdTI1MDIgWiBcdTI1MDIgWCBcdTI1MDIgQyBcdTI1MDIgViBcdTI1MDIgQiBcdTI1MDIgTiBcdTI1MDIgTSBcdTI1MDI8ICxcdTI1MDI+IC5cdTI1MDI/IC9cdTI1MDIgIFNoaWZ0ICAgXHUyNTAyICAgICBcdTI1MDIgXHUyMTkxIFx1MjUwMiAgICAgXHUyNTAyIDEgXHUyNTAyIDIgXHUyNTAyIDMgXHUyNTAyICAgXHUyNTAyXHJcbiAqICBcdTI1MUNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1M0NcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MkNcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MjQgXHUyNTBDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTNDXHUyNTAwXHUyNTAwXHUyNTAwXHUyNTEwIFx1MjUxQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzQ1x1MjUwMFx1MjUwMFx1MjUwMFx1MjUyNCBFXHUyNTAyXHUyNTAyXHJcbiAqICBcdTI1MDIgQ3RybFx1MjUwMiAgICBcdTI1MDJBbHQgXHUyNTAyICAgICAgICAgU3BhY2UgICAgICAgICBcdTI1MDIgQWx0XHUyNTAyICAgIFx1MjUwMiAgICBcdTI1MDJDdHJsXHUyNTAyIFx1MjUwMiBcdTIxOTAgXHUyNTAyIFx1MjE5MyBcdTI1MDIgXHUyMTkyIFx1MjUwMiBcdTI1MDIgICAwICAgXHUyNTAyIC4gXHUyNTAyXHUyMTkwXHUyNTAwXHUyNTE4XHUyNTAyXHJcbiAqICBcdTI1MTRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MzRcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MDBcdTI1MTggXHUyNTE0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTM0XHUyNTAwXHUyNTAwXHUyNTAwXHUyNTE4IFx1MjUxNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUzNFx1MjUwMFx1MjUwMFx1MjUwMFx1MjUxOFxyXG4gKi9cclxuXHJcbi8qXHJcbiAqIEBBdXRob3I6IHdhbmdsaW1pbmcgOTYyMTU3MDczQHFxLmNvbVxyXG4gKiBARGF0ZTogMjAyMy0wOC0xMSAxMDoxMjo0MVxyXG4gKiBATGFzdEVkaXRvcnM6IHdhbmdsaW1pbmcgOTYyMTU3MDczQHFxLmNvbVxyXG4gKiBATGFzdEVkaXRUaW1lOiAyMDIzLTA4LTExIDEwOjU5OjIyXHJcbiAqIEBEZXNjcmlwdGlvbjpcclxuICogQEZpbGVQYXRoOiBcXHdvY3dpbi1hZG1pblxcYnVpbGRcXHBsdWdpbnMudHNcclxuICpcclxuICovXHJcbmltcG9ydCB7IFBsdWdpbk9wdGlvbiB9IGZyb20gXCJ2aXRlXCI7XHJcbmltcG9ydCB7IGNyZWF0ZUh0bWxQbHVnaW4gfSBmcm9tIFwidml0ZS1wbHVnaW4taHRtbFwiO1xyXG5pbXBvcnQgQ29tcG9uZW50cyBmcm9tIFwidW5wbHVnaW4tdnVlLWNvbXBvbmVudHMvdml0ZVwiO1xyXG5pbXBvcnQgeyBWYW50UmVzb2x2ZXIgfSBmcm9tIFwidW5wbHVnaW4tdnVlLWNvbXBvbmVudHMvcmVzb2x2ZXJzXCI7XHJcbmltcG9ydCB2dWUgZnJvbSBcIkB2aXRlanMvcGx1Z2luLXZ1ZVwiO1xyXG5pbXBvcnQgdnVlSnN4IGZyb20gXCJAdml0ZWpzL3BsdWdpbi12dWUtanN4XCI7XHJcbmltcG9ydCBlc2xpbnRQbHVnaW4gZnJvbSBcInZpdGUtcGx1Z2luLWVzbGludFwiO1xyXG5pbXBvcnQgdml0ZUNvbXByZXNzaW9uIGZyb20gXCJ2aXRlLXBsdWdpbi1jb21wcmVzc2lvblwiO1xyXG5pbXBvcnQgdnVlU2V0dXBFeHRlbmQgZnJvbSBcInVucGx1Z2luLXZ1ZS1zZXR1cC1leHRlbmQtcGx1cy92aXRlXCI7XHJcbmltcG9ydCBBdXRvSW1wb3J0IGZyb20gXCJ1bnBsdWdpbi1hdXRvLWltcG9ydC92aXRlXCI7IC8vIFx1ODFFQVx1NTJBOFx1NUJGQ1x1NTE2NVxyXG5pbXBvcnQgcmVzb2x2ZUV4dGVybmFsc1BsdWdpbiBmcm9tIFwidml0ZS1wbHVnaW4tcmVzb2x2ZS1leHRlcm5hbHNcIjtcclxuLy8gaW1wb3J0IHsgdmlzdWFsaXplciB9IGZyb20gXCJyb2xsdXAtcGx1Z2luLXZpc3VhbGl6ZXJcIjtcclxuLy8gXHU5MTREXHU3RjZFcWlhbmt1blxyXG4vLyBpbXBvcnQgeyByZXNvbHZlIH0gZnJvbSBcIm5vZGU6cGF0aFwiO1xyXG5pbXBvcnQgcWlhbmt1biBmcm9tIFwidml0ZS1wbHVnaW4tcWlhbmt1blwiO1xyXG4vLyBzdmctaWNvblx1NjNEMlx1NEVGNlxyXG4vLyBpbXBvcnQgeyBjcmVhdGVTdmdJY29uc1BsdWdpbiB9IGZyb20gXCJ2aXRlLXBsdWdpbi1zdmctaWNvbnNcIjsgLy9cdTY1RTBcdTY1NDhcclxuY29uc3QgcGFja05hbWUgPSByZXF1aXJlKFwiLi4vcGFja2FnZVwiKS5uYW1lO1xyXG5cclxuLyoqXHJcbiAqIFx1NTIxQlx1NUVGQSB2aXRlIFx1NjNEMlx1NEVGNlxyXG4gKiBAcGFyYW0gdml0ZUVudlxyXG4gKi9cclxuZXhwb3J0IGNvbnN0IGNyZWF0ZVZpdGVQbHVnaW5zID0gKCk6IChQbHVnaW5PcHRpb24gfCBQbHVnaW5PcHRpb25bXSlbXSA9PiB7XHJcbiAgcmV0dXJuIFtcclxuICAgIHZ1ZSgpLFxyXG4gICAgQ29tcG9uZW50cyh7XHJcbiAgICAgIHJlc29sdmVyczogW1ZhbnRSZXNvbHZlcigpXVxyXG4gICAgfSksXHJcbiAgICAvLyB2dWUgXHU1M0VGXHU0RUU1XHU0RjdGXHU3NTI4IGpzeC90c3ggXHU4QkVEXHU2Q0Q1XHJcbiAgICB2dWVKc3goKSxcclxuICAgIC8vIGVzTGludCBcdTYyQTVcdTk1MTlcdTRGRTFcdTYwNkZcdTY2M0VcdTc5M0FcdTU3MjhcdTZENEZcdTg5QzhcdTU2NjhcdTc1NENcdTk3NjJcdTRFMEFcclxuICAgIGVzbGludFBsdWdpbigpLFxyXG4gICAgLy8gbmFtZSBcdTUzRUZcdTRFRTVcdTUxOTlcdTU3Mjggc2NyaXB0IFx1NjgwN1x1N0I3RVx1NEUwQVxyXG4gICAgdnVlU2V0dXBFeHRlbmQoe30pLFxyXG4gICAgLy8gY3JlYXRlU3ZnSWNvbnNQbHVnaW4oe1xyXG4gICAgLy8gICAvLyBcdTYzMDdcdTVCOUFcdTk3MDBcdTg5ODFcdTdGMTNcdTVCNThcdTc2ODRcdTU2RkVcdTY4MDdcdTY1ODdcdTRFRjZcdTU5MzlcdTc2RUVcdTVGNTVcclxuICAgIC8vICAgaWNvbkRpcnM6IFtyZXNvbHZlKHByb2Nlc3MuY3dkKCksIFwic3JjL2Fzc2V0cy9zdmdJY29uc1wiKV0sXHJcbiAgICAvLyAgIC8vIFx1NjMwN1x1NUI5QXN5bWJvbElkXHU2ODNDXHU1RjBGXHJcbiAgICAvLyAgIHN5bWJvbElkOiBcImljb24tW2Rpcl0tW25hbWVdXCIsXHJcbiAgICAvLyAgIC8vc3Znb1x1OTg5RFx1NTkxNlx1OTE0RFx1N0Y2RVx1RkYwQ1x1NTE3N1x1NEY1M1x1OTE0RFx1N0Y2RVx1NTNDMlx1ODAwM2h0dHBzOi8vZ2l0aHViLmNvbS9zdmcvc3Znb1xyXG4gICAgLy8gICBzdmdvT3B0aW9uczoge1xyXG4gICAgLy8gICAgIHBsdWdpbnM6IFtcclxuICAgIC8vICAgICAgIHtcclxuICAgIC8vICAgICAgICAgbmFtZTogXCJyZW1vdmVBdHRyc1wiLFxyXG4gICAgLy8gICAgICAgICBwYXJhbXM6IHsgYXR0cnM6IFtcImNsYXNzXCIsIFwiZGF0YS1uYW1lXCIsIFwiZmlsbFwiLCBcInN0cm9rZVwiXSB9XHJcbiAgICAvLyAgICAgICB9XHJcbiAgICAvLyAgICAgXVxyXG4gICAgLy8gICB9XHJcbiAgICAvLyB9KSxcclxuICAgIEF1dG9JbXBvcnQoe1xyXG4gICAgICBpbXBvcnRzOiBbXCJ2dWVcIiwgXCJ2dWUtcm91dGVyXCIsIFwicGluaWFcIl0sIC8vIFx1ODFFQVx1NTJBOFx1NUJGQ1x1NTE2NXZ1ZVx1MzAwMXZ1ZS1yb3V0ZXJcdTMwMDFwaW5pYVx1NzZGOFx1NTE3M0FQSVxyXG4gICAgICBkdHM6IFwic3JjL2F1dG8taW1wb3J0LmQudHNcIiAvLyBcdTc1MUZcdTYyMTAgYGF1dG8taW1wb3J0LmQudHNgIFx1NTE2OFx1NUM0MFx1NThGMFx1NjYwRVxyXG4gICAgfSksXHJcbiAgICAvLyBcdTkxNERcdTdGNkVxaWFua3VuXHJcbiAgICBxaWFua3VuKGAke3BhY2tOYW1lfWAsIHtcclxuICAgICAgdXNlRGV2TW9kZTogdHJ1ZVxyXG4gICAgfSksXHJcbiAgICAvLyBcdTUyMUJcdTVFRkFcdTYyNTNcdTUzMDVcdTUzOEJcdTdGMjlcdTkxNERcdTdGNkVcclxuICAgIHZpdGVDb21wcmVzc2lvbih7XHJcbiAgICAgIHZlcmJvc2U6IHRydWUsXHJcbiAgICAgIGRpc2FibGU6IGZhbHNlLCAvLyBcdTRFMERcdTc5ODFcdTc1MjhcdTUzOEJcdTdGMjlcclxuICAgICAgZGVsZXRlT3JpZ2luRmlsZTogZmFsc2UsIC8vIFx1NTM4Qlx1N0YyOVx1NTQwRVx1NjYyRlx1NTQyNlx1NTIyMFx1OTY2NFx1NTM5Rlx1NjU4N1x1NEVGNlxyXG4gICAgICB0aHJlc2hvbGQ6IDEwMjQwLCAvLyBcdTUzOEJcdTdGMjlcdTUyNERcdTY3MDBcdTVDMEZcdTY1ODdcdTRFRjZcdTU5MjdcdTVDMEZcclxuICAgICAgYWxnb3JpdGhtOiBcImd6aXBcIiwgLy8gXHU1MzhCXHU3RjI5XHU3Qjk3XHU2Q0Q1XHJcbiAgICAgIGV4dDogXCIuZ3pcIiAvLyBcdTY1ODdcdTRFRjZcdTdDN0JcdTU3OEJcclxuICAgIH0pLFxyXG4gICAgLy8gXHU4OUUzXHU1MUIzXHU5QUQ4XHU1RkI3XHU1NzMwXHU1NkZFLS0tXHU2MjdFXHU0RTBEXHU1MjMwXHU1NDBEXHU3OUYwXHUyMDFDQU1hcFx1MjAxRFxyXG4gICAgcmVzb2x2ZUV4dGVybmFsc1BsdWdpbih7XHJcbiAgICAgIEFNYXA6IFwiQU1hcFwiXHJcbiAgICB9KSxcclxuICAgIC8vIFx1NkNFOFx1NTE2NVx1NTNEOFx1OTFDRlx1NTIzMCBodG1sIFx1NjU4N1x1NEVGNlxyXG4gICAgY3JlYXRlSHRtbFBsdWdpbih7XHJcbiAgICAgIGluamVjdDoge1xyXG4gICAgICAgIGRhdGE6IHsgdGl0bGU6IFwiXHU5NkM2XHU1NkUyXHU5NUU4XHU2MjM3XCIgfVxyXG4gICAgICB9XHJcbiAgICB9KVxyXG4gICAgLy8gdmlzdWFsaXplcih7XHJcbiAgICAvLyAgIG9wZW46IHRydWUsIC8vXHU2Q0U4XHU2MTBGXHU4RkQ5XHU5MUNDXHU4OTgxXHU4QkJFXHU3RjZFXHU0RTNBdHJ1ZVx1RkYwQ1x1NTQyNlx1NTIxOVx1NjVFMFx1NjU0OFxyXG4gICAgLy8gICBnemlwU2l6ZTogdHJ1ZSxcclxuICAgIC8vICAgYnJvdGxpU2l6ZTogdHJ1ZVxyXG4gICAgLy8gfSlcclxuICBdO1xyXG59O1xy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
