package com.samuelsilva.agenda.model;

import org.springframework.data.jpa.repository.JpaRepository;

// realiza a interação com o banco SQL
public interface TaskRepository extends JpaRepository<Task, Long> {
}
