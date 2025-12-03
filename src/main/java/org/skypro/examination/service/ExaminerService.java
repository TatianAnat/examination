package org.skypro.examination.service;
import org.skypro.examination.model.Question;

import java.util.Set;

public interface ExaminerService {
    Set<Question> getQuestions();
}
