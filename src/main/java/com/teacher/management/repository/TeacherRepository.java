package com.teacher.management.repository;

import com.teacher.management.model.entity.TeacherEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TeacherRepository extends MongoRepository<TeacherEntity, String> {
}
