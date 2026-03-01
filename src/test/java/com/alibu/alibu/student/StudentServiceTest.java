package com.alibu.alibu.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class StudentServiceTest {

    //which service we want to test

    @InjectMocks
    private StudentService studentservice;

    // declare the dependencies

    @Mock
    private StudentRepository repository; 

    @Mock
    private StudentMapper studentmapper;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    public void should_successfully_save_a_student(){


        StudentDTo dto= new StudentDTo("Pranjal","Srivastava","pranjal@gmail.com",1);

        Student student = new Student();
        student.setFirstName("Pranjal");
        student.setLastName("Srivastava");
        student.setEmail("pranjal@gmail.com");
        

        Student savedstudent = new Student();
        savedstudent.setFirstName("Pranjal");
        savedstudent.setLastName("Srivastava");
        savedstudent.setEmail("pranjal@gmail.com");
        

        savedstudent.setId(1);

        

        //mock calls
        when(studentmapper.toStudent(dto)).thenReturn(student);
        when(repository.save(student)).thenReturn(savedstudent);

        when(studentmapper.toStudentResposeDTO(savedstudent)).thenReturn(new StudentResposeDTO("Pranjal","Srivastava","pranjal@gmail.com"));
            
        //when
        StudentResposeDTO studentresponsedto = studentservice.saveStudent(dto);

        //Then
        assertEquals(dto.firstName(),studentresponsedto.firstName());
        assertEquals(dto.lastName(),studentresponsedto.lastName());
        assertEquals(dto.email(),studentresponsedto.email());

        verify(studentmapper,times(1)).toStudent(dto);
        verify(repository,times(1)).save(student);
        verify(studentmapper,times(1)).toStudentResposeDTO(savedstudent);



    }

    @Test
    public void should_return_all_students(){
        //Given
        List<Student> students= new ArrayList<>();
        Student student = new Student();
        student.setFirstName("Pranjal");
        student.setLastName("Srivastava");
        student.setEmail("pranjal@gmail.com");
        students.add(student);

        //Mock the calls
        when(repository.findAll()).thenReturn(students);
        when(studentmapper.toStudentResposeDTO(any(Student.class))).thenReturn(new StudentResposeDTO(
            "Pranjal","Srivastava","pranjal@gmail.com"
        ));

        List<StudentResposeDTO> responsedtos = studentservice.findAllStudents();

        assertEquals(students.size(),responsedtos.size());

        verify(repository,times(1)).findAll();
    }

    @Test
    public void should_find_student_by_id(){
        //Given
        Integer studentid =1;
        Student student = new Student();
        student.setFirstName("Pranjal");
        student.setLastName("Srivastava");
        student.setEmail("pranjal@gmail.com");

        when(repository.findById(studentid)).thenReturn(Optional.of(student));

        when(studentmapper.toStudentResposeDTO(student)).thenReturn(new StudentResposeDTO("Pranjal","Srivastava","pranjal@gmail.com"));

           StudentResposeDTO dto = studentservice.findStudentById(studentid);

        assertEquals(dto.firstName(),student.getFirstName());
        assertEquals(dto.lastName(),student.getLastName());
        assertEquals(dto.email(),student.getEmail());

        verify(repository,times(1)).findById(studentid);
    }   

    @Test
    public void should_find_student_by_name() {
        //Given
        String studentname = "Pranjal";
        List<Student> students= new ArrayList<>();
        Student student = new Student();
        student.setFirstName("Pranjal");
        student.setLastName("Srivastava");
        student.setEmail("pranjal@gmail.com");
        students.add(student);

        //Mock the calls
        when(repository.findAllByFirstNameContaining(studentname)).thenReturn(students);
        when(studentmapper.toStudentResposeDTO(any(Student.class))).thenReturn(new StudentResposeDTO(
            "Pranjal","Srivastava","pranjal@gmail.com"
        ));

        var responsedto = studentservice.findStudentByName(studentname);

        //then 
        assertEquals(students.size(),responsedto.size());
        verify(repository,times(1)).findAllByFirstNameContaining(studentname);
    
    
    }

    @Test
    public void should_delete() {
        //Given
        Integer id=1;
        

        doNothing().when(repository).deleteById(id);

        studentservice.delete(id);
        
        verify(repository,times(1)).deleteById(id);

        
    }

}
