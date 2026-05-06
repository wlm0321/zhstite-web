<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 14:05:12
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-03-20 17:30:45
 * @Description: 
 * @FilePath: \ztportal-web\src\views\workbench\manageSystem\components\organizationDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="Dialog" :customClass="'organizationDialog'" @submit="save">
    <div class="addorganiza flex-box flex-direction-c">
      <el-input :suffix-icon="Search" v-model="parentId" placeholder="请输入搜索关键词" @input="onQueryChanged" />
      <frameComponentTree
        :title="title"
        ref="dialogComTree"
        :type="props.type"
        :width="'100%'"
        class="mt10"
        :showCheckbox="props.showCheckbox"
        :defaultProps="defaultProps"
        :defaultCheckedKeys="defaultChecked"
        :accessCode="props.accessCode"
      >
      </frameComponentTree>
    </div>
  </dialogCom>
</template>

<script setup lang="ts" name="organizationDialog">
import { Search } from "@element-plus/icons-vue";
import { ref, watch } from "vue";
import frameComponentTree from "./freeComponent.vue";
// import { defineComponent ,reactive,ref} from "vue";
import dialogCom from "@/components/dialog/index.vue";
const dialogComTree = ref();
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const title = ref("");
const parentId = ref();

interface OrgDefault {
  defaultChecked?: [];
  treeTitle?: string;
  showCheckbox?: boolean;
  type?: string | number;
  accessCode: any;
}
const props = withDefaults(defineProps<OrgDefault>(), {
  defaultChecked: () => [],
  slotName: "",
  showCheckbox: true,
  type: "",
  accessCode: null,
  treeTitle: "上级组织123"
});
const DialogProps = { title: props.treeTitle, footer: true };
let defaultCheckeds = ref([]);
watch(
  () => props.defaultChecked,
  newValue => {
    defaultCheckeds.value = newValue;
  }
);

const openDialog = () => {
  Dialog.value?.openDialog();
};
const defaultProps = {
  children: "childrens",
  label: "name"
};
const emits = defineEmits(["parentName", "organize"]);

const save = () => {
  let arr = dialogComTree.value!.getNode();
  emits("organize", arr);
  nextTick(() => {
    Dialog.value!.dialogVisible = false;
  });
};
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
:deep(.organizationDialog .el-dialog__body) {
  padding: 10px;
}

.addorganiza {
  padding: 10px;
  box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
  border-radius: 8px;
  border: 1px solid #e5e5e5;
  height: 505px;
  overflow: hidden;
  box-sizing: content-box;
  background: #fff;
}
</style>
