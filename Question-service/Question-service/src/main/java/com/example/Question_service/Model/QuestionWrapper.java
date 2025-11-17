package com.example.Question_service.Model;

import lombok.Data;

@Data
public class QuestionWrapper {

    private  Integer id;
    private String questions;
    private  String option1;
    private String option2;
    private String option3;
    private String option4;
    private  String category;
    private String difficultylevel;

    public QuestionWrapper(Integer id, String questions, String option1, String option2, String option3, String option4, String category, String difficultylevel) {
        this.id = id;
        this.questions = questions;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.category = category;
        this.difficultylevel = difficultylevel;
    }

    public QuestionWrapper() {

    }
}
