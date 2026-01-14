package com.example.demo.Controller;

import com.example.demo.Service.TodoService;
import com.example.demo.models.Todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todo")

public class TodoController {

    @Autowired
    private TodoService todoService;

    

    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable long id){
        try {
            Todo todo = todoService.getTodoById(id);
            return new ResponseEntity<>(todo, HttpStatus.OK);
        } catch (RuntimeException exception) {
            //log.info("Error");
            //log.warn("");
            //log.error("",exception);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    ResponseEntity<List<Todo>> getTodos(){
        return new ResponseEntity<>(todoService.getTodos(), HttpStatus.OK);
    }


    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodosPaged(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(todoService.getAllTodosPages(page,size),HttpStatus.OK);
    }

    @PostMapping("/create")
    ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        Todo createdTodo = todoService.createTodo(todo);
        System.out.println(todo);
        return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);
    }


    @PutMapping
    ResponseEntity<Todo> updateTodoById(@RequestBody Todo todo){ return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK); }

    @DeleteMapping("/{id}")
    void deleteTodoById(@PathVariable long id){ todoService.deleteTodoById(id); }
}
