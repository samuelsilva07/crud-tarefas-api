package com.samuelsilva.agenda.service.impl;

import com.samuelsilva.agenda.model.TaskRepository;
import com.samuelsilva.agenda.model.Task;
import com.samuelsilva.agenda.service.TaskService;
import com.samuelsilva.agenda.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Iterable<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task findById(Long id) {
        if (idIsValid(id)) return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        throw new TaskNotFoundException(id);
    }

    @Override
    public Task save(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Task update(Long id, Task task) {
        Task existing = findById(id);
        existing.update(task.getName(), task.getDescription());
        return taskRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        if (idIsValid(id)) taskRepository.deleteById(id);
        throw new TaskNotFoundException(id);
    }

    private boolean idIsValid(Long id) {
        return id != null && id > 0;
    }
}
