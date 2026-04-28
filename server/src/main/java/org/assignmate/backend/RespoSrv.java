package org.assignmate.backend;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class RespoSrv {
    private final JdbcTemplate jdbc_template;

    public RespoSrv(JdbcTemplate jdbc_template) {
        this.jdbc_template = jdbc_template;
    }

    public User addUser(String name, String password) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc_template.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setString(2, password);
            return ps;
        }, keyHolder);

        User user = new User();
        user.setID(keyHolder.getKey().longValue());
        user.setName(name);
        user.setPassword(password);
        return user;
    }

    public void addTask2User(int user_id, String name, String deadline, int priority, String description) {
        String sql = "INSERT INTO tasks (user_id, name, deadline, priority, complete, description) VALUES (?, ?, ?, ?, false, ?)";
        jdbc_template.update(sql, user_id, name, deadline, priority, description);
    }

    public void deleteTask(int task_id) {
        String sql = "DELETE FROM tasks WHERE id = ?";
        jdbc_template.update(sql, task_id);
    }

    public void setTaskComplete(int task_id, Boolean complete) {
        String sql = "UPDATE tasks SET complete = ? WHERE id = ?";
        System.out.println("task_id = " + task_id);
        System.out.println("complete = " + complete);
        jdbc_template.update(sql, complete, task_id);
    }

    public List<Task> getTasksWithUserID(Long user_id) {
        String sql = "SELECT * FROM tasks WHERE user_id = ?";

        return jdbc_template.query(sql, (rs, rowNum) -> new Task(
            rs.getInt("id"),
            rs.getInt("user_id"),
            rs.getString("name"),
            rs.getString("deadline"),
            rs.getInt("priority"),
            rs.getBoolean("complete"),
            rs.getString("description")
        ), user_id);
    }

    public User getUserWithID(Long user_id) {
        String sql = "SELECT * FROM users WHERE id = ? LIMIT 1";

        List<User> users = jdbc_template.query(sql, (rs, rowNum) -> {
            User user = new User();
            user.setID(rs.getLong("id"));
            user.setName(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            return user;
        }, user_id);

        if (users.isEmpty()) {
            return null;
        }
        return users.get(0);
    }

    public User getUserWithUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ? LIMIT 1";

        List<User> users = jdbc_template.query(sql, (rs, rowNum) -> {
            User user = new User();
            user.setID(rs.getLong("id"));
            user.setName(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            return user;
        }, username);

        if (users.isEmpty()) {
            return null;
        }

        return users.get(0);
    }

    public List<User> getAllUsersWithTasks() {
        String sql = "SELECT * FROM users";

        List<User> users = jdbc_template.query(sql, (rs, rowNum) -> {
            User user = new User();
            user.setID(rs.getLong("id"));
            user.setName(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            return user;
        });

        for (User user : users) {
            user.setTasks(getTasksWithUserID(user.getID()));
        }

        return users;
    }

    public User getUserWithTasks(Long user_id) {
        User user = getUserWithID(user_id);
        if (user == null) {
            return null;
        }
        List<Task> tasks = getTasksWithUserID(user.getID());
        user.setTasks(tasks);
        return user;
    }

    public User getUserWithTasks(String username) {
        User user = getUserWithUsername(username);
        if (user == null) {
            return null;
        }
        List<Task> tasks = getTasksWithUserID(user.getID());
        user.setTasks(tasks);
        return user;
    }
}