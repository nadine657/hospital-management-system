package com.hospital.controller;

import com.hospital.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

public class DepartmentController {
    package com.hospital.controller;

import com.hospital.entity.Department;
import com.hospital.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/departments")
    public class DepartmentController {

        private final DepartmentService departmentService;

        public DepartmentController(DepartmentService departmentService) {
            this.departmentService = departmentService;
        }

        @GetMapping
        public List<Department> getAllDepartments() {
            return departmentService.getAllDepartments();
        }

        @GetMapping("/{id}")
        public Department getDepartmentById(@PathVariable Long id) {
            return departmentService.getDepartmentById(id);
        }

        @PostMapping
        public Department createDepartment(@RequestBody Department department) {
            return departmentService.saveDepartment(department);
        }

        @DeleteMapping("/{id}")
        public void deleteDepartment(@PathVariable Long id) {
            departmentService.deleteDepartment(id);
        }
    }
}
