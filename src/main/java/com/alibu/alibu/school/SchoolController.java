package com.alibu.alibu.school;

import java.util.*;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SchoolController {
    
    private final SchoolService schoolservice;


    public SchoolController(SchoolService schoolservice) {
        this.schoolservice = schoolservice;
    }

    @PostMapping("/schools")
        public SchoolDTO create(
            @RequestBody SchoolDTO schooldto
        ){
            return this.schoolservice.create(schooldto);


        }
       

         @GetMapping("/schools")
        public List<SchoolDTO> findAll(){
            return this.schoolservice.findAll();
        }
    
    
}
