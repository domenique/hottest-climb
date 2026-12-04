<script setup lang="ts">
import type { LeaderboardRow } from '../api'

defineProps<{ row: LeaderboardRow; compact?: boolean }>()

const fmt = (n: number) => n.toLocaleString('nl-BE')
// The signage player has no emoji font, so medals are drawn with CSS instead of 🥇🥈🥉.
const medalColors = ['bg-[#f5c542]', 'bg-[#c9ced6]', 'bg-[#cd7f32]']
const medal = (rank: number) => medalColors[rank - 1]
// No Array.prototype.at: the player runs Chrome 88.
const joined = (names: string[]) =>
  names.length > 1 ? `${names.slice(0, -1).join(', ')} & ${names[names.length - 1]}` : (names[0] ?? '')
</script>

<template>
  <li
    class="flex shrink-0 items-center rounded-2xl bg-night-800"
    :class="[
      compact ? 'h-[calc(5.8*var(--u))] gap-[calc(2.5*var(--u))] px-[calc(2.5*var(--u))] text-[calc(2.8*var(--u))]' : 'h-[calc(8.5*var(--u))] gap-[calc(3*var(--u))] px-[calc(3*var(--u))] text-[calc(4*var(--u))]',
      { 'ring-2 ring-accent-500 ring-inset': row.rank === 1 },
    ]"
  >
    <span class="flex shrink-0 justify-center font-black tabular-nums" :class="compact ? 'w-[calc(5*var(--u))]' : 'w-[calc(7*var(--u))]'">
      <span
        v-if="medal(row.rank)"
        class="flex items-center justify-center rounded-full text-[0.7em] text-night-900"
        :class="[medal(row.rank), compact ? 'size-[calc(3.2*var(--u))]' : 'size-[calc(4.4*var(--u))]']"
      >
        {{ row.rank }}
      </span>
      <span v-else class="text-accent-500">{{ row.rank }}</span>
    </span>
    <span class="flex-1 truncate font-bold" :title="joined(row.names)">{{ joined(row.names) }}</span>
    <span class="font-black tabular-nums">{{ fmt(row.meters) }} m</span>
  </li>
</template>
