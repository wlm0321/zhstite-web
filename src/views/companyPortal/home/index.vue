<template>
  <div class="companyHome">
    <component :is="companyComponents[layout]" :layoutLlist="layoutLlist"></component>
  </div>
</template>

<script setup lang="ts">
// import { reactive, ref } from "vue";
import { myPortalInfo } from "@/api/home";
import { useUserStore } from "@/store/modules/user";
import { companyPortalConfig } from "./components/type";
const layout = ref("");
const layoutLlist = ref([]);
const companyComponents: companyPortalConfig = {
  defaultComposition: defineAsyncComponent(() => import("@/views/companyPortal/home/components/defaultComposition.vue"))
};

const store = useUserStore();
const { userInfo } = storeToRefs(store);
const getInfo = () => {
  let params = {
    portalType: 102,
    staffId: userInfo.value.staffId
  };
  myPortalInfo(params).then((res: any) => {
    if (res.code === 20000) {
      layoutLlist.value = res.data.layout.components;
      switch (res.data.layoutType) {
        case 102:
          layout.value = "defaultComposition";
          break;
        default:
          break;
      }
    }
  });
};
onMounted(() => {
  getInfo();
});
</script>

<style scoped lang="scss">
.companyHome {
  width: 100%;
}
</style>
