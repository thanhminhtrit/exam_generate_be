package com.sba301.exam_generate.payloads.request;

import lombok.Data;

@Data
public class UpdateGradeRequest {
    private String name;
    private Integer orderNo;
}
