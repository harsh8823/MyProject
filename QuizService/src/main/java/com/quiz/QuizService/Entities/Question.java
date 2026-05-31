package com.quiz.QuizService.Entities;


import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Question {

    Long questionId;
    String question;
    Long quizId;

}
