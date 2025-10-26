package com.sba301.exam_generate.payloads.request;

import lombok.Data;

@Data
public class UpdateObjectiveRequest {
    private String code;
    private String content;
    private String tags;
    private Boolean active;
}
