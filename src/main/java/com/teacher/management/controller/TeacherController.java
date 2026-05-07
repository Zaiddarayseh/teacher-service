package com.teacher.management.controller;

import com.teacher.management.model.request.TeacherCreateRequest;
import com.teacher.management.model.response.TeacherResponse;
import com.teacher.management.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    TeacherService teacherService;

    @Autowired
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/")
    public TeacherResponse createTeacher(@RequestBody TeacherCreateRequest request) {

        return teacherService.createTeacher(request);
    }

    @GetMapping("/all")
    public List<TeacherResponse> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    @GetMapping("/all-with-pagenation")
    public Page<TeacherResponse> getAllTeachersPagenation(@RequestParam int page, @RequestParam int size) {

        return teacherService.getAllTeachersPagenation(page, size);
    }

    @GetMapping("/{id}")
    public TeacherResponse getTeacherById(@PathVariable String id) {

        return teacherService.getTeacherById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTeacherById(@PathVariable String id) {

        teacherService.deleteTeacherById(id);
    }

    @PutMapping("/{id}")
    public TeacherResponse updateTeacherNameById(@PathVariable String id, @RequestParam String name) {

        return teacherService.updateTeacherNameById(id, name);
    }

}
