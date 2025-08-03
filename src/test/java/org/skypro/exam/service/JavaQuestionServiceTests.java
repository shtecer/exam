package org.skypro.exam.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.exam.domain.Question;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class JavaQuestionServiceTests {

    @InjectMocks
    private JavaQuestionService javaQuestionService;

    @Test
    void addQuestion_returnQuestion() {
        String question = "Оператор + делает…";
        String answer = "Сложение";

        Question result = javaQuestionService.add(question, answer);

        assertEquals(question, result.getQuestion());
        assertEquals(answer, result.getAnswer());
        assertTrue(javaQuestionService.getAll().contains(result));
    }

    @Test
    void removeQuestion_returnQuestion() {
        Question question = javaQuestionService.add("question", "answer");

        Question result = javaQuestionService.remove(question.getQuestion(), question.getAnswer());

        assertEquals(question, result);
        assertFalse(javaQuestionService.getAll().contains(question));
    }

    @Test
    void getAll_returnCollection() {
        Question question = javaQuestionService.add("Q1", "A1");
        Collection<Question> one = javaQuestionService.getAll();

        javaQuestionService.add("Q2", "A2");
        Collection<Question> two = javaQuestionService.getAll();

        assertEquals(1, one.size());
        assertEquals(2, two.size());
    }
}