package com.telu.SpringsecEx;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfAuthenticationStrategy;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Studentcontroller {

    private List<Student> students = new ArrayList<Student>(List.of
            (new Student(1,"rithik",60),
            new Student(2,"vikas",65)));

    @GetMapping("/students")
    public List<Student> getstudents(){
        return students;
    }


    @GetMapping("csrf-token")
    public CsrfToken getToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/students")
    public Student addstudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
}
