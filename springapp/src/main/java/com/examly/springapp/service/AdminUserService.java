package com.examly.springapp.service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;
import com.examly.springapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminUserService {

    @Autowired
    private AdminUserRepository adminUserRepository;

    public AdminUser addAdmin(AdminUser adminUser) {
        return adminUserRepository.save(adminUser);
    }

    public List<AdminUser> getAllAdmins() {
        return adminUserRepository.findAll();
    }

    public AdminUser getAdminById(Long id) {
        return adminUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + id));
    }

    public AdminUser updateAdmin(Long id, AdminUser adminUser) {
        if (!adminUserRepository.existsById(id)) {
            throw new ResourceNotFoundException("Admin not found with id: " + id);
        }
        adminUser.setId(id);
        return adminUserRepository.save(adminUser);
    }
}
