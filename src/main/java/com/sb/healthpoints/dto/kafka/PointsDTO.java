package com.sb.healthpoints.dto.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PointsDTO {

    private Long memberId;
    private Long eventId;
    private Long totalPoints;
    private String pointsDescription;
}
