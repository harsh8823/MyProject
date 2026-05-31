package com.quiz.QuizService.Controller;

import com.quiz.QuizService.Entities.Quiz;
import com.quiz.QuizService.Services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/quiz")

public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping
    public Quiz add(@RequestBody Quiz quiz){
        return quizService.add(quiz);
    }

    @GetMapping
    public List<Quiz> getAll(){
        return  quizService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity get(@PathVariable Long id){
            Quiz response=quizService.get(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
