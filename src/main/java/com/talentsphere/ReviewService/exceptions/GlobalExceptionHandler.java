package com.talentsphere.ReviewService.exceptions;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ReviewNotFoundException.class)
    public ResponseEntity<String> handleReviewNotFound(ReviewNotFoundException ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex){
        return new ResponseEntity<>("An internal error occured "+ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
    //Exception if company doesn't exist
    @ExceptionHandler(FeignException.NotFound.class)
    public ResponseEntity<String> handleFeignNotFound(FeignException e){
        return new ResponseEntity<>("Company doesn't exist so cant create a review",HttpStatus.NOT_FOUND);
    }
    //Exception if company-service completely down

    @ExceptionHandler(FeignException.ServiceUnavailable.class)
    public ResponseEntity<String> handleFeignServiceDown(FeignException e){
        return new ResponseEntity<>("Company=service is currently unavailable,please try later",HttpStatus.SERVICE_UNAVAILABLE);
    }
}
