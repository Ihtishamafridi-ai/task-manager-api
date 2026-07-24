package com.afridi.taskmanager.serviceimpl;

import org.springframework.stereotype.Service;

import com.afridi.taskmanager.model.Task;
import com.afridi.taskmanager.service.TaskService;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public Task createTask(Task task) {
        task.setId(idCounter++);
        tasks.add(task);
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return tasks;
    }

    @Override
    public Task getTaskById(Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = getTaskById(id);

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());

        return existingTask;
    }

    @Override
    public void deleteTask(Long id) {

        Task task = getTaskById(id);
        tasks.remove(task);
    }
}
