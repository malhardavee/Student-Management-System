package com.LearningPath.Learning.Path.Dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassroomDTO {

    private Long id;
    private String teacherName;
    private String subject;
}
