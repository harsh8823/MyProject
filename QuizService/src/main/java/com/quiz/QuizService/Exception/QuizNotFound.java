package com.quiz.QuizService.Exception;

public class QuizNotFound extends RuntimeException{
    public QuizNotFound(String msg){
        super(msg);
    }
}
