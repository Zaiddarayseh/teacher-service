package com.teacher.management.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class AuditEvent {

    private String name;
    private String action;
    private String description;
    private LocalDateTime createAt;
}
