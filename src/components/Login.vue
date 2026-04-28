<script setup lang="ts">
    import { ref } from 'vue'
    import type { UserInfo, TaskItem } from './types';
    import { number2priority } from './types';
    import axios from 'axios';

    const emit = defineEmits<{
        loginSuccess: [ user: UserInfo ]
    }>()

    const user: UserInfo = {
        name: '',
        password: ''
    }

    const username = ref('')
    const password = ref('')
    const error = ref('')

    function json2TaskItem(data: any): TaskItem {
        return {
            id: data.id,
            name: data.name,
            deadline: data.deadline,
            priority: number2priority(data.priority),
            complete: data.complete,
            description: data.description
        }
    }

    async function handleLogin() {
        error.value = ''

        if (!username.value.trim() || !password.value.trim()) {
            error.value = 'Please enter username and password.'
            return
        }

        try {
            const res = await axios.get(`http://localhost:8080/api/users/username/${username.value}/tasks`)

            const res_data = res.data

            if (!res_data) {
                throw Error()
            }

            user.id = res_data.ID
            user.name = res_data.name
            user.password = res_data.password
            user.tasks = res_data.tasks.map(json2TaskItem)

            console.log(user.tasks)

            if (user.password !== password.value) {
                error.value = "Password wrong!"
                return
            }

            emit("loginSuccess", user)
        } catch(e) {
            try {
                const create_res = await axios.post(
                    'http://localhost:8080/api/users',
                    {
                        name: username.value,
                        password: password.value
                    }
                )
                user.id = create_res.data.ID
                user.name = create_res.data.name
                user.password = create_res.data.password
                user.tasks = []

                emit("loginSuccess", user)
            } catch (e) {
                error.value = 'Cannot login'
            }
        }
    }
</script>

<template>
    <div class="login-overlay">
        <div class="login-card">
            <div class="login-header">
                <h1>AssignMate</h1>
                <p>Sign in to manage your tasks</p>
            </div>

            <div class="login-form">
                <input
                    v-model="username"
                    class="login-input"
                    type="text"
                    placeholder="Username"
                />

                <input
                    v-model="password"
                    class="login-input"
                    type="password"
                    placeholder="Password"
                    @keyup.enter="handleLogin"
                />

                <p v-if="error" class="error-msg">{{ error }}</p>

                <button
                    class="login-button"
                    @click="handleLogin"
                >
                    Login
                </button>
            </div>
        </div>
    </div>
</template>

<style scoped>
    .login-overlay {
        position: fixed;
        inset: 0;
        z-index: 999;
        background: rgba(11, 11, 11, 0.92);
        display: flex;
        align-items: center;
        justify-content: center;
        padding: 20px;
    }

    .login-card {
        width: 100%;
        max-width: 380px;
        padding: 28px;
        border-radius: 22px;
        border: 1px solid #2a2a2a;
        background: #0f0f0f;
        box-shadow: 0 20px 60px rgba(0, 0, 0, 0.45);
    }

    .login-header h1 {
        margin: 0;
        color: #d9ff57;
        font-size: 30px;
        font-weight: 800;
    }

    .login-header p {
        margin: 8px 0 20px;
        color: #8c8c8c;
        font-size: 14px;
    }

    .login-form {
        display: flex;
        flex-direction: column;
        gap: 14px;
    }

    .login-input {
        height: 46px;
        padding: 0 14px;
        border-radius: 14px;
        border: 1px solid #2a2a2a;
        background: #121212;
        color: #eee;
        outline: none;
    }

    .login-input:focus {
        border-color: #d9ff57;
    }

    .login-button {
        height: 46px;
        border: none;
        border-radius: 999px;
        background: #d9ff57;
        color: #111;
        font-weight: 700;
        cursor: pointer;
    }

    .error-msg {
        color: #ff6b6b;
        font-size: 13px;
        margin: 0;
    }
</style>