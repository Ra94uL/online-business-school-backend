package com.example.onlinebusinessschoolbackend.exception;

public class CourseNotFoundException extends RuntimeException {

    public CourseNotFoundException(String message){
        super(message);
    }


}
