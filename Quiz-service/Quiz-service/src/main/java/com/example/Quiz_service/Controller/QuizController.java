package com.example.Quiz_service.Controller;


import com.example.Quiz_service.Model.QuestionWrapper;
import com.example.Quiz_service.Model.QuizDTO;
import com.example.Quiz_service.Model.Response;
import com.example.Quiz_service.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizservice;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizdto){

      return quizservice.createQuiz(quizdto.getCategoryName(),quizdto.getNumbofQuestions(),quizdto.getTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuestions(@PathVariable int id){
       return quizservice.getQuestions(id);

    }
//
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<Response> responses){
        return quizservice.calculateResult(id, responses);

    }


}
