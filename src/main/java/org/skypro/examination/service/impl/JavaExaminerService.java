package org.skypro.examination.service.impl;

import org.skypro.examination.model.Question;
import org.skypro.examination.service.ExaminerService;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class JavaExaminerService implements ExaminerService {
    private final JavaQuestionService javaQuestionService;

    public JavaExaminerService(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @Override
    public Set<Question> getQuestions() {
        return (Set<Question>) javaQuestionService.findAllQuestions();
    }
}
