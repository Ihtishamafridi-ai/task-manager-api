package com.afridi.taskmanager.service;

import java.util.List;

import com.afridi.taskmanager.model.Task;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);

}
