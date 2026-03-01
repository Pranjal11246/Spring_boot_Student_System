package com.alibu.alibu.student;

import jakarta.validation.constraints.NotEmpty;

public record StudentDTo(

    @NotEmpty(message = "First name must not be empty")
    String firstName,

    @NotEmpty(message = "Last name must not be empty")
    String lastName,


    String email,

    
    Integer schoolId 
    
) {
    
}
