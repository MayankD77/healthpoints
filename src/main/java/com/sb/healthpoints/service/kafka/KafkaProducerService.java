package com.sb.healthpoints.service.kafka;

import com.sb.healthpoints.dto.kafka.PointsDTO;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@Service
public class KafkaProducerService {

    private final KafkaTemplate<Long, PointsDTO> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<Long, PointsDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(PointsDTO message){

      kafkaTemplate.send("points-event", message.getMemberId(), message)
                      .whenComplete((result, exception) -> {

            if (exception == null) {
                System.out.println("Message sent successfully!");
                System.out.println("Topic: " +
                        result.getRecordMetadata().topic());
                System.out.println("Partition: " +
                        result.getRecordMetadata().partition());
                System.out.println("Offset: " +
                        result.getRecordMetadata().offset());
            } else {
                System.out.println("Message sending failed!");
                exception.printStackTrace();
            }
        });
    }

}
