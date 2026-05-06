<!--
 * @Author: wangliming 962157073@qq.com
 * @Date: 2023-09-06 15:35:49
 * @LastEditors: zhangdi mkdeeee@gmail.com
 * @LastEditTime: 2024-03-20 14:38:24
 * @Description: 
 * @FilePath: /ztportal-web/src/components/radioButton/index.vue
 * 
-->
<template>
  <div class="radioButton">
    <el-radio-group :model-value="btnDefault" @change="changeBtnDefault">
      <el-radio-button
        :label="btnI.label"
        :value="btnI.label"
        v-for="(btnI, btnJ) in props.radioGroupList"
        :key="btnJ + 'radioGroupList'"
      />
    </el-radio-group>
  </div>
</template>

<script setup lang="ts">
// import { defineComponent, reactive, ref } from "vue";
import { RadioGroup } from "./type";
const props = withDefaults(defineProps<RadioGroup.groupButton>(), {
  btnDefault: "",
  radioGroupList: () => []
});

let { btnDefault } = toRefs(props);
// console.log(btnDefault.value);
const emits = defineEmits(["update:btnDefault", "changeBtn"]);
const changeBtnDefault = (newValue: any) => {
  emits("update:btnDefault", newValue);
  emits("changeBtn", newValue);
};
</script>

<style scoped lang="scss">
.radioButton {
  padding: 20px 20px 0 20px;
  :deep(.el-radio-group) {
    .el-radio-button {
      margin-right: 10px;
    }
    .el-radio-button__inner {
      cursor: pointer;
      width: 80px;
      min-width: 80px;
      border-radius: 15px !important;
      border-left: 1px solid #dcdfe6;
      &:hover {
        background-color: $primary-hover-color;
        border-color: $primary-hover-color;
        color: #fff;
      }
    }
    .el-radio-button__original-radio:checked + .el-radio-button__inner {
      background-color: var(--el-color-primary);
      border-color: var(--el-color-primary);
      color: #fff;
      box-shadow: none;
      font-weight: 700;
    }
  }
}
</style>
