package com.alibu.alibu.school;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository  extends JpaRepository<School, Integer> {

    List<School> findAllByNameContaining(String p);

}
