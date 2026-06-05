package io.github.venkateshb24.assignment;

import io.github.venkateshb24.assignment.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    List<Task> tasks = new ArrayList<>();

    @GetMapping
    public List<Task> getTasks() {
        return tasks;
    }

    @PostMapping
    public String addTask(@RequestBody Task task) {
        tasks.add(task);
        return "Task Added Successfully!";
    }

    @PutMapping("/{id}")
    public String updateTask(@PathVariable int id, @RequestBody Task updatedTask) {

        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(updatedTask.getTitle());
                task.setCompleted(updatedTask.isCompleted());
                return "Task Updated Successfully!";
            }
        }

        return "Task Not Found!";
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id) {

        tasks.removeIf(task -> task.getId() == id);

        return "Task Deleted Successfully!";
    }
}