package com.librarymanagement.backend.Repository;

import com.librarymanagement.backend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
}
