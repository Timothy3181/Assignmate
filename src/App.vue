<script setup lang="ts">
    import { computed, ref } from 'vue'
    import Calendar from './components/Calendar.vue'
    import AddTask from './components/AddTask.vue'
    import TaskComponent from './components/TaskComponent.vue'
    import { priority2number, json2TaskItem, type TaskItem } from './components/types'
    import Login from './components/Login.vue'
    import axios from 'axios'

    const show_task_add = ref(false)

    const login_user = ref<any>(null)

    const today = new Date()
    const selected_date = ref(
        `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, '0')}-${String(today.getDate()).padStart(2, '0')}`
    )

    const tasks = ref<TaskItem[]>([])

    const filteredTasks = computed(() => {
        return tasks.value.filter(task => task.deadline === selected_date.value)
    })

    async function refreshTasks() {
        const res = await axios.get(
            `http://localhost:8080/api/users/username/${login_user.value.name}/tasks`
        )

        tasks.value = (res.data.tasks || []).map(json2TaskItem)
    }

    async function handleAddTask(task: TaskItem) {
        if (!login_user.value || !login_user.value.id) {
            return
        }
        try {
            await axios.post(
                `http://localhost:8080/api/users/${login_user.value.id}/tasks`,
                {
                    name: task.name,
                    deadline: task.deadline,
                    priority: priority2number(task.priority),
                    description: task.description
                }
            )

            await refreshTasks()

            selected_date.value = task.deadline
            show_task_add.value = false
        } catch(e) {
            return
        } 
    }

    async function handleLoginSuccess(user: any) {
        login_user.value = user
        await refreshTasks()
    }

    function handleLogout() {
        login_user.value = null
        tasks.value = []
        show_task_add.value = false
    }

    async function toggleComplete(task_id: number) {
        const target = tasks.value.find(task => task.id === task_id)
        if (!target) {
            return
        }

        const newComplete = !target.complete
        try {
            await axios.put(
                `http://localhost:8080/api/tasks/${task_id}/complete`,
                {
                    complete: newComplete
                }
            )
            console.log(newComplete)
            target.complete = newComplete
        } catch (e) {
            return
        }
    }

    async function deleteTask(task_id: number) {
        const target = tasks.value.find(task => task.id === task_id)
        if (!target) {
            return
        }
        try {
            await axios.delete(`http://localhost:8080/api/tasks/${task_id}`)
            tasks.value = tasks.value.filter(task => task.id !== task_id)
        } catch(e) {
            return
        }
    }

    function handleSelectDate(date: string) {
        selected_date.value = date
    }
</script>

<template>
    <Login
        v-if="!login_user"
        @login-success="handleLoginSuccess"
    />

    <div v-else class="app">
        <section class="left-panel">
            <div class="user-card">
                <div>
                    <p class="user-card-label">Logged in as</p>
                    <h3 class="user-card-name">
                        {{ login_user.name }}
                    </h3>
                </div>

                <button class="logout-button" @click="handleLogout">
                    Logout
                </button>
            </div>

            <Calendar
                :tasks="tasks"
                :selected-date="selected_date"
                @select-date="handleSelectDate"
            />
        </section>

        <section class="right-panel">
            <template v-if="!show_task_add">
                <div class="panel-header">
                    <div class="panel-title-group">
                        <h2 class="panel-title">Task List</h2>
                        <p class="panel-date">{{ selected_date }}</p>
                    </div>

                    <button class="add-bottom" @click="show_task_add = true">+</button>
                </div>

                <div class="task-list-wrapper">
                    <div v-if="filteredTasks.length" class="task-list-scroll">
                        <TaskComponent
                            v-for="task in filteredTasks"
                            :key="task.id"
                            :task="task"
                            @toggle-complete="toggleComplete"
                            @delete-task="deleteTask"
                        />
                    </div>

                    <div v-else class="empty-state">
                        No tasks for this date.
                    </div>
                </div>
            </template>

            <template v-else>
                <div class="panel-header">
                    <div class="panel-title-group">
                        <h2 class="panel-title">Add Task</h2>
                        <p class="panel-date">Selected date: {{ selected_date }}</p>
                    </div>

                    <button class="close-bottom" @click="show_task_add = false">×</button>
                </div>

                <div class="task-list-wrapper">
                    <AddTask @add-task="handleAddTask" />
                </div>
            </template>
        </section>
    </div>
</template>

<style scoped>
    .app {
        width: 100%;
        height: 100%;
        padding: 16px;
        background: #0b0b0b;
        display: grid;
        grid-template-columns: 1.35fr 1fr;
        gap: 16px;
        overflow: hidden;
    }

    .left-panel {
        display: flex;
        flex-direction: column;
        gap: 16px;
        min-width: 0;
        min-height: 0;
    }

    .right-panel {
        display: flex;
        flex-direction: column;
        min-height: 0;
        padding: 20px;
        border-radius: 20px;
        border: 1px solid #2a2a2a;
        background: #0f0f0f;
    }

    .user-card {
        padding: 16px;
        border-radius: 20px;
        border: 1px solid #2a2a2a;
        background: #0f0f0f;
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 12px;
    }

    .user-card-label {
        margin: 0;
        font-size: 12px;
        color: #8c8c8c;
    }

    .user-card-name {
        margin: 6px 0 0;
        color: #d9ff57;
        font-size: 20px;
        font-weight: 700;
    }

    .logout-button {
        height: 36px;
        padding: 0 16px;
        border: none;
        border-radius: 999px;
        background: #d9ff57;
        color: #111;
        font-weight: 700;
        cursor: pointer;
        flex-shrink: 0;
    }

    .panel-header {
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 12px;
        margin-bottom: 16px;
    }

    .panel-title-group {
        min-width: 0;
    }

    .panel-title {
        margin: 0;
        font-size: 22px;
        font-weight: 700;
        color: #d9ff57;
    }

    .panel-date {
        margin: 6px 0 0;
        font-size: 13px;
        color: #8c8c8c;
    }

    .add-bottom {
        width: 40px;
        height: 40px;
        border: none;
        border-radius: 999px;
        background: #d9ff57;
        color: #111;
        font-size: 26px;
        cursor: pointer;
        flex-shrink: 0;
    }

    .close-bottom {
        width: 40px;
        height: 40px;
        border: none;
        border-radius: 999px;
        background: #d9ff57;
        color: #111;
        font-size: 26px;
        cursor: pointer;
        flex-shrink: 0;
    }

    .task-list-wrapper {
        flex: 1;
        min-height: 0;
        padding: 12px;
        border-radius: 16px;
        background: #121212;
        border: 1px solid #222;
        overflow: hidden;
    }

    .task-list-scroll {
        height: 100%;
        overflow-y: auto;
        padding-right: 6px;
    }

    .empty-state {
        height: 100%;
        display: flex;
        align-items: center;
        justify-content: center;
        color: #777;
    }

    @media (max-width: 900px) {
        .app {
            grid-template-columns: 1fr;
        }
    }
</style>