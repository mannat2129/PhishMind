package com.mindvector.model;

public class Question {

    private int id;
    private String questionText;
    private String trait;

    public Question(int id, String questionText, String trait) {
        this.id = id;
        this.questionText = questionText;
        this.trait = trait;
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getTrait() {
        return trait;
    }
}