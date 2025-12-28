package com.poll.pollservice.model;

public class UserAnswer {

    private Long id;
    private Long userId;
    private Long questionId;
    private Integer selectedOption;

    public UserAnswer() {}

    public UserAnswer(Long id, Long userId, Long questionId, Integer selectedOption) {
        this.id = id;
        this.userId = userId;
        this.questionId = questionId;
        this.selectedOption = selectedOption;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public Integer getSelectedOption() { return selectedOption; }
    public void setSelectedOption(Integer selectedOption) { this.selectedOption = selectedOption; }
}