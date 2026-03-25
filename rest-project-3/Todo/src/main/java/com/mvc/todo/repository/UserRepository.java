package com.mvc.todo.repository;

import com.mvc.todo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository  extends JpaRepository<User,Long> {

    @Query("Select count(u) from User u JOIN u.authorityList a where a.authority= 'ROLE_ADMIN'")
    long countAdminUsers();

    Optional<User> findByMail(String mail);
}
