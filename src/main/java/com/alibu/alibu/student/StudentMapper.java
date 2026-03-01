package com.alibu.alibu.student;

import org.springframework.stereotype.Service;

import com.alibu.alibu.school.School;

@Service
public class StudentMapper {

        public Student toStudent(StudentDTo dto) {

            if(dto==null){
                throw new NullPointerException("StudentDTo cannot be null");
            }
            var student = new Student();
            student.setFirstName(dto.firstName());
            student.setLastName(dto.lastName());
            student.setEmail(dto.email());
            var school = new School();
            school.setId(dto.schoolId());
            student.setSchool(school);
            return student;

        }

        public StudentResposeDTO toStudentResposeDTO(Student student)
    {
        return new StudentResposeDTO(
            student.getFirstName(),
            student.getLastName(),
            student.getEmail()
        );
        
    }
}
