package com.teacher.management.service;

import com.teacher.management.dto.AuditEvent;
import com.teacher.management.model.entity.TeacherEntity;
import com.teacher.management.model.request.TeacherCreateRequest;
import com.teacher.management.model.response.TeacherResponse;
import com.teacher.management.repository.TeacherRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    TeacherRepository teacherRepository;
    ModelMapper modelMapper;
    MongoTemplate mongoTemplate;
    TeacherProducer teacherProducer;

    public TeacherService(TeacherRepository teacherRepository, ModelMapper modelMapper, MongoTemplate mongoTemplate, TeacherProducer teacherProducer) {

        this.teacherRepository = teacherRepository;
        this.modelMapper = modelMapper;
        this.mongoTemplate = mongoTemplate;
        this.teacherProducer = teacherProducer;
    }

    public TeacherResponse createTeacher(TeacherCreateRequest request) {

        Optional<TeacherEntity> isTeacherFound = teacherRepository.findById(request.getId());

        if (isTeacherFound.isPresent()) throw new RuntimeException("Teacher already exict");

        TeacherEntity teacher = modelMapper.map(request, TeacherEntity.class);

        TeacherEntity savedTeacher = teacherRepository.save(teacher);

        {
            AuditEvent event = AuditEvent.builder()
                    .name(savedTeacher.getName())
                    .action("CREATE_Teacher")
                    .description("Teacher created successfully")
                    .createAt(LocalDateTime.now())
                    .build();

            teacherProducer.sendAuditEvent(event);
        }

        return modelMapper.map(savedTeacher, TeacherResponse.class);
    }


    public List<TeacherResponse> getAllTeachers() {

        List<TeacherEntity> teachers = teacherRepository.findAll();

        return teachers.stream().map(teacher -> modelMapper.map(teacher,TeacherResponse.class)).toList();
    }


    public Page<TeacherResponse> getAllTeachersPagenation(int page, int size) {

        PageRequest pageable = PageRequest.of(page, size);

        Page<TeacherEntity> teachers = teacherRepository.findAll(pageable);

        return teachers.map(teacher -> modelMapper.map(teacher, TeacherResponse.class));
    }

    public TeacherResponse getTeacherById (String id) {

        TeacherEntity teacher = teacherRepository.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found !!!"));

        return modelMapper.map(teacher, TeacherResponse.class);
    }

    public void deleteTeacherById(@PathVariable String id) {

        teacherRepository.deleteById(id);

        /*Query query = new Query(Criteria.where("_id").is(id));
        mongoTemplate.remove(query, TeacherEntity.class);
        --or--
        Query query = new Query(Criteria.where("email").is(email));
        mongoTemplate.remove(query, TeacherEntity.class);*/
    }

    public TeacherResponse updateTeacherNameById(String id, String name) {

        Update update = new Update().set("Name", name);
        Query query = new Query(Criteria.where("_id").is(id));

         TeacherEntity teacherUpdated = mongoTemplate.findAndModify(query, update, TeacherEntity.class);
         return modelMapper.map(teacherUpdated, TeacherResponse.class);
    }

}
