package com.mvc.todo.repository;

import com.mvc.todo.entity.Todo;
import com.mvc.todo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TodoRepository extends JpaRepository<Todo,Long> {
    List<Todo> findByOwner(User owner);

    Optional<Todo> findByIdAndOwner(long id,User user);
}
