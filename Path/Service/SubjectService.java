package com.LearningPath.Learning.Path.Service;

import com.LearningPath.Learning.Path.Dto.SubjectDTO;
import java.util.List;

public interface SubjectService {

    SubjectDTO createSubject(SubjectDTO subjectDTO);

    SubjectDTO updateSubject(Long id, SubjectDTO subjectDTO);

    List<SubjectDTO> getAllSubjects();

    SubjectDTO getSubjectById(Long id);

    void deleteSubject(Long id);
}
