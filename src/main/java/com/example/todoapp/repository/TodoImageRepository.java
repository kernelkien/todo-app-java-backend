package com.example.todoapp.repository;

import com.example.todoapp.model.TodoImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoImageRepository extends JpaRepository<TodoImage, Long> {
    void deleteByTodoId(Long todoId);
}