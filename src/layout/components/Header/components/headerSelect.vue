<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-08-28 16:38:21
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 16:38:19
 * @Description: 
 * @FilePath: \ztportal-web\src\layout\components\Header\components\headerSelect.vue
 * 
-->
<template>
  <div class="headerSelect">
    <t-layout-page>
      <t-select
        v-if="selectList.length > 1"
        :filterable="false"
        :clearable="false"
        placeholder="请选择"
        :modelValue="selectVlaue"
        :optionSource="selectList"
        valueCustom="label"
        @change="selectChange"
        width="145px"
        :class="'over-nowrap'"
      />
      <div class="select_text over-nowrap" v-else>
        {{ selectVlaue }}
      </div>
    </t-layout-page>
  </div>
</template>

<script setup lang="ts" name="headerSelect">
// import { ref } from "vue";
// import { useRouter } from "vue-router";
import { useTheme } from "@/hooks/useTheme";
import { myPortalList } from "@/api/home";
const { configurationSystem } = useTheme();
import { useGlobalStore } from "@/store/modules/global";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const globalStore = useGlobalStore();
const selectVlaue = computed(() => globalStore.selectVlaue);
const selectList = computed(() => globalStore.selectList);
const selectChange = async (label: any) => {
  let nameList: any = selectList.value.filter(item => item.label === label);
  let key = nameList[0]?.key;
  if (userInfo.value.type === 105) {
    configurationSystem("workbench/processApproval");
  } else {
    configurationSystem(key);
  }
  // console.log(nameList[0]?.organizeId, "nameList[0]?.organizeId");
  globalStore.setGlobalState("selectVlaue", label);
  globalStore.setGlobalState("selectOrganizeId", nameList[0]?.portalType === 101 ? null : nameList[0]?.organizeId);
};
//根据门户列表 指定跳转到默认页面
const getMyPortalList = async () => {
  let res = await myPortalList();
  if (res.code === 20000) {
    let hasDefaultPortal = res.data.array.filter((item: { defaultPortal: number }) => item.defaultPortal === 1); //有默认跳转页面的情况下
    // 0607 没有默认的情况下 取portalType =101 集团门户
    if (!hasDefaultPortal.length) {
      hasDefaultPortal = res.data.array.filter((portalI: any) => portalI.portalType === 101);
    }
    let selectList = res.data.array.map((item: any) => {
      return {
        label: item.name,
        key: "workbench",
        organizeId: item.organizeId,
        portalType: item.portalType
      };
    });
    // 类型为101 中天控股集团 organizeId 为null
    // globalStore.setGlobalState("headerSelectInfo", [{ label: res.data.array[0]?.name, key: "workbench" }]);
    globalStore.setGlobalState("headerSelectInfo", [{ label: hasDefaultPortal[0]?.name, key: "workbench" }]);
    globalStore.setGlobalState("selectVlaue", hasDefaultPortal[0]?.name);
    globalStore.setGlobalState(
      "selectOrganizeId",
      hasDefaultPortal[0]?.portalType === 101 ? null : hasDefaultPortal[0]?.organizeId
    );
    globalStore.setGlobalState("selectList", selectList);
  }
};
onMounted(() => {
  getMyPortalList();
});
</script>

<style scoped lang="scss">
.headerSelect {
  padding-left: 12px;
}
:deep(.t_layout_page) {
  padding: 0;

  .el-select {
    min-width: 130px;
  }
  .el-select__wrapper {
    background: transparent;
    color: #ffffff;
    box-shadow: none;
  }
  .el-select__icon {
    color: #fff;
  }
  .el-select__placeholder {
    color: #fff;
  }
  .el-select .el-input__wrapper {
    background: transparent;
    box-shadow: none;

    .el-input__inner {
      color: var(--el-color-white);
      text-align: center;
      --el-input-placeholder-color: var(--el-color-white);
    }

    .el-input__suffix,
    .el-select__caret {
      color: var(--el-color-white);
    }
    .el-input__inner {
      font-weight: 800;
    }
    .el-input__suffix-inner > :first-child {
      margin: 0;
    }
  }
}
.select_text,
:deep(.el-select__selected-item span) {
  font-weight: 800;
  color: var(--el-color-white);
  text-align: center;
  min-width: 130px;
  font-size: 16px;
  width: 130px;
  text-align: left;
}
</style>
