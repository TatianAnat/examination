package org.skypro.examination.controller;

import org.skypro.examination.model.Question;
import org.skypro.examination.service.impl.JavaQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;

public class JavaQuestionController {

    private final JavaQuestionService questionService;

    @Autowired
    public JavaQuestionController(JavaQuestionService questionService) {
        this.questionService = questionService;
    }

    /**
     * добавить вопрос
     */
    @GetMapping("/add")
    public String addQuestion(@RequestParam String question,
                              @RequestParam String answer) {
        Question q = new Question(question, answer);
        questionService.addQuestion(q);
        return "Question added successfully";
    }
    /**
     * удалить вопрос
     */
    @GetMapping("/remove")
    public String removeQuestion(@RequestParam String question,
                                 @RequestParam String answer) {
        Question q = new Question(question,answer);
        boolean removed = questionService.removeQuestion(q);
        if (removed) {
            return "Question removed successfully";
        } else {
            return "Question not found";
        }
    }
    /**
     * получить список всех вопросов
     */
    @GetMapping
    public Set<Question> getAllQuestions(){
        return questionService.findAllQuestions();
    }
}
