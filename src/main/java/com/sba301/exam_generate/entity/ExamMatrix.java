package com.sba301.exam_generate.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "exam_matrix")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class ExamMatrix {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "teacher_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Teacher teacher;

    @Column(nullable = false)
    private String title;
    @Column(name = "subject_code")
    private String subjectCode;
    @Column(name = "total_questions")
    private Integer totalQuestions;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> blueprint;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "grading_rule", columnDefinition = "jsonb")
    private Map<String, Object> gradingRule;

    private String notes;

    @OneToMany(mappedBy = "matrix", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<MatrixLesson> lessonLinks = new ArrayList<>();

    @OneToMany(mappedBy = "matrix", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<MatrixObjective> objectiveLinks = new ArrayList<>();

    @OneToMany(mappedBy = "matrix", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ExamSpec> specs = new ArrayList<>();

    @OneToMany(mappedBy = "matrix", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Exam> generatedExams = new ArrayList<>();
}
