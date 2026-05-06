<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2024-09-04 15:34:27
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-09-04 16:31:11
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\visibleConfigRange.vue
 * 
-->
<template>
  <div class="visibleConfigRangeDialog">
    <dialogCom v-bind="DialogProps" ref="Dialog" :customClass="'organizationDialog'" @submit="submit">
      <div class="visibleConfigRange flex-box">
        <span>可见门户范围：</span>
        <el-select v-model="organizeIdsData" placeholder="请选择" style="width: 70%" multiple clearable>
          <el-option v-for="item in organizesList" :key="item.id" :label="item.shortName" :value="item.organizeId" />
        </el-select>
      </div>
    </dialogCom>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";
import { portalOrganizes } from "@/api/System/visibleConfiguration";
import { staffVisibleConfigEdit } from "@/api/System/visibleConfiguration/index";
const { proxy } = getCurrentInstance() as any;
const $ElMessage = proxy.$ElMessage;
const DialogProps = { title: "配置范围", footer: true };
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const props = defineProps<{ staffRow: any }>();
// 所有门户单位下拉
const organizesList: any = ref([]);
const organizeIdsData = ref();
const openDialog = async () => {
  !organizesList.value.length && (await getPortalOrganizes());
  Dialog.value?.openDialog();
};
const closeDialog = () => {
  Dialog.value?.cancel();
  organizeIdsData.value = [];
};
const emits = defineEmits(["refresh"]);

const submit = async () => {
  let postData = {
    staffVisibleConfigId: props.staffRow.staffVisibleConfigId,
    organizeIds: organizeIdsData.value
  };
  let res = await staffVisibleConfigEdit(postData);
  if (res.code === 20000) {
    $ElMessage.success({ message: "配置成功" });
    emits("refresh");
  }
};
// 所有门户单位列表（不含权限）
const getPortalOrganizes = async () => {
  let res = await portalOrganizes();
  if (res.code === 20000) {
    organizesList.value = res.data.array;
  }
};
watch(
  () => props.staffRow,
  () => {
    organizeIdsData.value = props.staffRow?.organizeIds || [];
  },
  {
    immediate: true
  }
);
defineExpose({ openDialog, closeDialog });
</script>

<style scoped lang="scss">
.visibleConfigRange {
  align-items: center;
  background: #fff;
  padding: 20px;
}
</style>
