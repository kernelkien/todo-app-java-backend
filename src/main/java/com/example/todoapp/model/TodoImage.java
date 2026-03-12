package com.example.todoapp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "todo_images")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "todo_id", nullable = false)
    @JsonBackReference
    private Todo todo;

    @Column(name = "image_url", nullable = false)
    private String imageUrl;

    @Column(name = "thumb_url", nullable = false)
    private String thumbUrl;

}