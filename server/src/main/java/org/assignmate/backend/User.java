package org.assignmate.backend;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private Long id;
    private String password;
    private List<Task> tasks = new ArrayList<>();

    public User() {}

    public User(String name) {
        this.username = name;
    }

    public User(Long id) {
        this.id = id;
    }

    public User(String name, Long id) {
        this.username = name;
        this.id = id;
    }

    public User(String name, Long id, List<Task> tasks) {
        this.username = name;
        this.id = id;
        this.tasks = tasks;
    }

    public String getName() {
        return username;
    }

    public Long getID() {
        return id;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.username = name;
    }

    public void setID(Long id) {
        this.id = id;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void addTask(Task task) {
        this.tasks.add(task);
    }
}