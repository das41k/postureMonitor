package com.example.posture_monitor.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;


    // Время сеанса
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer durationMinutes;

    // Количество сутулостей
    private Integer totalSlouches;        // Всего раз сутулился
    private Integer severeSlouches;       // Сильно сутулился
    private Integer slightSlouches;       // Слегка сутулился

    private Double averagePostureScore;   // Средний балл
    private Double minPostureScore;       // Худший балл
    private Double maxPostureScore;       // Лучший балл

}
