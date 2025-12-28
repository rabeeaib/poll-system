package com.poll.pollservice.controller;

import com.poll.pollservice.model.PollQuestion;
import com.poll.pollservice.model.UserAnswer;
import com.poll.pollservice.service.PollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/questions")
public class PollController {

    @Autowired
    private PollService pollService;

    @PostMapping
    public ResponseEntity<PollQuestion> createQuestion(@RequestBody PollQuestion question) {
        PollQuestion created = pollService.createQuestion(question);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PollQuestion>> getAllQuestions() {
        List<PollQuestion> questions = pollService.getAllQuestions();
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PollQuestion> getQuestionById(@PathVariable Long id) {
        PollQuestion question = pollService.getQuestionById(id);
        if (question == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(question, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PollQuestion> updateQuestion(@PathVariable Long id, @RequestBody PollQuestion question) {
        PollQuestion updated = pollService.updateQuestion(id, question);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        pollService.deleteQuestion(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/{id}/answer")
    public ResponseEntity<UserAnswer> submitAnswer(@PathVariable Long id, @RequestBody UserAnswer answer) {
        answer.setQuestionId(id);
        UserAnswer saved = pollService.submitAnswer(answer);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/{id}/results")
    public ResponseEntity<Map<String, Long>> getQuestionResults(@PathVariable Long id) {
        Map<String, Long> results = pollService.getQuestionResults(id);
        return new ResponseEntity<>(results, HttpStatus.OK);
    }

    @GetMapping("/{id}/total")
    public ResponseEntity<Long> getTotalAnswers(@PathVariable Long id) {
        long total = pollService.getTotalAnswersForQuestion(id);
        return new ResponseEntity<>(total, HttpStatus.OK);
    }

    @GetMapping("/users/{userId}/answers")
    public ResponseEntity<List<UserAnswer>> getUserAnswers(@PathVariable Long userId) {
        List<UserAnswer> answers = pollService.getUserAnswers(userId);
        return new ResponseEntity<>(answers, HttpStatus.OK);
    }

    @GetMapping("/users/{userId}/count")
    public ResponseEntity<Long> getUserAnswerCount(@PathVariable Long userId) {
        long count = pollService.getUserAnswerCount(userId);
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    @GetMapping("/all-with-results")
    public ResponseEntity<List<Map<String, Object>>> getAllQuestionsWithResults() {
        List<Map<String, Object>> results = pollService.getAllQuestionsWithResults();
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
}