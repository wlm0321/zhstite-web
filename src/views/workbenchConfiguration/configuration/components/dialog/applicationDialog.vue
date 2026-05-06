<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-10-28 13:11:38
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-10-30 09:29:14
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbenchConfiguration\configuration\components\dialog\applicationDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="applicationDialog" @submit="submitForm">
    <!-- 左右布局 code应用 -->
    <div class="application_flex flex-box">
      <!-- 已选应用 -->
      <div class="selectedCode">
        <div v-for="(appI, appJ) in apps" :key="appJ + 'apps'" class="apps mr25 mb15">
          <img :src="appI.icon" alt="" class="icon" />
          <span class="name">{{ appI?.name }}</span>
          <img src="@/assets/workbenchConfiguration/config_delete.png" alt="" class="delete" @click="deleteCode(appI, appJ)" />
        </div>
      </div>
      <!-- 可选应用 -->
      <div class="choosableCode">
        <div class="h3 mb20">应用选择</div>
        <div class="appList flex-box mb14" v-for="(listI, listJ) in appsList" :key="listJ + 'appList'">
          <div class="list_left flex-box flex-ver">
            <img :src="listI.icon" alt="" class="img mr11" />
            <span class="name">{{ listI.name }}</span>
          </div>
          <div class="btnBox">
            <el-button size="small" v-if="!ifShow(listI.code)" round class="addBtn" @click="addCode(listI)">添加</el-button>
            <el-button size="small" disabled plain round v-if="ifShow(listI.code)">已添加</el-button>
          </div>
        </div>
      </div>
    </div>
  </dialogCom>
</template>

<script setup lang="ts" name="applicationDialog">
import dialogCom from "@/components/dialog/index.vue";
import { defalutColumnsOne } from "../../type";
import { customAppList } from "@/api/index";
const applicationDialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "快捷应用", footer: true, footerBtnText: "保存", width: "754px" };
const props = withDefaults(defineProps<defalutColumnsOne.appsType>(), {
  apps: () => []
});
const emits = defineEmits(["changeApps"]);
// const { proxy } = getCurrentInstance() as any;
// const $ElMessage = proxy.$ElMessage;
const apps = ref();
const appsList = ref();
const getCustomAppList = async () => {
  let res = await customAppList();
  if (res.code === 20000) {
    appsList.value = res.data.array;
  }
};
const submitForm = async () => {
  emits("changeApps", apps.value);
};
const ifShow = (code: any) => {
  let flag = apps.value.some((item: { code: any }) => item.code === code);
  return flag;
};
const deleteCode = (val: any, index: any) => {
  apps.value.splice(index, 1);
};
const addCode = (val: any) => {
  apps.value.push(val);
};
const openDialog = () => {
  getCustomAppList();
  applicationDialog.value?.openDialog();
};
const closeDialog = () => {
  getCustomAppList();
  applicationDialog.value!.dialogVisible = false;
};
watch(
  () => props.apps,
  newVal => {
    apps.value = newVal;
  },
  { immediate: true }
);
onMounted(() => {});
defineExpose({ openDialog, closeDialog });
</script>

<style scoped lang="scss">
.application_flex {
  width: 754px;
  background: #fff;
  height: 511px;

  .selectedCode {
    width: 524px;
    padding: 15px 0 15px 21px;

    .apps {
      height: 86px;
      display: inline-flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      position: relative;

      .icon {
        width: 54px;
        height: 54px;
        margin-bottom: 12px;
      }

      .delete {
        position: absolute;
        top: 0;
        right: 0;
        width: 18px;
        height: 18px;
        cursor: pointer;
      }

      .name {
        height: 20px;
        font-size: 14px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #333333;
        line-height: 20px;
      }
    }
  }

  .choosableCode {
    width: 220px;
    background: #f8faff;
    padding: 15px 17px;
    overflow: hidden;
    overflow-y: scroll;

    .h3 {
      font-size: 16px;
      font-family: PingFangHK-Medium, PingFangHK;
      font-weight: 500;
      color: #333333;
      line-height: 16px;
    }

    .appList {
      align-items: center;
      justify-content: space-between;

      .img {
        width: 30px;
        height: 30px;
      }

      .name {
        font-size: 12px;
        font-family: PingFangSC-Regular, PingFang SC;
        font-weight: 400;
        color: #333333;
        line-height: 12px;
      }

      .btnBox {
        .addBtn {
          width: 62px;
          border: 1px solid #2e65df;
          color: #2e65df;
        }
      }
    }
  }
}
</style>
