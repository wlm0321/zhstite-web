<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-05 16:33:37
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-08-29 14:51:11
//  * @Description: 
 * @FilePath: \ztportal-web\src\views\system\loginSystem\loginSystem.vue
 * 
-->
<template>
  <div class="loginSystem">
    <!-- btn_header -->
    <radioGroupBtn v-model:btnDefault="btnDefault" @change-btn="changeBtn" :radioGroupList="radioGroupList"> </radioGroupBtn>
    <!-- content -->
    <!-- 样式选择 -->
    <div class="login_content mt20" v-if="defaultShowTab[$t('system.styleSelection')]">
      <div v-for="(styI, styJ) in styleImg" :key="styJ" class="styleImg">
        <img :src="styI?.thumbnail" alt="" class="img" />
        <!-- sysConfigId -->
        <div class="default_sysConfig">
          <div class="sysConfig_style" v-if="styI.code === loginSystemInfo?.loginStyleInfo?.code">
            <el-icon :size="24" color="#54B201">
              <CircleCheckFilled />
            </el-icon>
          </div>
          <div class="default_style" v-else></div>
        </div>
        <div class="flex-box flex-between style_content flex-ver-v">
          <span class="text">{{ styI.intro }}</span>
          <el-button class="btn" type="primary" round plain>预览</el-button>
        </div>
      </div>
    </div>
    <!-- 安全设置 -->
    <div class="safetyConfig" v-if="defaultShowTab[$t('system.securitySetting')]">
      <t-layout-page>
        <t-layout-page-item>
          <t-table :table="table" :columns="table.columns" :isShowPagination="false" />
        </t-layout-page-item>
      </t-layout-page>
    </div>
    <ConfigDialog class="ConfigDialog" ref="configRef" @refresh="refresh" v-bind="{ ...ConfigDialogType }"> </ConfigDialog>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from "vue";
import radioGroupBtn from "@/components/radioButton/index.vue";
import ConfigDialog from "./configDialog.vue";
import { loginConfigInfo, loginStyles } from "@/api/System/loginConfig";
import { organization } from "./type";
import { limitsOperator } from "@/utils";
import { cloneDeep } from "lodash";
import { useI18n } from "vue-i18n";
const { t } = useI18n();
let $t = t;
const btnDefault = ref("样式选择");
const defaultShowTab = computed(() => {
  return { [btnDefault.value]: true };
});
const radioGroupList = reactive(
  limitsOperator(
    cloneDeep([
      { label: "样式选择", code: "161120" },
      { label: "安全设置", code: "716099" }
    ])
  )
);
let styleImg = ref<organization.styleImg[]>([]);
let loginSystemInfo = ref();
const configRef = ref<InstanceType<typeof ConfigDialog> | null>(null);
let ConfigDialogType = ref({});
const refresh = () => {
  //刷新
  changeBtn(btnDefault.value);
};

// 配置
const configuration = (row: any) => {
  console.log(loginSystemInfo.value);
  ConfigDialogType.value = {
    type: row.id,
    name: row.name,
    row: loginSystemInfo.value
  };
  configRef.value?.openDialog();
};
let operator = [
  {
    code: "595102",
    text: "配置",
    fun: configuration
  }
];
const table = reactive({
  // border: true,
  firstColumn: { type: "index", fixed: true },
  // total: 0,
  // currentPage: 1,
  // pageSize: 10,
  data: [
    {
      id: 1,
      name: "是否允许多端同时登陆",
      status: ""
    },
    {
      id: 2,
      name: "输错多次禁止登录数",
      status: ""
    },
    {
      id: 3,
      name: "多次输入禁止登录时间(秒)",
      status: ""
    }
  ],
  // 表头数据
  columns: [
    { prop: "name", label: "设置项", minWidth: "180" },
    { prop: "status", label: "选项", minWidth: "80" }
  ],
  operator: []
});
// 选择当前展示的总页码
// const handlesSizeChange = (val: number) => {
//   console.log("选择当前展示的总页码", val);
//   table.pageSize = val;
// };
// // 选择当前页码
// const handlesCurrentChange = (val: number) => {
//   console.log("选择当前页码", val);
//   table.currentPage = val;
// };
//登录详情
const getLoginConfigInfo = async () => {
  let res = await loginConfigInfo();
  if (res.code === 20000) {
    loginSystemInfo.value = res.data;
  }
};
//登录样式列表
const getLoginStyles = async () => {
  // let postD
  let res = await loginStyles();
  if (res.code === 20000) {
    styleImg.value = res.data.array;
    // table.total = res.data.totalPage;
  }
};
const changeBtn = async (val: string) => {
  switch (val) {
    case t("system.styleSelection"):
      getLoginStyles();
      getLoginConfigInfo();
      break;
    case t("system.securitySetting"):
      await getLoginConfigInfo();
      table.data[0].status = loginSystemInfo.value.multipleLogin ? "是" : "否";
      table.data[1].status = loginSystemInfo.value.loginNum;
      table.data[2].status = loginSystemInfo.value.loginTime;
      table.operator = limitsOperator(cloneDeep(operator));
      break;
  }
};
onMounted(() => {
  getLoginStyles();
  getLoginConfigInfo();
});
// 配置
</script>
<style scoped lang="scss">
.loginSystem {
  background-color: var(--el-color-white);
  height: 100%;
  overflow: auto;
  .login_content {
    display: flex;
    flex-wrap: wrap;
    padding: 0px 20px;

    .styleImg {
      height: 210px;
      width: 283px;
      position: relative;

      .img {
        width: 100%;
        height: 100%;
      }

      .default_sysConfig {
        position: absolute;
        top: 10px;
        right: 10px;

        .default_style {
          width: 24px;
          height: 24px;
          border-radius: 50%;
          border: 1px solid #ffffff;
          background: rgba(254, 254, 254, 0.23);
        }
      }

      .style_content {
        padding: 0 8px;

        .text {
          font-size: 14px;
          color: var(--el-menu-text-color);
        }
      }
    }
  }
  // :deep(.safetyConfig) {
  //   .header_wrap {
  //     display: none;
  //   }
  // }
}
:deep(.ConfigDialog .el-dialog__body) {
  padding: 10px;
}
</style>
