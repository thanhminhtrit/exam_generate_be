package com.sba301.exam_generate.payloads.response;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseResponse {
    private String message;
    private int status;
    private Object data;
}
