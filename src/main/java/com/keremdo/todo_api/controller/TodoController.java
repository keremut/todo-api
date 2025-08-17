package com.keremdo.todo_api.controller;

import com.keremdo.todo_api.model.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.keremdo.todo_api.service.TodoService;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoService _todoService;

    @Autowired
    public TodoController(TodoService todoService)
    {
        this._todoService = todoService;
    }

    // GET /todos → Tüm todo’ları listele
    @GetMapping
    public List<Todo> GetAllTodos()
    {
        return _todoService.getAllTodos();
    }

    // GET /todos/{id} → Belirli todo
    @GetMapping("/{id}")
    public Todo GetByIdTOdo(@PathVariable Long id)
    {
        return  _todoService.getTodoById(id)
                .orElseThrow(() -> new RuntimeException("Todo bulunamadı"));
    }

    // POST /todos → Yeni todo ekle
    @PostMapping
    public Todo CreateTodo(@RequestBody Todo model)
    {
        return _todoService.createTodo(model);
    }

    // PUT /todos/{id} → Todo güncelle
    @PutMapping("/{id}")
    public Todo UpdateTodo(@PathVariable Long id,@RequestBody Todo model)
    {
        return _todoService.updateTodo(id,model);
    }

    // DELETE /todos/{id} → Todo sil
    @DeleteMapping("/{id}")
    public void DeleteTodo(@PathVariable Long id)
    {
        _todoService.deleteTodo(id);
    }
}
