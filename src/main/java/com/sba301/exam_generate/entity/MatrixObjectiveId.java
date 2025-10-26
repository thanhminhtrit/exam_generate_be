package com.sba301.exam_generate.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class MatrixObjectiveId implements Serializable {
    @Column(name = "matrix_id") private UUID matrixId;
    @Column(name = "objective_id") private UUID objectiveId;
}
