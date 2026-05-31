package com.quiz.QuizService.Services;

import com.quiz.QuizService.Entities.Question;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

//@FeignClient(url="http://localhost:8082",value="Question-Client") //BASE URL
//Now we using load balancer then we have to use service id in url
@FeignClient(name="QUESTION-SERVICE") //BASE URL

public interface QuestionClient {

    @GetMapping("/api/v1/question/quiz/{quizId}")
    List<Question> getQuestionOfQuiz(@PathVariable Long quizId);

}
