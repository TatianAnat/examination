package org.skypro.examination.service.impl;

import org.skypro.examination.model.Question;
import org.skypro.examination.service.QuestionService;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * реализация QuestionService для вопросов Java
 */
@Service
public class JavaQuestionService implements QuestionService {
    private final List<Question> questions = new ArrayList<>();
    private final Random random = new Random();

    @Override
    public void addQuestion(Question question) {
        questions.add(question);
    }

    @Override
    public void removeQuestion(Question question) {
        boolean removed = questions.remove(question);
        if (!removed) {
            throw new QuestionNotFoundException("Qustion not found!");
        }
    }

    @Override
    public Set<Question> findAllQuestions() {
        return new HashSet<>(questions);
    }

    @Override
    public Question getRandomQuestion() {
        int index = random.nextInt(questions.size());
        return questions.get(index);
    }
}
