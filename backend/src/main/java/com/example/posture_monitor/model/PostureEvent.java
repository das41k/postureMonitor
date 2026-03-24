package com.example.posture_monitor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostureEvent {
    private String id;
    private Session session;
    private LocalDateTime timestamp;    // каждая секунда
    private String postureStatus;       // GOOD/SLIGHT/SEVERE
    private Double shoulderAngle;       // угол плеч
    private Double neckAngle;           // угол шеи
    private Double postureScore;        // балл
}
