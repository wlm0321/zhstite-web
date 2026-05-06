<template>
  <dialogCom v-bind="DialogProps" ref="personelDialogRef" :customClass="'personelDialog'" @submit="submit">
    <div class="personelDialog">
      <el-form-item label="是否门户">
        <el-radio-group v-model="portal" class="ml-4">
          <el-radio :value="1" size="large">是</el-radio>
          <el-radio :value="0" size="large">否</el-radio>
        </el-radio-group>
      </el-form-item>
    </div>
  </dialogCom>
</template>

<script setup lang="ts">
import { ref } from "vue";
import dialogCom from "@/components/dialog/index.vue";

const props = withDefaults(defineProps<{ portal: null | number }>(), {
  portal: null
});
const DialogProps = ref<{
  title: string;
  footer: boolean;
  width: string;
  top: string;
  footerBtnText?: string;
  appendToBody?: boolean;
}>({
  title: "自定义配置",
  footer: true,
  width: "400px",
  top: "15%",
  footerBtnText: "保存",
  appendToBody: true
});
watch(
  () => props.portal,
  (newVal: any) => {
    console.log(newVal, "newVal");
    portal.value = newVal;
  }
);
const portal: any = ref(props.portal);
const personelDialogRef = ref();
const emits = defineEmits(["changePortal"]);
const submit = async () => {
  console.log(portal);
  emits("changePortal", portal.value);
};
const openDialog = async () => {
  personelDialogRef.value?.openDialog();
};
const closeDialog = async () => {
  personelDialogRef.value?.cancel();
};
onMounted(() => {});
defineExpose({ openDialog, closeDialog });
</script>

<style scoped lang="scss">
.personelDialog {
  background: #fff;
  margin: auto;
  padding: 20px;
  border-radius: 6px;
  .el-form-item {
    display: flex;
    align-items: center;
  }
}
</style>
