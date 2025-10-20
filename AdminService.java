package com.LibraryManagementSystem.LMS.Service;


import com.LibraryManagementSystem.LMS.Entity.Admin;
import com.LibraryManagementSystem.LMS.Repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    private final AdminRepository adminRepo;

    public AdminService(AdminRepository adminRepo) {
        this.adminRepo = adminRepo;
    }

    public Admin register(Admin admin) {
        return adminRepo.save(admin);
    }

    public String login(Admin admin) {
        Admin existing = adminRepo.findByUsername(admin.getUsername());
        if (existing != null && existing.getPassword().equals(admin.getPassword())) {
            return "Login successful!";
        }
        return "Invalid username or password!";
    }
}
