package com.example.posture_monitor.dto.posture;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostureDataDTO {
    private String postureStatus;    // GOOD, SLIGHT_SLOUCH, SEVERE_SLOUCH
    private Double postureScore;     // балл осанки (0-100)
    private LocalDateTime timestamp;
}
