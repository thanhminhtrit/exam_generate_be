package com.sba301.exam_generate.payloads.request;

import lombok.Data;

import java.util.Map;

@Data
public class UpdateResourceRequest {
    private String type;
    private String name;
    private String urlOrPath;
    private Map<String, Object> meta;
}
