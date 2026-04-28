package org.assignmate.backend;

public class Task {
    public int id;
    public int user_id;
    public String name;
    public String deadline;
    public int priority;
    public boolean complete;
    public String description;

    public Task() {}
    public Task(
        int id, int user_id, String name, String deadline, int priority, boolean complete, String description
    ) {
        this.id = id;
        this.user_id = user_id;
        this.name = name;
        this.deadline = deadline;
        this.priority = priority;
        this.complete = complete;
        this.description = description;
    }
}