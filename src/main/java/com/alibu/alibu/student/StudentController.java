package com.alibu.alibu.student;

import java.util.HashMap;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;


@RestController
public class StudentController {

    
    private final StudentService service;
    
    public StudentController(StudentService service) {
        this.service = service;
    }

     
    @GetMapping("/students")
    public List<StudentResposeDTO> findAllStudents()
        {
        return this.service.findAllStudents();
        
    } 

    @GetMapping("/students/{student-id}")
    public StudentResposeDTO findStudentById(
        @PathVariable("student-id") Integer id
    ){
        return this.service.findStudentById(id);
    }

    @PostMapping("/students")
    public StudentResposeDTO saveStudent(
        @Valid @RequestBody StudentDTo dto
    ){
        return this.service.saveStudent(dto);
       
    }

    
 
    @GetMapping("/students/search/{student-name}")
    public List<StudentResposeDTO> findStudentByName(
        @PathVariable("student-name") String name
    ){
        return this.service.findStudentByName(name);
    }    

    @DeleteMapping("/students/{student-id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(
        @ PathVariable("student-id") Integer id
    ){
        this.service.delete(id);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(
        MethodArgumentNotValidException  exp
    ){
        var errors = new HashMap<String, String>();
        exp.getBindingResult().getAllErrors().forEach(error-> {
            var fieldname = ((FieldError)error).getField();
            var errorMessage = error.getDefaultMessage();
            errors.put(fieldname, errorMessage);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
    
}
