<script setup>
import {ref, computed}from 'vue'
import { isInDestructureAssignment } from 'vue/compiler-sfc'

const board = ref(null)

function gridPosition(index){
  if (index === 6) return {gridColumn: 8, gridRow:'1 / 3' }
  if (index === 13) return { gridColumn: 1, gridRow: '1 / 3' }
  if (index < 6) return { gridColumn: index + 2, gridRow: 2 }
  return { gridColumn: 14 - index, gridRow: 1 } 
}

const currentPlayerName = computed(() => {
  if (!board.value) return ''
  return board.value.player1Turn ? board.value.player1 : board.value.player2
})

const isGameOver = computed(() => {
  if (!board.value) return false
  return board.value.winner !== 'no-one'
})

async function startNewGame() {
  const response = await fetch('http://localhost:8080/api/games', {
    method: 'POST'
  })
  const data = await response.json()
  board.value = data  
}


async function playMove(pitIndex) {
  if (pitIndex === 6 || pitIndex === 13) return
  const response = await fetch(`http://localhost:8080/api/games/${board.value.id}/moves/${pitIndex}`, {
    method: 'POST'
  })
  const data = await response.json()
  board.value = data
}
</script>

<template>
  <div>
    <h1>Mancala</h1>
    <div class="start">
      <button @click="startNewGame">Nieuw Spel</button>
    </div>

    <div v-if="board">
      <h2 v-if="!isGameOver">Huidige speler: {{ currentPlayerName }}</h2>
      <h2 v-else>Spel is afgelopen! Winnaar: {{ board.winner }}</h2>
      <div class="board">
        <button 
        v-for="(pit, index) in board.board"
        :key="index"
        @click="playMove(index)"
        :disabled = "index === 6 || index === 13"
        :class = "{kalaha: index === 6 || index === 13,
          player1: index < 6, 
          player2: index > 6 && index < 13}"
        :style="gridPosition(index)"
        >
        {{ pit }}
        </button>
      </div>
    </div>

  </div>
</template>

<style scoped>
h1 {
  text-decoration: underline;
}

.start button{
  background-color:rgb(158, 103, 82);
  color: white ;
}

h2 {
  font-size: 1em;
}

button:disabled {
  cursor: not-allowed;
}

.board{
  display: grid;
  grid-template-columns: 70px repeat(6, 60px) 70px;
  grid-template-rows: repeat(2, 60px);
  gap: 12px;
  padding: 24px;
  background-color: bisque;
  border: 2px solid #000;
  border-radius: 60px;
  width: fit-content;
}

.board button {
  box-sizing: border-box;
  padding: 0;
  margin: 0;
  border: 1px solid #000;
  background: none;
  border-radius: 50%;
  font-size: 1.1rem;
}

.board button:not(.kalaha) {
  aspect-ratio: 1;
}

.board button.kalaha {
  height: 100%;
  width: 100%;
  border-radius: 40px;
  background-color: darkgoldenrod;
}

.board button.player1 {
  background-color:lightyellow;
}

.board button.player2 {
  background-color:rgb(228, 149, 31);
}

</style>
