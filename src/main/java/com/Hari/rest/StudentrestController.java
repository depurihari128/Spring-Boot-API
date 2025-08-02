package com.Hari.rest;

import com.Hari.Entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentrestController {
    private List<Student> theStudent;
    //@PostConsturct it loads only once student data;
    @PostConstruct
    public void loadData(){
        theStudent=new ArrayList<>();
        theStudent.add(new Student("Hari","Depuri"));
        theStudent.add(new Student("krishna","Depuri"));
        theStudent.add(new Student("Harikrishna","Depuri"));
    }
    //i created end of url
    @GetMapping("/Students")
    public List<Student> getStudents(){
        return theStudent;
    }
    //defind the end point or "/Student"/{StudentId}" return the index point
    @GetMapping("/Students/{StudentId}")
    public Student getStudent (@PathVariable int StudentId){
        if((StudentId>= theStudent.size())|| (StudentId<0)){
            throw new StudentNotFoundException("Student not found "+StudentId);
        }
        return theStudent.get(StudentId);
    }
    // add the exception handleException()
    @ExceptionHandler
    public ResponseEntity<StudentErrorSponse> handleException (StudentNotFoundException exc) {
        // create aStudent Error response
        StudentErrorSponse error=new StudentErrorSponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);

    }
    // another way of the exceptions
    @ExceptionHandler
    public ResponseEntity<StudentErrorSponse> handleException (Exception exc){
        StudentErrorSponse error=new StudentErrorSponse();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
}
