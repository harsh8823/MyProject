package com.quiz.QuizService.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/quiz-test")
public class TestController {
    @GetMapping
    public String quizTest(){
        return "This is quiz test controller";
    }
}
