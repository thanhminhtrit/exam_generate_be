package com.sba301.exam_generate.payloads.request;

import lombok.Data;

@Data
public class UpdateLessonRequest {
    private String code;
    private String name;
    private String summary;
}
