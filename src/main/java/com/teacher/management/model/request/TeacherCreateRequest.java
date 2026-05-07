package com.teacher.management.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherCreateRequest {


    private String name;
    private String id;
    private String email;
    private Integer age;
    private String department;
}
