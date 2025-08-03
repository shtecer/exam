package org.skypro.exam.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.exam.domain.Question;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTests {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void getQuestions_ReturnQuestions() {
        Set<Question> Questions = new HashSet<>();
        Questions.add(new Question("Q1", "A1"));
        Questions.add(new Question("Q2", "A2"));
        Questions.add(new Question("Q3", "A3"));

        when(questionService.getAll()).thenReturn(Questions);
        when(questionService.getRandomQuestion())
                .thenReturn(new Question("Q1", "A1"))
                .thenReturn(new Question("Q2", "A2"));

        var result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
    }

    @Test
    void getQuestions_tooManyRequested_shouldThrowException() {
        Set<Question> Questions = new HashSet<>();
        Questions.add(new Question("Q1", "A1"));

        when(questionService.getAll()).thenReturn(Questions);

        assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(2));
    }
}