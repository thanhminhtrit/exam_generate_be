package com.sba301.exam_generate.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "matrix_lesson")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class MatrixLesson {
    @EmbeddedId
    private MatrixLessonId id;

    @ManyToOne
    @MapsId("matrixId")
    @JoinColumn(name = "matrix_id")
    @JsonIdentityReference(alwaysAsId = true)
    private ExamMatrix matrix;

    @ManyToOne
    @MapsId("lessonId")
    @JoinColumn(name = "lesson_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Lesson lesson;

    @Column(name = "coverage_percent")
    private BigDecimal coveragePercent;
}
