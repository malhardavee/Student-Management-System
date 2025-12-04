package com.LearningPath.Learning.Path.Service.impl;

import com.LearningPath.Learning.Path.Dto.ClassroomDTO;
import com.LearningPath.Learning.Path.Entity.Classroom;
import com.LearningPath.Learning.Path.Repository.ClassroomRepository;
import com.LearningPath.Learning.Path.Service.ClassroomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClassroomServiceImpl implements ClassroomService {

    private final ClassroomRepository classroomRepository;

    @Override
    public ClassroomDTO createClassroom(ClassroomDTO classroomDTO) {
        Classroom classroom = Classroom.builder()
                .teacherName(classroomDTO.getTeacherName())
                .subject(classroomDTO.getSubject())
                .build();

        Classroom saved = classroomRepository.save(classroom);
        classroomDTO.setId(saved.getId());
        return classroomDTO;
    }

    @Override
    public ClassroomDTO updateClassroom(Long id, ClassroomDTO classroomDTO) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classroom not found"));

        classroom.setTeacherName(classroomDTO.getTeacherName());
        classroom.setSubject(classroomDTO.getSubject());

        Classroom updated = classroomRepository.save(classroom);

        return new ClassroomDTO(updated.getId(), updated.getTeacherName(), updated.getSubject());
    }

    @Override
    public List<ClassroomDTO> getAllClassrooms() {
        return classroomRepository.findAll()
                .stream()
                .map(c -> new ClassroomDTO(c.getId(), c.getTeacherName(), c.getSubject()))
                .collect(Collectors.toList());
    }

    @Override
    public ClassroomDTO getClassroomById(Long id) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classroom not found"));

        return new ClassroomDTO(classroom.getId(), classroom.getTeacherName(), classroom.getSubject());
    }

    @Override
    public void deleteClassroom(Long id) {
        classroomRepository.deleteById(id);
    }
}
