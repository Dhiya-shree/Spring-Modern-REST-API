package com.mvc.todo.controller;

import com.mvc.todo.request.TodoRequest;
import com.mvc.todo.response.TodoResponse;
import com.mvc.todo.service.todo.TodoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.ManyToOne;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@Tag(name="Todo related operation")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @Operation(summary = " Get all todo of logged in user ")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public List<TodoResponse> getAllTodo(){
        return service.getAllTodos();
    }

    @PostMapping()
    @Operation(summary = " Create new todo for logged in user ")
    @ResponseStatus(HttpStatus.OK)
    public TodoResponse createTodo(@RequestBody @Valid TodoRequest todoRequest){
       return service.createTodo(todoRequest);
    }

    @PutMapping("/{id}")
    @Operation(summary = " Toggle the todo if logged user is owner ")
    @ResponseStatus(HttpStatus.OK)
    public TodoResponse toggleTodoDone(@PathVariable @Min(1) Long id){
        return service.toggleTodoCompletion(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = " Delete mentioned id if logged user is owner ")
    @ResponseStatus(HttpStatus.OK)
    public void deleteTodo(@PathVariable @Min(1) Long id){
        service.deleteTodo(id);
    }
}
