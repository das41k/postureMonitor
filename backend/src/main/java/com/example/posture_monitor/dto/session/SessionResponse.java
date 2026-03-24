package com.example.posture_monitor.dto.session;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionResponse {
    private Long sessionId;
    private Long userId;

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
