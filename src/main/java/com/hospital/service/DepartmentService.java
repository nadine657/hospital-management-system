package com.hospital.service;

import com.hospital.repository.Departimentrepository;
import org.springframework.stereotype.Service;

public class DepartmentService {
    package com.hospital.service;

import com.hospital.entity.Department;
import com.hospital.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class DepartmentService {

        private final Departimentrepository.DepartmentRepository departmentRepository;

        public DepartmentService(Departimentrepository.DepartmentRepository departmentRepository) {
            this.departmentRepository = departmentRepository;
        }

        public List<Department> getAllDepartments() {
            return departmentRepository.findAll();
        }

        public Department getDepartmentById(Long id) {
            return departmentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Department not found"));
        }

        public Department saveDepartment(Department department) {
            return departmentRepository.save(department);
        }

        public void deleteDepartment(Long id) {
            departmentRepository.deleteById(id);
        }
    }
}
