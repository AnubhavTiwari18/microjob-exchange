package com.microjob.microjob_exchange.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "task_completions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskCompletion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime completedAt = LocalDateTime.now();

    @Column(length = 2000)
    private String completionNotes;

    @ManyToOne
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;
}