package com.microjob.microjob_exchange.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Double budget;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "poster_id", nullable = false)
    private User poster;

    @ManyToOne
    @JoinColumn(name = "acceptor_id")
    private User acceptor; // user assigned to task

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL)
    private List<Application> applications;
}
