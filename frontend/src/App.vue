<script setup>
import Counter from './components/counter.vue'
</script>

<template>
  <main>
    <h1>Welkom bij Mancala</h1>
    
    <!-- Nu draait de counter geïsoleerd in z'n eigen component -->
    <Counter />

    <!-- Hier komt straks <MancalaBoard /> -->
  </main>
</template>

<style>
/* Globale styles voor de hele app (zoals marges of lettertype) */
main {
  max-width: 800px;
  margin: 0 auto;
  padding: 2rem;
  font-family: sans-serif;
}
</style>

<style scoped></style>
