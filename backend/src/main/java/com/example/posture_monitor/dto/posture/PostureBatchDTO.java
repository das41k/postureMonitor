package com.example.posture_monitor.dto.posture;

import lombok.Data;
import java.util.List;

@Data
public class PostureBatchDTO {
    private List<PostureDataDTO> data;        // список событий за 30 секунд
    private int intervalSeconds;               // длительность пакета

    private Integer totalChecks;               // сколько проверок в пакете
    private Double totalScore;                 // сумма баллов
    private Double minScore;                   // минимальный балл
    private Double maxScore;                   // максимальный балл
    private Integer slouchCount;               // сколько раз сутулился

    private Integer severeCount;               // из них сильно сутулился (SEVERE_SLOUCH)
    private Integer slightCount;               // из них слегка сутулился (SLIGHT_SLOUCH)
    private Double averageScore;               // средний балл за этот пакет
}
