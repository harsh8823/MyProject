package com.question.QuestionService.Service;

import com.question.QuestionService.Entities.Question;

import java.util.List;

public interface QuestionService {

    Question create(Question question);

    List<Question> getAll();

    Question getOne(Long id);

    List<Question> getQuiz(Long quizId);

}
