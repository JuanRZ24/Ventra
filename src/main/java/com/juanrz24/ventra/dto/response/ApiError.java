package com.juanrz24.ventra.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import com.juanrz24.ventra.exception.ErrorCode;

import java.time.Instant;
import java.util.List;


public record ApiError(
        Instant timestamp,
        int status,
        ErrorCode code,
        String message,
        String path,
        @JsonInclude(JsonInclude.Include.NON_EMPTY)
        List<FieldError> errors
) {

    public record FieldError(String field, String message){}



}
