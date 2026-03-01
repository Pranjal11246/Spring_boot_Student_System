package com.alibu.alibu.school;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchoolService {
    private final SchoolMapper schoolmapper;
    private final SchoolRepository schoolrepository;

    public SchoolService(SchoolMapper schoolmapper, SchoolRepository schoolrepository) {
        this.schoolmapper = schoolmapper;
        this.schoolrepository = schoolrepository;
    }

    public SchoolDTO create(SchoolDTO schooldto){
            var school = schoolmapper.toSchool(schooldto);
            schoolrepository.save(school);
            return schooldto;
    }

    public List<SchoolDTO> findAll() {
        return schoolrepository.findAll().stream().map(this.schoolmapper::toschooldto).collect(Collectors.toList());

    }


    
}
