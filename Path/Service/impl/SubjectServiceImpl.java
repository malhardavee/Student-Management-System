package com.LearningPath.Learning.Path.Service.impl;

import com.LearningPath.Learning.Path.Dto.SubjectDTO;
import com.LearningPath.Learning.Path.Entity.Subject;
import com.LearningPath.Learning.Path.Repository.SubjectRepository;
import com.LearningPath.Learning.Path.Service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    @Override
    public SubjectDTO createSubject(SubjectDTO subjectDTO) {
        Subject subject = Subject.builder()
                .name(subjectDTO.getName())
                .code(subjectDTO.getCode())
                .build();

        Subject saved = subjectRepository.save(subject);
        subjectDTO.setId(saved.getId());
        return subjectDTO;
    }

    @Override
    public SubjectDTO updateSubject(Long id, SubjectDTO subjectDTO) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        subject.setName(subjectDTO.getName());
        subject.setCode(subjectDTO.getCode());

        Subject updated = subjectRepository.save(subject);
        return new SubjectDTO(updated.getId(), updated.getName(), updated.getCode());
    }

    @Override
    public List<SubjectDTO> getAllSubjects() {
        return subjectRepository.findAll()
                .stream()
                .map(s -> new SubjectDTO(s.getId(), s.getName(), s.getCode()))
                .collect(Collectors.toList());
    }

    @Override
    public SubjectDTO getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        return new SubjectDTO(subject.getId(), subject.getName(), subject.getCode());
    }

    @Override
    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }
}
