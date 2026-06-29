package com.snpsu.StudentPortalCRUD;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

//REST API's
@Controller
public class StudentController {
    //This class object will help you to access all the CRUD methods
    private final StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }
    //All the html files are shown by String methods
    @GetMapping("/")//we are just fetching the data from db
    public String home(Model model){
        model.addAttribute("students",service.getAll());
        model.addAttribute("student",new Student());
        return "index";//We should have a file named index.html
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/";//Display the saved student on the home page
    }
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id,Model model){
        Student student= service.getById(id);
        model.addAttribute("student",student);
        return "edit";//This will open edit.html file
    }
    @PostMapping("/update")
    public String update(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/";//After updating go to homepage
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/";//After deleting redirect to the homepage
    }
}
