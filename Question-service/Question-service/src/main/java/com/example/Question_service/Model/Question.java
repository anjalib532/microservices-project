package com.example.Question_service.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="question")
public class Question {

    @Id
    private  int id;
   private String questions;
   private  String option1;
   private String option2;
   private String option3;
   private String option4;
   private String keyanswer;
   private  String category;
   private String difficultylevel;
}
