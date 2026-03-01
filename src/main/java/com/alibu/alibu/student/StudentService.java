package com.alibu.alibu.student;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final StudentMapper studentmapper;

    public StudentService(StudentRepository repository, StudentMapper studentmapper) {
        this.repository = repository;
        this.studentmapper = studentmapper;
    }

    public StudentResposeDTO saveStudent(StudentDTo dto){
         var student = studentmapper.toStudent(dto);
        var savedStudent = repository.save(student);
        
        return studentmapper.toStudentResposeDTO(savedStudent);
    }

    public List<StudentResposeDTO> findAllStudents(){
        return repository.findAll().stream().map(studentmapper::toStudentResposeDTO).collect(Collectors.toList());

    }

    public StudentResposeDTO findStudentById(Integer id){
        return repository.findById(id).map(studentmapper::toStudentResposeDTO).orElse(null);
    }
    
    public List<StudentResposeDTO> findStudentByName(String name){
        return repository.findAllByFirstNameContaining(name).stream().map( studentmapper::toStudentResposeDTO).collect(Collectors.toList());
    }

    public void delete(Integer id){
        repository.deleteById(id);
    }
}
