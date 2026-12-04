<script setup>
defineProps({
  parents: { type: Array, default: () => [] },
  current: { type: String, required: true },
})
</script>

<template>
  <nav class="crumb" aria-label="当前位置">
    <ol>
      <li v-for="[label, to] in parents" :key="label">
        <RouterLink :to="to">{{ label }}</RouterLink>
        <span aria-hidden="true">/</span>
      </li>
      <li aria-current="page">{{ current }}</li>
    </ol>
  </nav>
</template>
