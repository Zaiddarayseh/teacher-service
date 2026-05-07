package com.teacher.management.service;

import com.teacher.management.dto.AuditEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;


@Service
@RequiredArgsConstructor
public class TeacherProducer {

    private final KafkaTemplate<String, AuditEvent> kafkaTemplate;

    public void sendAuditEvent(AuditEvent event) {

        kafkaTemplate.send("audit2", event);
    }
}
