package com.hospital.service;

import com.hospital.entity.Role;
import com.hospital.repository.RoleRepository;
import org.hibernate.mapping.List;
import org.springframework.stereotype.Service;

public class RoleService {
    package com.hospital.service;

import com.hospital.entity.Role;
import com.hospital.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class RoleService {

        private final RoleRepository roleRepository;

        public RoleService(RoleRepository roleRepository) {
            this.roleRepository = roleRepository;
        }

        public List<Role> getAllRoles() {
            return roleRepository.findAll();
        }

        public Role getRoleById(Long id) {
            return roleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Role not found"));
        }

        public Role saveRole(Role role) {
            return roleRepository.save(role);
        }

        public void deleteRole(Long id) {
            roleRepository.deleteById(id);
        }
    }
}
