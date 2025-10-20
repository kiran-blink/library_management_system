package com.LibraryManagementSystem.LMS.Repository;


import com.LibraryManagementSystem.LMS.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Admin findByUsername(String username);
}
