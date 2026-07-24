<script setup>
  import { ref, onMounted } from 'vue'
  const count = ref(0)
  async function increment(){
    const response = await fetch('http://localhost:8080/api/counter/increment', {
      method: 'POST'
    })
    const newCount = await response.json()
    count.value = newCount
  }
  async function decrement(){
    const response = await fetch('http://localhost:8080/api/counter/decrement', {
      method: 'POST'
    })
    const newCount = await response.json()
    count.value = newCount
  }
  async function fetchCount(){
    const response = await fetch('http://localhost:8080/api/counter')
    const currentCount = await response.json()
    count.value = currentCount
  }
  onMounted(() => {
    fetchCount()
  })
</script>

<template>
  <h1>Counter </h1>
  <h2>{{ count }}</h2>
  <button @click="increment">+1</button>
  <button @click="decrement">-1</button>
</template>

<style scoped></style>
