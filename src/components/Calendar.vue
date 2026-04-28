<script setup lang="ts">
    import { computed, ref } from 'vue'
    import type { TaskItem } from './types'

    const props = defineProps<{
        tasks: TaskItem[]
        selectedDate: string
    }>()

    const emit = defineEmits<{
        (e: 'select-date', date: string): void
    }>()

    const current = ref(new Date())

    const colors = [
        '#ef4444',
        '#f97316',
        '#eab308',
        '#22c55e',
        '#06b6d4',
        '#3b82f6',
        '#8b5cf6',
        '#ec4899'
    ]

    function formatDate(year: number, month: number, day: number) {
        return `${year}-${String(month).padStart(2, '0')}-${String(day).padStart(2, '0')}`
    }

    const days = computed(() => {
        const year = current.value.getFullYear()
        const month = current.value.getMonth()

        const first_day = new Date(year, month, 1).getDay()
        const month_days = new Date(year, month + 1, 0).getDate()
        const days_before_month = new Date(year, month, 0).getDate()

        const arr: {
            date: string
            day: number
            currentMonth: boolean
            tasks: TaskItem[]
        }[] = []

        for (let i = first_day - 1; i >= 0; i--) {
            const day = days_before_month - i
            const dates_before_month = new Date(year, month - 1, day)

            const date = formatDate(
                dates_before_month.getFullYear(),
                dates_before_month.getMonth() + 1,
                dates_before_month.getDate()
            )

            arr.push({
                date,
                day,
                currentMonth: false,
                tasks: props.tasks.filter(task => task.deadline === date)
            })
        }

        for (let day = 1; day <= month_days; day++) {
            const date = formatDate(year, month + 1, day)

            arr.push({
                date,
                day,
                currentMonth: true,
                tasks: props.tasks.filter(task => task.deadline === date)
            })
        }

        let day_in_next_month = 1
        while (arr.length < 42) {
            const date_in_next_month = new Date(year, month + 1, day_in_next_month)

            const date = formatDate(
                date_in_next_month.getFullYear(),
                date_in_next_month.getMonth() + 1,
                date_in_next_month.getDate()
            )

            arr.push({
                date,
                day: day_in_next_month,
                currentMonth: false,
                tasks: props.tasks.filter(task => task.deadline === date)
            })

            day_in_next_month++
        }

        return arr
    })

    const title = computed(() => {
        return `${current.value.getFullYear()}-${String(current.value.getMonth() + 1).padStart(2, '0')}`
    })

    function selectDate(date: string) {
        emit('select-date', date)
    }
</script>

<template>
    <div class="calendar">
        <div class="header">
            <button @click="current = new Date(current.getFullYear(), current.getMonth() - 1, 1)">
                ‹
            </button>
            <span>{{ title }}</span>
            <button @click="current = new Date(current.getFullYear(), current.getMonth() + 1, 1)">
                ›
            </button>
        </div>

        <div class="week">
            <span>Sun</span>
            <span>Mon</span>
            <span>Tue</span>
            <span>Wed</span>
            <span>Thu</span>
            <span>Fri</span>
            <span>Sat</span>
        </div>

        <div class="grid">
            <button
                v-for="item in days"
                :key="item.date"
                type="button"
                class="day-box"
                :class="{
                    mute: !item.currentMonth,
                    active: item.date === selectedDate
                }"
                @click="selectDate(item.date)"
            >
                <div class="day-box-top">
                    <div class="day">{{ item.day }}</div>
                </div>

                <div class="dots">
                    <span
                        v-for="(task, index) in item.tasks"
                        :key="task.id"
                        class="dot"
                        :style="{ background: colors[index % colors.length] }"
                    />
                </div>
            </button>
        </div>
    </div>
</template>

<style scoped>
    .calendar {
        width: 100%;
        height: 100%;
        padding: 20px;
        border-radius: 20px;
        background: #111;
        color: #fff;
        box-sizing: border-box;
        overflow: hidden;
    }

    .header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 16px;
    }

    .header button {
        width: 36px;
        height: 36px;
        border: none;
        border-radius: 50%;
        background: #222;
        color: #fff;
        cursor: pointer;
    }

    .week {
        display: grid;
        grid-template-columns: repeat(7, 1fr);
        margin-bottom: 10px;
        text-align: center;
        color: #999;
        font-size: 13px;
    }

    .grid {
        display: grid;
        grid-template-columns: repeat(7, 1fr);
        gap: 8px;
    }

    .day-box {
        min-height: 80px;
        padding: 10px;
        border: none;
        border-radius: 14px;
        background: #1a1a1a;
        color: inherit;
        text-align: left;
        cursor: pointer;
    }

    .day-box:hover {
        background: #222222;
    }

    .day-box.active {
        background: #263014;
        box-shadow: inset 0 0 0 1px #d9ff57;
    }

    .mute {
        opacity: 0.4;
    }

    .day-box-top {
        display: flex;
        align-items: center;
        justify-content: flex-start;
        margin-bottom: 8px;
    }

    .day {
        font-size: 14px;
    }

    .dots {
        display: flex;
        flex-wrap: wrap;
        gap: 6px;
    }

    .dot {
        width: 8px;
        height: 8px;
        border-radius: 50%;
    }
</style>