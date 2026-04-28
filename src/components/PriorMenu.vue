<script setup lang="ts">
    import { computed, onBeforeUnmount, onMounted, ref } from 'vue'
    import type { Priority } from './types'

    const props = defineProps<{
        modelValue: Priority
    }>()

    const emit = defineEmits<{
        (e: 'update:modelValue', value: Priority): void
    }>()

    const show_menu = ref(false)
    const select_ref = ref<HTMLElement | null>(null)

    const priorityTextMap: Record<Priority, string> = {
        low: 'Low',
        medium: 'Medium',
        high: 'High'
    }

    const currentText = computed(() => {
        return priorityTextMap[props.modelValue]
    })

    function toggleMenu() {
        show_menu.value = !show_menu.value
    }

    function selectPriority(priority: Priority) {
        emit('update:modelValue', priority)
        show_menu.value = false
    }

    function missClicked(event: MouseEvent) {
        const target = event.target as Node
        if (select_ref.value && !select_ref.value.contains(target)) {
            show_menu.value = false
        }
    }

    onMounted(() => {
        document.addEventListener('click', missClicked)
    })

    onBeforeUnmount(() => {
        document.removeEventListener('click', missClicked)
    })
</script>

<template>
    <div ref="select_ref" class="priority-select">
        <button
            type="button"
            class="priority-trigger"
            :class="{ open: show_menu }"
            @click="toggleMenu"
        >
            <span>{{ currentText }}</span>
        </button>

        <div v-if="show_menu" class="priority-menu">
            <button
                type="button"
                class="priority-option low"
                @click="selectPriority('low')"
            >
                <span class="dot"></span>
                <span>Low</span>
            </button>

            <button
                type="button"
                class="priority-option medium"
                @click="selectPriority('medium')"
            >
                <span class="dot"></span>
                <span>Medium</span>
            </button>

            <button
                type="button"
                class="priority-option high"
                @click="selectPriority('high')"
            >
                <span class="dot"></span>
                <span>High</span>
            </button>
        </div>
    </div>
</template>

<style scoped>
    .priority-select {
        position: relative;
        width: 100%;
        font-family: "Microsoft YaHei", sans-serif;
    }

    .priority-trigger {
        width: 100%;
        min-height: 48px;
        padding: 0 16px;
        border: 1px solid transparent;
        border-radius: 999px;
        background: #171717;
        color: #f5f5f5;
        font-size: 14px;
        font-family: inherit;
        display: flex;
        align-items: center;
        justify-content: flex-start;
        cursor: pointer;
        box-sizing: border-box;
    }

    .priority-trigger:focus {
        outline: none;
        border-color: #b7f533;
        box-shadow: none;
    }

    .priority-trigger.open {
        border-color: #b7f533;
    }

    .priority-menu {
        position: absolute;
        top: calc(100% + 10px);
        left: 0;
        width: 100%;
        padding: 8px;
        background: #111111;
        border: 1px solid #2e3a18;
        border-radius: 20px;
        box-shadow: 0 14px 30px rgba(0, 0, 0, 0.35);
        z-index: 20;
        box-sizing: border-box;
    }

    .priority-option {
        width: 100%;
        border: none;
        background: transparent;
        color: #ededed;
        padding: 12px 14px;
        border-radius: 14px;
        display: flex;
        align-items: center;
        gap: 10px;
        font-size: 14px;
        font-family: inherit;
        cursor: pointer;
        transition: none;
    }

    .priority-option:hover {
        background: #1e2a0f;
        color: #d9ff57;
    }

    .priority-option .dot {
        width: 10px;
        height: 10px;
        border-radius: 50%;
        flex-shrink: 0;
    }

    .priority-option.low .dot {
        background: #059669;
    }

    .priority-option.medium .dot {
        background: #d97706;
    }

    .priority-option.high .dot {
        background: #dc2626;
    }
</style>