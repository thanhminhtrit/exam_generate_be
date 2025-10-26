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
@Entity @Table(name = "question")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false) @JoinColumn(name = "lesson_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Lesson lesson;

    @ManyToOne(optional = false) @JoinColumn(name = "level_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Level level;

    @ManyToOne(optional = false) @JoinColumn(name = "type_id")
    @JsonIdentityReference(alwaysAsId = true)
    private QuestionType type;

    @Column(nullable = false, columnDefinition = "text") private String stem;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb") private Map<String,Object> metadata;

    @Column(columnDefinition = "text") private String explanation;
    @Builder.Default private Boolean isPublic = true;

    @Builder.Default private Integer timesUsed = 0;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default private List<QuestionOption> options = new ArrayList<>();
}
