package com.example.todoapp.service;

import com.example.todoapp.dto.TodoDTO;
import com.example.todoapp.model.*;
import com.example.todoapp.repository.TodoImageRepository;
import com.example.todoapp.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository      todoRepository;
    private final TodoImageRepository todoImageRepository;

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo createTodo(TodoDTO dto) {
        Todo todo = new Todo();
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setDueDate(dto.getDueDate());
        todo.setPriority(dto.getPriority() != null ? dto.getPriority() : Priority.NORMAL);
        todo.setStatus(Status.PENDING);
        Todo saved = todoRepository.save(todo);

        saveImages(saved, dto.getImageUrls(), dto.getThumbUrls());
        return todoRepository.findById(saved.getId()).orElse(saved);
    }

    @Transactional
    public Todo updateTodo(Long id, TodoDTO dto) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo " + id + " not found"));
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setDueDate(dto.getDueDate());
        todo.setPriority(dto.getPriority());

        if (dto.getImageUrls() != null) {
            todoImageRepository.deleteByTodoId(id);
            todo.getImages().clear();
            saveImages(todo, dto.getImageUrls(), dto.getThumbUrls());
        }

        return todoRepository.save(todo);
    }

    public void deleteTodo(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo " + id + " not found"));
        todoRepository.delete(todo);
    }

    public Todo updateStatus(Long id, Status status) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo " + id + " not found"));
        todo.setStatus(status);
        return todoRepository.save(todo);
    }

    private void saveImages(Todo todo, List<String> imageUrls, List<String> thumbUrls) {
        if (imageUrls == null || imageUrls.isEmpty()) return;
        for (int i = 0; i < imageUrls.size(); i++) {
            TodoImage img = new TodoImage();
            img.setTodo(todo);
            img.setImageUrl(imageUrls.get(i));
            img.setThumbUrl(thumbUrls.get(i));
            todoImageRepository.save(img);
        }
    }
}