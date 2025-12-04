package com.LearningPath.Learning.Path.Service;

import com.LearningPath.Learning.Path.Dto.ClassroomDTO;
import java.util.List;

public interface ClassroomService {

    ClassroomDTO createClassroom(ClassroomDTO classroomDTO);

    ClassroomDTO updateClassroom(Long id, ClassroomDTO classroomDTO);

    List<ClassroomDTO> getAllClassrooms();

    ClassroomDTO getClassroomById(Long id);

    void deleteClassroom(Long id);
}
