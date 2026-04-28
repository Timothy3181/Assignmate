<script setup lang="ts">
    import { ref } from 'vue'
    import AddTask from './AddTask.vue'
    import TaskComponent from './TaskComponent.vue'
    import type { TaskItem } from './types'

    const show_add_task = ref(false)

    const tasks = ref<TaskItem[]>([])

    function openAddTask() {
        show_add_task.value = true
    }

    function closeAddTask() {
        show_add_task.value = false
    }

    function handleAddTask(task: TaskItem) {
        tasks.value.unshift(task)
        show_add_task.value = false
    }

    function toggleComplete(taskID: number) {
        const target = tasks.value.find(task => task.id === taskID)
        if (!target) return
        target.complete = !target.complete
    }

    function deleteTask(taskID: number) {
        tasks.value = tasks.value.filter(task => task.id !== taskID)
    }
</script>

<template>
    <section class="task-list-panel">
        <template v-if="!show_add_task">
            <header class="panel-header">
                <div>
                    <h2 class="panel-title">Task List</h2>
                </div>

                <button class="add-btn" type="button" @click="openAddTask">+</button>
            </header>

            <div class="task-list-wrapper">
                <div v-if="tasks.length" class="task-list-scroll">
                    <TaskComponent
                        v-for="task in tasks"
                        :key="task.id"
                        :task="task"
                        @toggle-complete="toggleComplete"
                        @delete-task="deleteTask"
                    />
                </div>

                <div v-else class="empty-state">
                    <p>No tasks yet. Click the + button to add one.</p>
                </div>
            </div>
        </template>

        <template v-else>
            <div class="add-task-wrapper">
                <div class="add-task-header">
                    <h2 class="panel-title">Add Task</h2>
                    <button class="close-btn" type="button" @click="closeAddTask">×</button>
                </div>

                <AddTask @add-task="handleAddTask" />
            </div>
        </template>
    </section>
</template>

<style scoped>
    .task-list-panel {
        display: flex;
        flex-direction: column;
        gap: 18px;
        height: 100%;
        min-height: 560px;
        padding: 24px;
        border-radius: 24px;
        border: 1px solid #2a2a2a;
        background: #0f0f0f;
        font-family: "Microsoft YaHei", sans-serif;
        box-sizing: border-box;
    }

    .panel-header {
        display: flex;
        align-items: flex-start;
        justify-content: space-between;
        gap: 16px;
    }

    .panel-title {
        margin: 0 0 6px;
        font-size: 24px;
        font-weight: 700;
        color: #d9ff57;
        letter-spacing: 0.3px;
    }

    .panel-subtitle {
        margin: 0;
        font-size: 14px;
        color: #a3a3a3;
        line-height: 1.6;
    }

    .add-btn,
    .close-btn {
        width: 44px;
        height: 44px;
        border: none;
        border-radius: 999px;
        background: linear-gradient(135deg, #d9ff57, #a7db1f);
        color: #111111;
        font-size: 28px;
        line-height: 1;
        font-weight: 500;
        cursor: pointer;
        flex-shrink: 0;
    }

    .task-list-wrapper {
        flex: 1;
        min-height: 0;
        border-radius: 20px;
        background: #121212;
        border: 1px solid #222222;
        padding: 14px;
        box-sizing: border-box;
        overflow: hidden;
    }

    .task-list-scroll {
        height: 100%;
        overflow-y: auto;
        padding-right: 6px;
        box-sizing: border-box;
    }

    .task-list-scroll::-webkit-scrollbar {
        width: 8px;
    }

    .task-list-scroll::-webkit-scrollbar-track {
        background: transparent;
    }

    .task-list-scroll::-webkit-scrollbar-thumb {
        background: #2f2f2f;
        border-radius: 999px;
    }

    .empty-state {
        height: 100%;
        display: flex;
        align-items: center;
        justify-content: center;
        color: #808080;
        font-size: 14px;
        text-align: center;
    }

    .add-task-wrapper {
        display: flex;
        flex-direction: column;
        gap: 18px;
        height: 100%;
    }

    .add-task-header {
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 16px;
    }
</style>