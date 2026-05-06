<template>
  <main style="width: 100%">
    <editor
      class="editor"
      api-key="t64xeck6usyxp1oqytnxg5cys1q9hwbr06rixfooqi7gbrmp"
      v-model="myValue"
      ref="editorRef"
      :init="init"
      :disabled="disabled"
      :id="tinymceId"
    ></editor>
  </main>
</template>
<script setup lang="ts">
import { ref, onMounted, watch } from "vue";
import Editor from "@tinymce/tinymce-vue";
import common from "@/utils/oss";

const emits = defineEmits(["getContent"]);
const props = defineProps({
  value: {
    type: String,
    default: () => {
      return "";
    }
  },
  baseUrl: {
    type: String,
    default: ""
  },
  disabled: {
    type: Boolean,
    default: false
  },
  plugins: {
    type: [String, Array],
    default: "lists  table"
  }, //必填
  toolbar: {
    type: [String, Array],
    default:
      "codesample bold italic underline alignleft aligncenter alignright alignjustify | undo redo | formatselect | fontselect | fontsizeselect | forecolor backcolor | bullist numlist outdent indent | lists link table code | removeformat"
  } //必填
});
const editorRef = ref();
//用于接收外部传递进来的富文本
const myValue = ref(props.value);
const tinymceId = ref("vue-tinymce-" + +new Date() + ((Math.random() * 1000).toFixed(0) + ""));
//定义一个对象 init初始化
// const init = {
//   language_url: "/public/tinymce/langs/zh_CN.js", //引入语言包文件
//   language: "zh_CN", //语言类型
//   readonly: false,
//   plugins:
//     "print preview searchreplace autolink directionality visualblocks visualchars fullscreen image link media template code codesample table charmap hr pagebreak nonbreaking anchor insertdatetime advlist lists wordcount textpattern autosave",
//   toolbar:
//     "fullscreen undo redo restoredraft  | forecolor backcolor bold italic underline fontselect fontsizeselect  | formatselect  |\
// 				alignleft aligncenter alignright alignjustify outdent indent | bullist numlist | cut copy paste pastetext| blockquote subscript superscript removeformat  | code selectall | indent2em lineheight formatpainter axupimgs |\
//                 table image media charmap emoticons hr pagebreak insertdatetime print preview ",
//   fontsize_formats: "12px 14px 16px 18px 20px 22px 24px 28px 32px 36px 48px 56px 72px", //字体大小
//   font_formats:
//     "微软雅黑=Microsoft YaHei,Helvetica Neue,PingFang SC,sans-serif;苹果苹方=PingFang SC,Microsoft YaHei,sans-serif;宋体=simsun,serif;仿宋体=FangSong,serif;黑体=SimHei,sans-serif;Arial=arial,helvetica,sans-serif;Arial Black=arial black,avant garde;Book Antiqua=book antiqua,palatino;",
//   menu: {
//     //顶部菜单管理
//     edit: { title: "编辑", items: "undo redo | cut copy paste pastetext | selectall" },
//     insert: { title: "插入", items: "link image  |  hr" },
//     view: { title: "查看", items: "visualaid" }
//   }
//   // images_upload_handler: (blobInfo: any, success: any) => {
//   //   const img = "data:image/jpeg;base64," + blobInfo.base64();
//   //   success(img);
//   // }
// };
const init = reactive({
  readonly: false,
  selector: "#" + tinymceId.value, //富文本编辑器的id,
  language_url: "/tinymce/langs/zh_CN.js", // 语言包的路径，具体路径看自己的项目，文档后面附上中文js文件
  language: "zh_CN", //语言
  skin_url: "/tinymce/skins/ui/oxide", // skin路径，具体路径看自己的项目
  min_height: 500, //编辑器高度
  branding: false, //是否禁用“Powered by TinyMCE”
  menubar: true, //顶部菜单栏显示
  paste_data_images: false, //开启图片复制粘贴
  // external_plugins: {
  //   powerpaste: "/tinymce/powerpaste/plugin.min.js"
  // },
  // powerpaste_word_import: "merge", // 参数可以是propmt, merge, clear，效果自行切换对比
  // powerpaste_html_import: "merge", // propmt, merge, clear
  // powerpaste_allow_local_images: true,
  // paste_as_text: true,
  image_dimensions: false, //去除宽高属性
  promotion: false, //去点头部Upgrade按钮（注意）
  plugins: [
    "advlist",
    "autolink",
    "link",
    "image",
    "lists",
    "charmap",
    "preview",
    "anchor",
    "pagebreak",
    "searchreplace",
    "wordcount",
    "visualblocks",
    "visualchars",
    "code",
    "fullscreen",
    "insertdatetime",
    "media",
    "table",
    "emoticons",
    "help"
  ], //这里的数据是在props里面就定义好了的
  toolbar:
    "undo redo | styles | bold italic | alignleft aligncenter alignright alignjustify | " +
    "bullist numlist outdent indent | link image | print preview media fullscreen | " +
    "forecolor backcolor emoticons | help",
  font_family_formats:
    "Arial=arial,helvetica,sans-serif;果苹方=PingFang SC; 宋体=SimSun; 微软雅黑=Microsoft Yahei; Impact=impact,chicago; Courier New=courier new,courier,monospace; AkrutiKndPadmini=Akpdmi-n;宋体=宋体;黑体=黑体;仿宋=仿宋;微软雅黑=微软雅黑;楷体-GB2312=楷体-GB2312;Arial Black=arial black,avant garde;Book Antiqua=book antiqua,palatino;",
  font_size_formats: "8px 10px 12px 14px 16px 18px 24px 36px 48px ",
  // paste_convert_word_fake_lists: false, // 插入word文档需要该属性
  paste_webkit_styles: "all",
  paste_merge_formats: true,
  nonbreaking_force_tab: false,
  paste_auto_cleanup_on_paste: false,
  file_picker_types: "file",
  content_css: "/public/tinymce/skins/content/default/content.css", //以css文件方式自定义可编辑区域的css样式，css文件需自己创建并引入
  //图片上传
  images_upload_handler: (blobInfo: any) =>
    new Promise((resolve, reject) => {
      console.log(blobInfo.blob(), blobInfo.name(), "blobInfo");
      let file = blobInfo.blob();
      if (file.size / 1024 / 1024 > 10) {
        reject({ message: "上传失败，图片大小请控制在 10M 以内", remove: true });
        return;
      } else {
        common.bucketUpload(
          file,
          (res: any) => {
            console.log(res);
            if (res) {
              resolve(res.aliyunAddress); //上传成功，在成功函数里填入图片路径
            } else {
              reject("HTTP Error: 上传失败" + res.data.code);
              return;
            }
          },
          (err: any) => {
            console.log(err);
          }
        );
      }
    }),
  // 文件上传
  file_picker_callback: (callback: any, value: any, meta: any) => {
    // Provide file and text for the link dialog
    if (meta.filetype == "file") {
      callback("mypage.html", { text: "My text" });
    }

    // Provide image and alt text for the image dialog
    if (meta.filetype == "image") {
      callback("myimage.jpg", { alt: "My alt text" });
    }

    // Provide alternative source and posted for the media dialog
    if (meta.filetype == "media") {
      callback("movie.mp4", { source2: "alt.ogg", poster: "image.jpg" });
    }
  }
});
//监听外部传递进来的的数据变化
watch(
  () => props.value,
  () => {
    myValue.value = props.value;
    let cnt = editorRef.value.getEditor()?.getContent({ format: "text" });
    let text = cnt?.replace(/\s*/g, "");
    let cons = {
      value: myValue.value,
      text: text
    };
    emits("getContent", cons);
  }
);
//监听富文本中的数据变化
watch(
  () => myValue.value,
  () => {
    let cnt = editorRef.value.getEditor()?.getContent({ format: "text" });
    // console.log(editorRef.value.getEditor());
    let text = cnt?.replace(/\s*/g, "");
    let cons = {
      value: myValue.value,
      text: text
    };
    emits("getContent", cons);
  }
);
//在onMounted中初始化编辑器
onMounted(() => {
  console.log(editorRef.value);
  // tinymce.init({});
});
defineExpose({ editorRef });
</script>
<style lang="scss">
:deep(.editor) {
  img {
    width: 50%;
    height: 50%;
  }
}
</style>
