package com.sba301.exam_generate.payloads.request;

import lombok.Data;

@Data
public class UpdateQuestionOptionRequest {
    private String content;
    private Boolean isCorrect;
    private Integer orderNo;
    private String rationale;
}
