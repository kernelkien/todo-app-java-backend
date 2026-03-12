package com.example.todoapp.dto;

import com.example.todoapp.model.Priority;
import com.example.todoapp.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoDTO {

    @NotBlank(message = "Title is required")
    @Size(max = 30)
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 30)
    private String description;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    private Priority priority = Priority.NORMAL;

    private Status status;
    private List<String> imageUrls;
    private List<String> thumbUrls;

}
