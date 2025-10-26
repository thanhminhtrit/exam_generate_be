package com.sba301.exam_generate.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity @Table(name = "question_option")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class QuestionOption {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false) @JoinColumn(name = "question_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Question question;

    @Column(nullable = false, columnDefinition = "text") private String content;
    @Builder.Default private Boolean isCorrect = false;
    @Column(name = "order_no") private Integer orderNo;
    @Column(columnDefinition = "text") private String rationale;
}
