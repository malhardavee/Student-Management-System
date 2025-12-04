package com.LearningPath.Learning.Path.Controller;

import com.LearningPath.Learning.Path.Dto.ClassroomDTO;
import com.LearningPath.Learning.Path.Service.ClassroomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classrooms")
@RequiredArgsConstructor
public class ClassroomController {

    private final ClassroomService classroomService;

    // ✅ Create Classroom (ADMIN, TEACHER)
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @PostMapping
    public ResponseEntity<ClassroomDTO> createClassroom(@RequestBody ClassroomDTO classroomDTO) {
        ClassroomDTO created = classroomService.createClassroom(classroomDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // ✅ Update Classroom (ADMIN, TEACHER)
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @PutMapping("/{id}")
    public ResponseEntity<ClassroomDTO> updateClassroom(
            @PathVariable Long id,
            @RequestBody ClassroomDTO classroomDTO) {
        ClassroomDTO updated = classroomService.updateClassroom(id, classroomDTO);
        return ResponseEntity.ok(updated);
    }

    // ✅ Get All Classrooms (STUDENT, TEACHER, ADMIN)
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping
    public ResponseEntity<List<ClassroomDTO>> getAllClassrooms() {
        List<ClassroomDTO> classrooms = classroomService.getAllClassrooms();
        return ResponseEntity.ok(classrooms);
    }

    // ✅ Get Classroom by ID (STUDENT, TEACHER, ADMIN)
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping("/{id}")
    public ResponseEntity<ClassroomDTO> getClassroomById(@PathVariable Long id) {
        ClassroomDTO classroom = classroomService.getClassroomById(id);
        return ResponseEntity.ok(classroom);
    }

    // ✅ Delete Classroom (ADMIN, TEACHER)
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClassroom(@PathVariable Long id) {
        classroomService.deleteClassroom(id);
        return ResponseEntity.noContent().build();
    }
}
