package org.skypro.exam.service;

import org.skypro.exam.domain.Question;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
        createQuestionAndAnswer();
    }

    private void createQuestionAndAnswer() {
        Question quest1 = new Question("Что такое Java", "Объектно-ориентированный, платформонезависимый язык программирования");
        Question quest2 = new Question("JDK содержит…", "Инструменты разработки (компилятор, JRE)");
        Question quest3 = new Question("Базовые типы в Java", "int, double, boolean, char, String");
        Question quest4 = new Question("Для чего используется if-else", "Для условного выполнения кода");
        Question quest5 = new Question("Для чего циклы for/while", "Для повторения кода, если условие еще не наступило");
        Question quest6 = new Question("Что такое класс и объект", "Класс - шаблон создания объекта, объект - экземпляр класса");
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Collection<Question> allQuestions = questionService.getAll();
        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,"запрошено больше вопросов, чем есть в сервисе");
        }

        Set<Question> uniqueQuestions = new HashSet<>();
        while (uniqueQuestions.size() < amount) {
            uniqueQuestions.add(questionService.getRandomQuestion());
        }

        return uniqueQuestions;
    }
}