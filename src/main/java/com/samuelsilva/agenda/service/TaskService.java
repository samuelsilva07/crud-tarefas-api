package com.samuelsilva.agenda.service;

import com.samuelsilva.agenda.model.Task;

public interface TaskService {
    Iterable<Task> findAll();
    Task findById(Long id);
    Task save(Task task);
    Task update(Long id, Task task);
    void deleteById(Long id);
}
