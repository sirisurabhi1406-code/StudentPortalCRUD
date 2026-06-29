package com.snpsu.StudentPortalCRUD;

import org.springframework.stereotype.Service;

import java.util.List;

@Service//Mandatory
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){
        this.repo=repo;
    }
    //Similar command like "SELECT*FROM STUDENT"
    public List<Student> getAll(){
        return repo.findAll();
    }
    //Fetch a Student by his/her ID
    public Student getById(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student Not Found!"));
    }
    //This method will save a student into the database
    public void save(Student student){
        repo.save(student);
    }
    //This method will delete a Student from the database
    public void delete(Long id){
        repo.deleteById(id);
    }
}
