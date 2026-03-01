package com.alibu.alibu.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentMapperTest {


    private StudentMapper mapper;
    

    @BeforeEach
    void setup(){
        mapper = new StudentMapper();
    }

    @Test
    public void shouldMapstudentDToToStudent() {
        StudentDTo dto = new StudentDTo("Pranjal","Srivastava","email@gmail.com",1);
        

        Student student = mapper.toStudent(dto);

        assertEquals(dto.firstName(),student.getFirstName()); 
        assertEquals(dto.lastName(),student.getLastName()); 
        assertEquals(dto.email(),student.getEmail()); 
         assertNotNull(student.getSchool()); 
         assertEquals(dto.schoolId(),student.getSchool().getId());
        } 
       
        @Test
        public void should_throw_a_null_pointer_exception_when_studentdto_is_null() {
            var msg= assertThrows(NullPointerException.class, () -> mapper.toStudent(null));
            assertEquals("StudentDTo cannot be null", msg.getMessage());
        }
        @Test
        public void shouldMapStudentToStudentResposeDTo() {
            // Given a student object
            Student student = new Student();
            student.setFirstName("Pranjal");
            student.setLastName("Srivastava");
            student.setEmail("pranjal@gmail.com");
               
            //When we map it to StudentResposeDTO
            StudentResposeDTO dto = mapper.toStudentResposeDTO(student);

            //Then the fields should be correctly mapped
            Assertions.assertEquals(student.getFirstName(),dto.firstName());
            Assertions.assertEquals(student.getLastName(),dto.lastName());
            Assertions.assertEquals(student.getEmail(),dto.email());
            
        }
        
        
        
      }


//     @BeforeAll
//     static void beforeAll(){ // always static only
// System.out.println("before all method");
//     }

//     @AfterAll
//     static void afterAll(){ // always static only System.out.println("after all method"); 
//         System.out.println("after all method");    
// }

//     @BeforeEach
//     void setUp(){
//                 System.out.println("before each method");

//     }

//     @AfterEach
// void tearDown(){ 
//     System.out.println("after each method"); 
// }


//     @Test
//     public void testMehtod1() { // always public void only
//         System.out.println("my first test method");
//     }

//     @Test
//     public void testMehtod2() { // always public void only
//         System.out.println("my second test method");
//     }

