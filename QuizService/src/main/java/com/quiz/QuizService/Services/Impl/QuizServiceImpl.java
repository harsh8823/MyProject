package com.quiz.QuizService.Services.Impl;

import com.quiz.QuizService.Entities.Quiz;
import com.quiz.QuizService.Exception.QuizNotFound;
import com.quiz.QuizService.Repository.QuizRepository;
import com.quiz.QuizService.Services.QuestionClient;
import com.quiz.QuizService.Services.QuizService;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    QuizRepository quizRepository;

    @Autowired
    QuestionClient questionClient;

    @Override
    public Quiz add(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public List<Quiz> getAll() {
        List<Quiz> quizzes=quizRepository.findAll();
        for(Quiz quiz:quizzes){
            quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
        }
        return quizzes;
    }

    @Override
    public Quiz get(Long id) {
        Optional<Quiz> response=quizRepository.findById(id);
        if(response.isEmpty()) throw new QuizNotFound("Invalid Id");
        Quiz quiz=response.get();
        quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
        return quiz;
    }
}
