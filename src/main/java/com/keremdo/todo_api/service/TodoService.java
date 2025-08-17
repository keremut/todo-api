package com.keremdo.todo_api.service;

import org.springframework.stereotype.Service;
import com.keremdo.todo_api.repository.TodoRepository;
import com.keremdo.todo_api.model.Todo;
import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private final TodoRepository _todoRepo;

    public TodoService (TodoRepository todoRepository)
    {
        this._todoRepo = todoRepository;
    }

    public List<Todo> getAllTodos()
    {
        return _todoRepo.findAll();
    }

    public Optional<Todo> getTodoById(Long id)
    {
        return _todoRepo.findById(id);
    }

    public  Todo createTodo(Todo model)
    {
        return _todoRepo.save(model);
    }

    public Todo updateTodo(Long id, Todo UpdatedTodo)
    {
        return _todoRepo.findById(id)
                .map(todo -> {
                    todo.setTitle(UpdatedTodo.getTitle());
                    todo.setCompleted(UpdatedTodo.isCompleted());
                    return _todoRepo.save(todo);
                }).orElse(null);

    }

    public void deleteTodo(Long id) {
        _todoRepo.deleteById(id);
    }
}
