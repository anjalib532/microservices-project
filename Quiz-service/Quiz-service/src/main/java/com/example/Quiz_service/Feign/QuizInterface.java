package com.example.Quiz_service.Feign;

import com.example.Quiz_service.Model.QuestionWrapper;
import com.example.Quiz_service.Model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("Question-service")
public interface QuizInterface {

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsforQuiz(@RequestParam String categoryName, @RequestParam Integer numbofQues);




    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds);


    @PostMapping("/submit")
    public ResponseEntity<Integer> caluclateResult(@RequestBody List<Response> responses);

}
