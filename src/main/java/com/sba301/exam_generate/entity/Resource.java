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

import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity @Table(name = "resource")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Resource {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Teacher teacher;

    @ManyToOne @JoinColumn(name = "lesson_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Lesson lesson;

    @ManyToOne @JoinColumn(name = "matrix_id")
    @JsonIdentityReference(alwaysAsId = true)
    private ExamMatrix matrix;

    @Column(nullable = false) private String type; // "FILE" | "URL"
    private String name;

    @Column(name = "url_or_path") private String urlOrPath;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "meta", columnDefinition = "jsonb")
    private Map<String,Object> meta;
}
