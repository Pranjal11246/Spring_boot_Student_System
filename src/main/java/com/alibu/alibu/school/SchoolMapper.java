package com.alibu.alibu.school;

import org.springframework.stereotype.Service;

@Service
public class SchoolMapper {


     public School toSchool(SchoolDTO dto){
            var school = new School();
            school.setName(dto.name());
            return school;
        }
        public SchoolDTO toschooldto(School school){
            var schooldto = new SchoolDTO(
                school.getName()
            );
            return schooldto;
        }
    
}
