package org.example.controller;

import org.example.service.StudentServiceV1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    StudentServiceV1 serviceV1 = new StudentServiceV1();

    @GetMapping("/get-student")
    public String getStudent() {
        return "asd";
    }

    @GetMapping
    public String getName() {
        return serviceV1.getName();
    }

    @GetMapping("/version")
    public String getVersion() {
        return serviceV1.getVersion();
    }
}
