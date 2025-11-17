package com.example.Quiz_service.Service;


import com.example.Quiz_service.Feign.QuizInterface;
import com.example.Quiz_service.Model.QuestionWrapper;
import com.example.Quiz_service.Model.Quiz;
import com.example.Quiz_service.Model.Response;
import com.example.Quiz_service.Repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizrepository;

    @Autowired
    QuizInterface quizinterface;



    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Integer> questions = quizinterface.getQuestionsforQuiz(category,numQ).getBody();

        Quiz q= new Quiz();
        q.setTitle(title);
        q.setQuestionIds(questions);
        quizrepository.save(q);

        return new ResponseEntity("success", HttpStatus.OK);

    }


    public ResponseEntity<List<QuestionWrapper>> getQuestions(int id) {
 Quiz quiz = quizrepository.findById(id).get();
     List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions = quizinterface.getQuestionsFromId(questionIds);
        return questions;
    }
//
    public ResponseEntity<Integer> calculateResult(int id, List<Response> responses) {

        ResponseEntity<Integer> score = quizinterface.caluclateResult(responses);
        return score;






    }
}
