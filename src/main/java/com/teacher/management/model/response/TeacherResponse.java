package com.teacher.management.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherResponse {

    private String name;
    private String id;
    private String email;
    private Integer age;
    private String message;
    private String department;
}
