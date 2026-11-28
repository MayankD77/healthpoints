package com.sb.healthpoints.model.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HealthDataMessage {

    //This is each members health data publishing object that members sends and sent to PointsCalc service to consume
    //and award points based on the logic.

    private String memberId;
    private String eventType;
    private String message;
}
