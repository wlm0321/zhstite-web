<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-11-06 09:02:59
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-03-19 18:50:19
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbenchConfiguration\configuration\components\dialog\configurationDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="configurationDialog">
    <!-- configDialog -->
    <div class="configDialog flex-box">
      <!-- config_left -->
      <div class="config_left">
        <div class="left_text">组件选择</div>
        <div
          class="module flex-box"
          v-for="(modI, modJ) in props.moduleList"
          :key="modJ + 'moduleList'"
          @click="chooseModule(modI, modJ)"
          :class="{ chooseSelect: modJ === chooseIndex }"
        >
          <div class="mr15">
            <img class="img" src="https://test-bucket.zhihanyun.com/portal/chairmanDynamic_icon.png" alt="" />
          </div>
          <div class="name">{{ modI.name }}</div>
        </div>
      </div>
      <!-- config_right -->
      <div class="config_right ml10">
        <div class="right_text">组件预览</div>
        <div class="right_content flex-box">
          <transition
            mode="out-in"
            enter-active-class="animate__animated animate__slideInLeft"
            leave-active-class="animate__animated animate__slideOutLeft"
            :duration="{ enter: 800, leave: 800 }"
          >
            <div class="pc_preview flex-box flex-direction-c" v-if="pcImgShow">
              <div class="flx-align-center pcIcon mt20 mb28">
                <img src="@/assets/workbenchConfiguration/configPc_preview.png" alt="" class="img_icon" />
                <span class="text ml10">电脑端</span>
              </div>
              <div class="pcImg" :class="{ selectBor: pcImg_preview }">
                <img v-show="pcImg_preview" :src="pcImg_preview" alt="" class="pcImg_preview" />
                <img
                  v-show="pcImg_preview"
                  src="@/assets/workbenchConfiguration/config_select.png"
                  alt=""
                  class="config_select"
                />
              </div>
            </div>
          </transition>
          <transition
            mode="out-in"
            enter-active-class="animate__animated animate__slideInRight"
            leave-active-class="animate__animated animate__slideOutRight"
            :duration="{ enter: 800, leave: 800 }"
          >
            <div class="mobile_preview ml19 flex-direction-c" v-if="mobileImgShow">
              <div class="flex-box pcIcon mt20 mb28">
                <img class="img_icon" src="@/assets/workbenchConfiguration/configMobile_preview.png" alt="" />
                <span class="text ml10">移动端（展示）</span>
              </div>
              <div class="mobileImg" v-show="mobileImg_preview">
                <img :src="mobileImg_preview" alt="" class="mobileImg_preview" />
              </div>
            </div>
          </transition>
        </div>
        <div class="hint mt18">*具体展示根据布局自适应调整</div>
        <!-- footer_btn -->
        <div class="footer_btn">
          <el-button type="primary" class="btn" @click="affirmAdd">添加</el-button>
          <el-button class="btn" @click="cancel">取消</el-button>
        </div>
      </div>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import "animate.css";
import dialogCom from "@/components/dialog/index.vue";
import { defalutColumnsOne } from "../../type";

const props = withDefaults(defineProps<defalutColumnsOne.configType>(), {
  moduleList: () => [],
  moduleALlList: () => []
});
const emits = defineEmits(["chooseComponent"]);

const configurationDialog = ref<InstanceType<typeof dialogCom> | null>(null);
let chooseIndex = ref(null); //  current的index
const currentObj = ref(); // current的Module
const DialogProps = { title: "工作台配置", footer: false, width: "1150px", height: "588px" };
const pcImg_preview = ref("https://test-bucket.zhihanyun.com/portal/chairmanDynamic_icon.png");
const pcImgShow = ref(true);
const mobileImg_preview = ref("https://test-bucket.zhihanyun.com/portal/chairmanDynamic_icon.png");
const mobileImgShow = ref(true);

const chooseModule = (item: { module: any }, index: any) => {
  chooseIndex.value = index;
  currentObj.value = props.moduleALlList.filter((cur: any) => cur.code === item.module);
  pcImgShow.value = false;
  mobileImgShow.value = false;
  nextTick(() => {
    pcImg_preview.value = "https://test-bucket.zhihanyun.com/portal/chairmanDynamic_pc.png";
    mobileImg_preview.value = "https://test-bucket.zhihanyun.com/portal/chairmanDynamic_mobile.png";
    pcImgShow.value = true;
    mobileImgShow.value = true;
  });
};
const affirmAdd = () => {
  emits("chooseComponent", currentObj.value);
  cancel();
};
const cancel = () => {
  configurationDialog.value!.dialogVisible = false;
  pcImgShow.value = false;
  mobileImgShow.value = false;
  pcImg_preview.value = "";
  mobileImg_preview.value = "";
};
const openDialog = () => {
  chooseIndex.value = null;
  pcImgShow.value = true;
  mobileImgShow.value = true;
  configurationDialog.value?.openDialog();
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.configDialog {
  height: 527px;
  overflow: hidden;

  .config_left {
    background: #fff;
    width: 160px;
    border-radius: 6px;
    font-weight: 600;
    color: #333333;
    overflow-y: scroll;

    .left_text {
      margin: 10px 0 6px 16px;
      height: 22px;
      font-size: 16px;
      line-height: 22px;
    }

    .module {
      margin: 0 4px;
      padding-left: 16px;
      height: 40px;
      border-radius: 6px;
      width: 100%;
      align-items: center;

      .img {
        width: 16px;
        height: 16px;
        vertical-align: middle;
      }

      .name {
        font-size: 14px;
        font-family: PingFangSC-Semibold, PingFang SC;
        font-weight: 600;
      }

      &:hover {
        cursor: pointer;
        background: #e5edff;
        border-radius: 6px;
        color: #2e65df;
      }
    }
    .chooseSelect {
      background: #e5edff;
      border-radius: 6px;
      color: #2e65df;
    }
  }

  .config_right {
    padding: 20px;
    flex: 1;
    border-radius: 6px;
    background: #fff;

    .right_text {
      height: 22px;
      font-size: 16px;
      font-family: PingFangSC-Semibold, PingFang SC;
      font-weight: 600;
      color: #333333;
      line-height: 22px;
    }

    .right_content {
      overflow: hidden;
      z-index: 10;
    }

    .pc_preview,
    .mobile_preview {
      overflow: hidden;

      .img_icon {
        width: 30px;
        height: 30px;
      }

      .text {
        font-weight: 600;
        font-size: 16px;
      }

      .pcImg {
        width: 624px;
        height: 262px;
        position: relative;
        border-radius: 6px;

        .pcImg_preview {
          width: 100%;
          height: 100%;
        }

        .config_select {
          position: absolute;
          top: 0;
          right: 0;
          width: 44px;
          height: 40px;
        }
      }
      .selectBor {
        border: 1px solid #2e65df;
      }

      .mobileImg {
        width: 100%;
        height: 239px;
        border-radius: 6px;

        .mobileImg_preview {
          width: 100%;
          height: 100%;
        }
      }
    }

    .pc_preview {
      width: 624px;
    }

    .mobile_preview {
      width: 279px;
    }

    .hint {
      color: #fa6400;
      font-size: 13px;
    }

    .footer_btn {
      margin-top: 53px;

      .btn {
        width: 100px;
        border-radius: 4px;
        height: 32px;
      }
    }
  }
}
</style>
