package com.snpsu.StudentPortalCRUD;

import org.springframework.data.jpa.repository.JpaRepository;
//Jpa helps to connect to the database & perform operations
//It helps with lots of built-in methods that are used for CRUD Operations
//We don't need to write SQL Statements->They are Predefined in JPA
//JPA->Java Persistence API
public interface StudentRepository extends JpaRepository<Student, Long> {

}
