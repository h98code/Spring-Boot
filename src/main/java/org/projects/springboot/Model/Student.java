package org.projects.springboot.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.projects.springboot.Controller.StudentController;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@Scope("prototype")
public class Student {
    private String firstName;
    private String lastName;
    private int age;

    Student(){
        System.out.println("Student bean created : " + this.hashCode());
    }
}
