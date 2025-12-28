package com.poll.pollservice.service;

import com.poll.pollservice.model.PollQuestion;
import com.poll.pollservice.model.UserAnswer;
import com.poll.pollservice.repository.PollQuestionRepository;
import com.poll.pollservice.repository.UserAnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PollService {

    @Autowired
    private PollQuestionRepository questionRepository;

    @Autowired
    private UserAnswerRepository answerRepository;

    public PollQuestion createQuestion(PollQuestion question) {
        return questionRepository.save(question);
    }

    public List<PollQuestion> getAllQuestions() {
        return questionRepository.findAll();
    }

    public PollQuestion getQuestionById(Long id) {
        return questionRepository.findById(id);
    }

    public PollQuestion updateQuestion(Long id, PollQuestion questionDetails) {
        PollQuestion question = questionRepository.findById(id);
        if (question == null) {
            throw new RuntimeException("Question not found with id: " + id);
        }

        question.setQuestionTitle(questionDetails.getQuestionTitle());
        question.setOption1(questionDetails.getOption1());
        question.setOption2(questionDetails.getOption2());
        question.setOption3(questionDetails.getOption3());
        question.setOption4(questionDetails.getOption4());

        return questionRepository.save(question);
    }

    public void deleteQuestion(Long id) {
        answerRepository.deleteByQuestionId(id);
        questionRepository.deleteById(id);
    }

    public UserAnswer submitAnswer(UserAnswer answer) {
        return answerRepository.save(answer);
    }

    public List<UserAnswer> getUserAnswers(Long userId) {
        return answerRepository.findByUserId(userId);
    }

    public long getUserAnswerCount(Long userId) {
        return answerRepository.findByUserId(userId).size();
    }

    public Map<String, Long> getQuestionResults(Long questionId) {
        Map<String, Long> results = new HashMap<>();
        results.put("option1", answerRepository.countByQuestionIdAndSelectedOption(questionId, 1));
        results.put("option2", answerRepository.countByQuestionIdAndSelectedOption(questionId, 2));
        results.put("option3", answerRepository.countByQuestionIdAndSelectedOption(questionId, 3));
        results.put("option4", answerRepository.countByQuestionIdAndSelectedOption(questionId, 4));
        return results;
    }

    public long getTotalAnswersForQuestion(Long questionId) {
        return answerRepository.countByQuestionId(questionId);
    }

    public List<Map<String, Object>> getAllQuestionsWithResults() {
        List<Map<String, Object>> results = new ArrayList<>();
        List<PollQuestion> questions = questionRepository.findAll();

        for (PollQuestion question : questions) {
            Map<String, Object> questionResult = new HashMap<>();
            questionResult.put("question", question);
            questionResult.put("results", getQuestionResults(question.getId()));
            results.add(questionResult);
        }

        return results;
    }
}