package org.assignmate.backend;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class Controller {
    private final RespoSrv respo;

    public Controller(RespoSrv respo) {
        this.respo = respo;
    }

    @GetMapping("/users/tasks")
    public List<User> getAllUsersWithTasks() {
        return respo.getAllUsersWithTasks();
    }

    @GetMapping("/users/id/{user_id}/tasks")
    public User getUserWithTasksByID(@PathVariable Long user_id) {
        return respo.getUserWithTasks(user_id);
    }

    @GetMapping("/users/username/{username}/tasks")
    public User getUserWithTasksByUN(@PathVariable String username) {
        return respo.getUserWithTasks(username);
    }

    @PostMapping("/users")
    public User addUser(@RequestBody User user) {
        return respo.addUser(user.getName(), user.getPassword());
    }

    @PostMapping("/users/{user_id}/tasks")
    public void addTask2User(@PathVariable int user_id, @RequestBody AddTaskRequest req) {
        respo.addTask2User(
            user_id,
            req.getName(),
            req.getDeadline(),
            req.getPriority(),
            req.getDescription()
        );
    }

    @DeleteMapping("/tasks/{task_id}")
    public void deleteTask(@PathVariable int task_id) {
        respo.deleteTask(task_id);
    }

    @PutMapping("/tasks/{task_id}/complete")
    public void setTaskComplete(@PathVariable int task_id, @RequestBody CompleteRequest req) {
        respo.setTaskComplete(task_id, req.getComplete());
    }

}