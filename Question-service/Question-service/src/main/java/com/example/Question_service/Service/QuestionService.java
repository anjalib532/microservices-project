package com.example.Question_service.Service;


import com.example.Question_service.Model.Question;
import com.example.Question_service.Model.QuestionWrapper;
import com.example.Question_service.Model.Response;
import com.example.Question_service.Repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository questionrepository;

    public ResponseEntity<List<Question>> getAllQuestions(){
        try {
            return new ResponseEntity(questionrepository.findAll(), HttpStatus.OK);
        } catch (Exception e) {
           e.printStackTrace();
        }
          return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionByCategory(String category) {
        try{
            return new ResponseEntity<>(questionrepository.findByCategory(category), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }


    public ResponseEntity<String> addQuestion(Question question) {
        try {
            questionrepository.save(question);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuestionsforQuiz(String categoryName, Integer numbofQues){
        List<Integer> questions = questionrepository.findRandomQuestionsByCategory(categoryName, numbofQues);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }




    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionIds) {
        List<QuestionWrapper> wrapper = new ArrayList<>();
        List<Question> question = new ArrayList<>();


        for(Integer q : questionIds){
            question.add(questionrepository.findById(q).get());
        }

        for(Question q1: question){
            QuestionWrapper q3 = new QuestionWrapper();
            q3.setId(q1.getId());
            q3.setQuestions(q1.getQuestions());
            q3.setCategory(q1.getCategory());
            q3.setDifficultylevel(q1.getDifficultylevel());
            q3.setOption1(q1.getOption1());
            q3.setOption2(q1.getOption2());
            q3.setOption3(q1.getOption3());
            q3.setOption4(q1.getOption4());
            wrapper.add(q3);

        }
        return  new ResponseEntity<>(wrapper, HttpStatus.OK);
    }

    public ResponseEntity<Integer> caluclateResult(List<Response> responses) {


        int right = 0;

        for (Response response : responses) {
            Question questionsfromDB = questionrepository.findById(response.getId()).get();
            if (response.getResponse().equals(questionsfromDB.getKeyanswer())) {
                right++;

            }



        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
