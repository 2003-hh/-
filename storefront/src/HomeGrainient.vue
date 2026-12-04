<script setup>
import { defineAsyncComponent, onMounted, onUnmounted, ref } from 'vue'

const Grainient = defineAsyncComponent(() => import('./vendor/vue-bits/Grainient.vue'))
const Particles = defineAsyncComponent(() => import('./vendor/vue-bits/Particles.vue'))
const animate = ref(false)
const colors = ['#18251f', '#25372e', '#394a3a', '#2c3327']
const particleColors = ['#eee1bb', '#b9bd93', '#f0e9d5']
let media

function updateMotion() {
  animate.value = media.matches
}

onMounted(() => {
  media = window.matchMedia('(min-width: 881px) and (hover: hover) and (prefers-reduced-motion: no-preference)')
  updateMotion()
  media.addEventListener('change', updateMotion)
})

onUnmounted(() => media?.removeEventListener('change', updateMotion))
</script>

<template>
  <div class="home-grainient" aria-hidden="true">
    <Grainient
      v-if="animate"
      :colors="colors"
      :angle="25"
      :speed="0.22"
      :flow="0.6"
      :grain-amount="0.035"
      :dpr="0.6"
      :interactive="false"
      :click-swirl="false"
      :intro="false"
      :grain-animated="false"
    />
    <Particles
      v-if="animate"
      class="home-grainient-particles"
      :particle-colors="particleColors"
      :particle-count="64"
      :particle-base-size="75"
      :pixel-ratio="0.75"
      :speed="0.16"
      :opacity="0.59"
      :twinkle="0"
      :move-particles-on-hover="false"
      :click-burst="false"
      :intro="false"
      disable-rotation
      alpha-particles
    />
  </div>
</template>

<style scoped>
.home-grainient {
  position: absolute;
  inset: 0;
  pointer-events: none;
}

.home-grainient :deep(.grainient-canvas) { opacity: .72; }
.home-grainient > .home-grainient-particles {
  position: absolute;
  inset: 0;
  mask-image: radial-gradient(ellipse at 52% 42%, #000 12%, #000c 56%, #0003 100%);
}
</style>
