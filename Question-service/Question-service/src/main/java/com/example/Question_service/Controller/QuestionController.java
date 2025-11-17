package com.example.Question_service.Controller;


import com.example.Question_service.Model.Question;
import com.example.Question_service.Model.QuestionWrapper;
import com.example.Question_service.Model.Response;
import com.example.Question_service.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class QuestionController {

    @Autowired
    QuestionService questionservice;

    @GetMapping("/getAllQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionservice.getAllQuestions();
    }

    @GetMapping("/getQuestionsByCategory/{category}")
    public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category){
        return questionservice.getQuestionByCategory(category);
    }

    @PostMapping("/addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
       return questionservice.addQuestion(question);

    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsforQuiz(@RequestParam String categoryName, @RequestParam Integer numbofQues){

        return questionservice.getQuestionsforQuiz(categoryName, numbofQues);
    }

    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds){
        return questionservice.getQuestionFromId(questionIds);
    }

    @PostMapping("/submit")
    public ResponseEntity<Integer> caluclateResult(@RequestBody List<Response> responses){
        return questionservice.caluclateResult(responses);
    }

    }


