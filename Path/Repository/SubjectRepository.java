package com.LearningPath.Learning.Path.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.LearningPath.Learning.Path.Entity.Subject;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
