<template>
  <div class="compontent" v-bind="$attrs">
    <template v-for="(item, name) in slots" :key="name">
      <slot :name="name" class="div" />
    </template>
  </div>
</template>

<script setup lang="ts">
import { useSlots } from "vue";
const slots = useSlots();
</script>

<style scoped lang="scss">
.compontent {
  width: 100%;
}
</style>
