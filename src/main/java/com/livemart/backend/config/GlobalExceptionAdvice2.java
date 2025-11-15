package com.livemart.backend.config;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestControllerAdvice
public class GlobalExceptionAdvice2 {

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,Object> illegalArg(IllegalArgumentException ex) {
        return Map.of("status",400, "error","Bad Request", "message", ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,Object> validation(MethodArgumentNotValidException ex) {
        Map<String,Object> body = new LinkedHashMap<>();
        body.put("status", 400);
        body.put("error", "Bad Request");
        body.put("message", "Validation failed");
        body.put("errors", ex.getBindingResult().getFieldErrors().stream().map(fe ->
                Map.of("field", fe.getField(), "message", fe.getDefaultMessage(), "rejected", fe.getRejectedValue())
        ).toList());
        return body;
    }
}
