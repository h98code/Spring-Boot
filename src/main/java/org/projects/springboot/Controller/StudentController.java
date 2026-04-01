package org.projects.springboot.Controller;

import org.projects.springboot.Model.Student;
import org.projects.springboot.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope("prototype")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private Student student;

    StudentController(){
        System.out.println("studentController constructor");
    }

    @GetMapping("/student")
    public void getStudent(){
        System.out.println("student hash code from controller : " +  student.hashCode());
        System.out.println("student Service hash code from controller : " +  studentService.getStudent().hashCode());
    }
}
