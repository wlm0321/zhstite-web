<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 14:05:12
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2024-04-19 13:57:01
 * @Description: 
 * @FilePath: \ztportal-web\src\views\system\organizationFrame\components\organizationDialog.vue
 * 
-->
<template>
  <dialogCom v-bind="DialogProps" ref="Dialog" :customClass="'organizationDialog'">
    <div class="addorganiza flex-box flex-direction-c">
      <el-input :suffix-icon="Search" v-model="parentId" placeholder="请输入搜索关键词" @input="onQueryChanged" />
      <frameComponentTree
        :title="title"
        ref="dialogComTree"
        class="mt10"
        :type="props.type"
        :width="'100%'"
        :slotName="'default'"
        :defaultProps="defaultProps"
        @choose-parent-id="ChooseParentId"
        :accessCode="334898"
      >
      </frameComponentTree>
    </div>
  </dialogCom>
</template>

<script setup lang="ts" name="organizationDialog">
import { Search } from "@element-plus/icons-vue";
import frameComponentTree from "@/components/AllTree/index.vue";
// import { defineComponent ,reactive,ref} from "vue";
import dialogCom from "@/components/dialog/index.vue";
let props = withDefaults(defineProps<{ type: number | string }>(), {
  type: 101
});
const dialogComTree = ref();
const Dialog = ref<InstanceType<typeof dialogCom> | null>(null);
const DialogProps = { title: "上级组织", footer: false };
const title = ref("");
const parentId = ref();
const openDialog = () => {
  Dialog.value?.openDialog();
};
const defaultProps = {
  children: "childrens",
  label: "shortName"
};
const emits = defineEmits(["parentName"]);
const ChooseParentId = (id: number, shortName: string) => {
  console.log(id, shortName);
  emits("parentName", { id, shortName });
  Dialog.value!.dialogVisible = false;
};
const onQueryChanged = (query: string) => {
  dialogComTree.value!.onChangeQueryChanged(query);
};
// const filterMethod = (query: string, node: TreeNode) => {
//   return node.label!.includes(query)
// }
defineExpose({ openDialog });
</script>

<style scoped lang="scss">
.addorganiza {
  padding: 10px;
  // box-shadow: 0px 0px 14px 0px rgba(0, 0, 0, 0.05);
  border-radius: 8px;
  // border: 1px solid #e5e5e5;
  height: 505px;
  overflow: hidden;
  box-sizing: content-box;
  background: #fff;
}
</style>
