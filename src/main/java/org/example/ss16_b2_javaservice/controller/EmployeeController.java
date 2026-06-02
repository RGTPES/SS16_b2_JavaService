package org.example.ss16_b2_javaservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Map<String, Object>> getEmployees() {
        return List.of(
                Map.of("id", 1, "name", "Nguyen Van A", "department", "HR"),
                Map.of("id", 2, "name", "Tran Thi B", "department", "Finance"),
                Map.of("id", 3, "name", "Le Van C", "department", "IT")
        );
    }
}
