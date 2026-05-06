<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-27 09:38:21
 * @LastEditors: wangliming 962157073@qq.com
 * @LastEditTime: 2023-11-05 16:20:34
 * @Description: 
 * @FilePath: \ztportal-web\src\components\selectTree\index.vue
 * 
-->
<template>
  <div class="selectTree">
    <el-tree-select
      v-model="treeId"
      :data="selectTreeData"
      check-strictly
      :render-after-expand="false"
      :current-node-key="currentNodeKey"
      :filterable="props.filterable"
      :check-on-click-node="true"
      :props="{ ...props.defaultProps, class: customNodeClass }"
      @node-click="handleNodeClick"
    >
      <template #default="{ data: { name, type } }">
        <div class="selectData flex-box flex-between">
          <div>{{ name }}</div>
          <div class="type" v-if="type === props.type">选择</div>
        </div>
      </template>
    </el-tree-select>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { SelectTree } from "./type";
import { organizeTree } from "@/api/index";
import { useUserStore } from "@/store/modules/user";
const userStore = useUserStore();
const { userInfo } = storeToRefs(userStore);
const props = withDefaults(defineProps<Partial<SelectTree.selectTree>>(), {
  filterable: true,
  type: 101, //可用值:101:单位,102:部门
  defaultProps: () => ({
    children: "childrens",
    label: "shortName",
    value: "id"
  })
});
const customNodeClass = (data: SelectTree.selectTree) => {
  if (data.type === 101) {
    return "selectTreeUnit";
  }
  return null;
};
//默认 当前选中的节点
const currentNodeKey = ref();
const selectTreeData = ref<SelectTree.TreeData[]>([]);
const treeId = ref();
const handleNodeClick = (data: any) => {
  console.log(data.type);
  if (data.type !== props.type) {
  }
};
const getMyScopeTree = async () => {
  // let accessCodes = userInfo.value.accessCodes; //用户权限code
  // let postData = {
  //   accessCode: accessCodes
  // };
  let res = await organizeTree();
  if (res.code === 20000) {
    console.log([res.data], "res");
    selectTreeData.value = [res.data];
    currentNodeKey.value = res.data.id;
  }
  console.log(userInfo.value, "userInfo");
};
onMounted(() => {
  getMyScopeTree();
});
</script>

<style lang="scss">
.selectTreeUnit {
  width: 100%;
  .el-select-dropdown__item {
    width: 100%;
  }
  .selectData {
    width: 100%;
  }
  .type {
    margin-left: 15px;
    color: var(--el-color-primary);
  }
}
</style>
