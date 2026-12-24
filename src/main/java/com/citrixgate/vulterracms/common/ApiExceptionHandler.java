package com.citrixgate.vulterracms.common;

import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.jspecify.annotations.NonNull;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    ProblemDetail notFound(@NonNull NotFoundException notFoundException) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, notFoundException.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    ProblemDetail conflict(@NonNull ConflictException conflictException) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, conflictException.getMessage());
    }

    @ExceptionHandler({ OptimisticEntityLockException.class, DataIntegrityViolationException.class })
    ProblemDetail dataConflict(@NonNull Exception exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage() + " - This may be due to concurrent modifications or data integrity issues.");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail invalidRequest(@NonNull MethodArgumentNotValidException methodArgumentNotValidException) {
        Map<String, String> errors = new LinkedHashMap<>();

        methodArgumentNotValidException.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed.");
        problem.setProperty("errors", errors);

        return problem;
    }

}
