package com.vijay.chennam.exception;

import com.vijay.chennam.dto.EmployeeResponseStatus;
import com.vijay.chennam.utils.ResponseUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class EmployeeExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<EmployeeResponseStatus> handleEmployeeNotFound() {

        return new ResponseEntity<>(EmployeeResponseStatus.builder()
                .status(ResponseUtils.FAILURE_STATUS)
                .message(ResponseUtils.NO_DATA_MESSAGE)
                .build(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<EmployeeResponseStatus> handleAnyException() {

        return new ResponseEntity<>(EmployeeResponseStatus.builder()
                .status(ResponseUtils.FAILURE_STATUS)
                .message(ResponseUtils.FOR_COMMON_MESSAGE)
                .build(), HttpStatus.NOT_FOUND);
    }
}
