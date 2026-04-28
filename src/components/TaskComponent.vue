<script setup lang="ts">
    import { type TaskItem } from './types'

    const priority2str: Record<TaskItem['priority'], string> = {
        low: 'Low',
        medium: 'Medium',
        high: 'High',
    }

    defineProps<{
        task: TaskItem
    }>()

    defineEmits<{
        (e: 'toggle-complete', taskId: number): void
        (e: 'delete-task', taskId: number): void
    }>()
</script>

<template>
    <section class="task-main" :class="task.priority">
        <label class="check-box">
            <input
                type="checkbox"
                :checked="task.complete"
                @change="$emit('toggle-complete', task.id)"
            />

            <div class="task-text">
                <span class="task-name" :class="{ done: task.complete }">
                    {{ task.name }}
                </span>

                <span
                    v-if="task.description"
                    class="task-description"
                    :class="{ done: task.complete }"
                >
                    - {{ task.description }}
                </span>
            </div>
        </label>

        <div class="task-actions">
            <span class="priority-tag" :class="task.priority">
                {{ priority2str[task.priority] }}
            </span>

            <button
                type="button"
                class="delete-btn"
                aria-label="Delete task"
                title="Delete task"
                @click="$emit('delete-task', task.id)"
            >
                ×
            </button>
        </div>
    </section>
</template>

<style scoped>
    .task-main {
        position: relative;
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 12px;

        padding: 16px 18px 16px 20px;
        margin-bottom: 12px;

        background: #111111;
        border: 1px solid #262626;
        border-radius: 18px;
        box-shadow: 0 6px 16px rgba(0, 0, 0, 0.22);
        overflow: hidden;

        font-family: "Microsoft YaHei", sans-serif;
    }

    .task-main::before {
        content: '';
        position: absolute;
        left: 0;
        top: 0;
        width: 6px;
        height: 100%;
        background: #3a3a3a;
    }

    .task-main.low::before {
        background: #10b981;
    }

    .task-main.medium::before {
        background: #f59e0b;
    }

    .task-main.high::before {
        background: #ef4444;
    }

    .check-box {
        display: flex;
        align-items: center;
        gap: 10px;
        flex: 1;
        cursor: pointer;
        min-width: 0;
    }

    .check-box input[type="checkbox"] {
        width: 18px;
        height: 18px;
        cursor: pointer;
        accent-color: #b7f533;
        flex-shrink: 0;
    }

    .task-text {
        display: flex;
        align-items: center;
        gap: 4px;
        min-width: 0;
        flex: 1;
        overflow: hidden;
    }

    .task-name {
        font-size: 15px;
        color: #f3f4f6;
        white-space: nowrap;
        flex-shrink: 0;
    }

    .task-description {
        font-size: 13px;
        color: #8f8f8f;
        white-space: nowrap;
        overflow: hidden;
        text-overflow: ellipsis;
        min-width: 0;
    }

    .task-name.done,
    .task-description.done {
        color: #7a7a7a;
        text-decoration: line-through;
    }

    .task-actions {
        display: flex;
        align-items: center;
        gap: 10px;
        flex-shrink: 0;
    }

    .priority-tag {
        flex-shrink: 0;
        padding: 4px 10px;
        border-radius: 999px;
        font-size: 12px;
        font-weight: 600;
        line-height: 1.5;
    }

    .priority-tag.low {
        background: #1b1b1b;
        color: #059669;
    }

    .priority-tag.medium {
        background: #1b1b1b;
        color: #d97706;
    }

    .priority-tag.high {
        background: #1b1b1b;
        color: #dc2626;
    }

    .delete-btn {
        width: 32px;
        height: 32px;
        border: 1px solid #2e2e2e;
        border-radius: 999px;
        background: #181818;
        color: #b8b8b8;
        font-size: 20px;
        line-height: 1;
        cursor: pointer;
        flex-shrink: 0;
    }

    .delete-btn:hover {
        border-color: #ef4444;
        color: #ef4444;
    }
</style>