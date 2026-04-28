export function bool2number(b: boolean): number {
    if (b === true) return 1
    else return 0
}

export type Priority = 'low' | 'medium' | 'high';

export function number2priority(p: number): Priority {
    if (p === 0) return 'low'
    if (p === 1) return 'medium'
    return 'high'
}

export function priority2number(p: Priority): number {
    if (p === 'low') return 0
    if (p === 'medium') return 1
    return 2
}

export interface TaskItem {
    id: number
    name: string
    deadline: string
    priority: Priority
    complete: boolean
    description: string
}

export function json2TaskItem(json: any): TaskItem {
    return {
        id: json.id,
        name: json.name,
        deadline: json.deadline,
        priority: number2priority(json.priority),
        complete: json.complete,
        description: json.description
    }
}

export interface UserInfo {
    id?: number
    name?: string
    password?: string
    tasks?: TaskItem[]
}