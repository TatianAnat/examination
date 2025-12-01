package org.skypro.examination.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.examination.model.Question;
import org.skypro.examination.service.impl.ExaminerServiceImpl;
import org.skypro.examination.service.impl.JavaQuestionService;

import java.util.Set;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExaminerServiceImplTest {

    private JavaQuestionService questionService;
    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
        questionService.addQuestion(new Question("What is Java?", "A programming language"));
        questionService.addQuestion(new Question("What is JVM?", "Java Virtual Machine"));

        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void getRandomUniqueQuestions_ReturnsUniqueExpectedNumber() {
        Set<Question> questions = examinerService.getRandomUniqueQuestions(2);
        assertThat(questions).hasSize(2);
    }

    @Test
    void getRandomUniqueQuestions_ThrowsWhenRequestMoreThanAvailable() {
        assertThrows(IllegalArgumentException.class,
                () -> examinerService.getRandomUniqueQuestions(3));
    }

    @Test
    void getQuestions_ReturnsAllQuestions() {
        Set<Question> questions = examinerService.getQuestions();
        assertThat(questions).hasSize(2);
        assertThat(questions).extracting(Question::getQuestion)
                .containsExactlyInAnyOrder("What is Java?", "What is JVM?");
    }
}