package org.projects.springboot.Service;

import lombok.Getter;
import org.projects.springboot.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Getter
@Service
@Scope("prototype")
public class StudentService {

    @Autowired
    private Student student;

    StudentService(){
        System.out.println("studentService constructor");
    }
}
