package com.juanrz24.ventra.exception;

import com.juanrz24.ventra.dto.response.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public ApiError invalidRequest(MethodArgumentNotValidException ex, HttpServletRequest req) {
        // Traducimos los FieldError de Spring a los nuestros para no exponer
        // tipos del framework en el JSON de la API.
        List<ApiError.FieldError> errores = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> new ApiError.FieldError(e.getField(), e.getDefaultMessage()))
                .toList();

        return new ApiError(
                Instant.now(),
                HttpStatus.UNPROCESSABLE_CONTENT.value(),
                ErrorCode.VALIDATION,
                "Invalid Request",
                req.getRequestURI(),
                errores);


    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError messageNotReadable(HttpMessageNotReadableException ex, HttpServletRequest req) {

        return new ApiError(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                ErrorCode.UNREADABLE_BODY,
                "El cuerpo de la peticion no se pudo leer",
                req.getRequestURI(),
                List.of()

        );
    }

    @ExceptionHandler(DuplicateSkuException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiError duplicateSku(DuplicateSkuException ex, HttpServletRequest req){



    return new ApiError(
            Instant.now(),
            HttpStatus.CONFLICT.value(),
            ErrorCode.DUPLICATE_SKU,
            ex.getMessage(),
            req.getRequestURI(),
            List.of()

    );
}
}