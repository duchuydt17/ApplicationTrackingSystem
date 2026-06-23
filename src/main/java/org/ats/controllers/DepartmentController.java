package org.ats.controllers;

import lombok.RequiredArgsConstructor;
import org.ats.entities.Department;
import org.ats.services.DepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @GetMapping
    public String getDepartment() {
        List<Department> departmentList = departmentService.getDepartment();
        return "departments/department_list";
    }
}
