package com.mvc.todo.service.todo;

import com.mvc.todo.entity.Todo;
import com.mvc.todo.entity.User;
import com.mvc.todo.repository.TodoRepository;
import com.mvc.todo.request.TodoRequest;
import com.mvc.todo.response.TodoResponse;
import com.mvc.todo.util.AuthenticatedUser;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService{
    private  final TodoRepository todoRepository;
    private final AuthenticatedUser authenticatedUser;

    public TodoServiceImpl(TodoRepository todoRepository, AuthenticatedUser authenticatedUser) {
        this.todoRepository = todoRepository;
        this.authenticatedUser = authenticatedUser;
    }


    @Override
    public List<TodoResponse> getAllTodos() {
        User user=authenticatedUser.getAuthenticatedUser();
        return todoRepository.findByOwner(user).stream().map(todo->new TodoResponse(todo)).toList();
    }

    @Override
    public TodoResponse createTodo(TodoRequest todoRequest) {
        User user=authenticatedUser.getAuthenticatedUser();
        Todo todo=new Todo(todoRequest.getTitle(),
                todoRequest.getDescription(),
                todoRequest.getPriority(),
                false,
                user);
        Todo saved=todoRepository.save(todo);
        return new TodoResponse(saved);
    }

    @Override
    @Transactional
    public TodoResponse toggleTodoCompletion(long id) {
        User user=authenticatedUser.getAuthenticatedUser();
        Todo todo=todoRepository.findByIdAndOwner(id,user).orElse(null);
        if(todo==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Todo not found for :"+id);
        }
        todo.setComplete(!todo.isComplete());
        Todo saved=todoRepository.save(todo);
        return new TodoResponse(saved);
    }

    @Override
    @Transactional
    public void deleteTodo(long id) {
        User user=authenticatedUser.getAuthenticatedUser();
        Todo todo=todoRepository.findByIdAndOwner(id,user).orElse(null);
        if(todo==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Todo not found for :"+id);
        }
        todoRepository.delete(todo);
    }
}
