<script setup lang="ts">
    import { reactive } from 'vue'
    import type { Priority, TaskItem } from './types'
    import PrioritySelect from './PriorMenu.vue'

    const emit = defineEmits<{
        (e: 'add-task', task: TaskItem): void
    }>()

    const form = reactive({
        name: '',
        deadline: '',
        priority: 'medium' as Priority,
        description: ''
    })

    function formatDeadlineInput(event: Event) {
        const target = event.target as HTMLInputElement

        let value = target.value.replace(/\D/g, '').slice(0, 8)

        if (value.length > 4 && value.length <= 6) {
            value = `${value.slice(0, 4)}-${value.slice(4)}`
        } else if (value.length > 6) {
            value = `${value.slice(0, 4)}-${value.slice(4, 6)}-${value.slice(6, 8)}`
        }

        form.deadline = value
    }

    function addTask() {
        if (!form.name.trim()) return
        if (form.deadline.length !== 10) return

        const newTask: TaskItem = {
            id: Date.now(),
            name: form.name.trim(),
            deadline: form.deadline,
            priority: form.priority,
            complete: false,
            description: form.description.trim()
        }

        emit('add-task', newTask)

        form.name = ''
        form.deadline = ''
        form.priority = 'medium'
        form.description = ''
    }
</script>

<template>
    <section class="add-task">
        <header class="panel-header">
            <h2>Add Task</h2>
        </header>

        <form class="task-form" @submit.prevent="addTask">
            <div class="form-item">
                <label for="task-name">Task Name</label>
                <input
                    id="task-name"
                    v-model="form.name"
                    type="text"
                    placeholder="Enter task name"
                />
            </div>

            <div class="form-row">
                <div class="form-item">
                    <label for="task-deadline">Deadline</label>
                    <input
                        id="task-deadline"
                        :value="form.deadline"
                        type="text"
                        inputmode="numeric"
                        maxlength="10"
                        placeholder="YYYY-MM-DD"
                        @input="formatDeadlineInput"
                    />
                </div>

                <div class="form-item">
                    <label>Priority</label>
                    <PrioritySelect v-model="form.priority" />
                </div>
            </div>

            <div class="form-item">
                <label for="task-description">Description</label>
                <textarea
                    id="task-description"
                    v-model="form.description"
                    rows="4"
                    placeholder="Enter task description"
                />
            </div>

            <div class="form-actions">
                <button type="submit" class="submit-btn">Add Task</button>
            </div>
        </form>
    </section>
</template>

<style scoped>
    .add-task {
        font-family: "Inter", "Segoe UI", "PingFang SC", "Microsoft YaHei", sans-serif;
        background: #0f0f0f;
        border: 1px solid #2a2a2a;
        border-radius: 24px;
        padding: 24px;
        box-shadow: none;
    }

    .panel-header {
        margin-bottom: 20px;
    }

    .panel-header h2 {
        margin: 0 0 6px;
        font-size: 22px;
        font-weight: 700;
        color: #d9ff57;
        letter-spacing: 0.3px;
    }

    .panel-header p {
        margin: 0;
        font-size: 14px;
        color: #b8b8b8;
        line-height: 1.6;
    }

    .task-form {
        display: flex;
        flex-direction: column;
        gap: 18px;
    }

    .form-row {
        display: flex;
        gap: 16px;
    }

    .form-row .form-item {
        flex: 1;
    }

    .form-item {
        display: flex;
        flex-direction: column;
        gap: 8px;
    }

    .form-item label {
        font-size: 14px;
        font-weight: 600;
        color: #eaeaea;
        letter-spacing: 0.2px;
    }

    .form-item input,
    .form-item textarea {
        width: 100%;
        padding: 13px 15px;
        font-size: 14px;
        font-family: inherit;
        color: #f5f5f5;
        background: #171717;
        border: 1px solid #2e2e2e;
        border-radius: 16px;
        outline: none;
        box-sizing: border-box;
    }

    .form-item input::placeholder,
    .form-item textarea::placeholder {
        color: #7a7a7a;
    }

    .form-item input:focus,
    .form-item textarea:focus {
        background: #1b1b1b;
        border-color: #b7f533;
        box-shadow: none;
    }

    .form-item textarea {
        resize: vertical;
        min-height: 110px;
    }

    .form-actions {
        display: flex;
        justify-content: flex-end;
        margin-top: 6px;
    }

    .submit-btn {
        border: none;
        padding: 12px 20px;
        border-radius: 999px;
        background: linear-gradient(135deg, #d9ff57, #a7db1f);
        color: #101010;
        font-size: 14px;
        font-weight: 700;
        font-family: inherit;
        letter-spacing: 0.2px;
        cursor: pointer;
        transition: none;
    }

    .submit-btn:hover {
        transform: none;
        box-shadow: none;
    }

    .submit-btn:active {
        transform: none;
    }

    @media (max-width: 640px) {
        .form-row {
            flex-direction: column;
        }

        .add-task {
            padding: 18px;
            border-radius: 20px;
        }
    }
</style>