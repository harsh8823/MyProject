package com.question.QuestionService.Exceptions;

public class QuestionNotFound extends RuntimeException{
    public QuestionNotFound(String message){
        super(message);
    }
}
