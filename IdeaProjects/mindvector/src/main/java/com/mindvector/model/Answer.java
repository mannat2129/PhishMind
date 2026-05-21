package com.mindvector.model;

public class Answer {

    private int questionId;
    private int score;

    public Answer(int questionId, int score) {
        this.questionId = questionId;
        this.score = score;
    }

    public int getQuestionId() {
        return questionId;
    }

    public int getScore() {
        return score;
    }
}