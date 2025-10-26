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

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "matrix_objective")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class MatrixObjective {
    @EmbeddedId
    private MatrixObjectiveId id;

    @ManyToOne
    @MapsId("matrixId")
    @JoinColumn(name = "matrix_id")
    @JsonIdentityReference(alwaysAsId = true)
    private ExamMatrix matrix;

    @ManyToOne
    @MapsId("objectiveId")
    @JoinColumn(name = "objective_id")
    @JsonIdentityReference(alwaysAsId = true)
    private Objective objective;

    @Column(name = "required_count")
    private Integer requiredCount;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "level_distribution", columnDefinition = "jsonb")
    private Map<String, Object> levelDistribution;
}
