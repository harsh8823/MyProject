package com.question.QuestionService.Service.ImplService;

import com.question.QuestionService.Entities.Question;
import com.question.QuestionService.Exceptions.QuestionNotFound;
import com.question.QuestionService.Repository.QuestionRepository;
import com.question.QuestionService.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class QuestionServiceImpl implements QuestionService {

    @Autowired
    QuestionRepository questionRepository;

    @Override
    public Question create(Question question) {
        return questionRepository.save(question);
    }

    @Override
    public List<Question> getAll() {
        return questionRepository.findAll();
    }

    @Override
    public Question getOne(Long id) {
        Optional<Question> response=questionRepository.findById(id);
        if(response.isEmpty()) throw new QuestionNotFound("Not valid Question id");
        return response.get();
    }

    @Override
    public List<Question> getQuiz(Long quizId) {
        return questionRepository.findByQuizId(quizId);
    }
}
