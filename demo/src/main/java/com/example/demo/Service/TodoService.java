package com.example.demo.Service;

import com.example.demo.Repository.TodoRepository;
import com.example.demo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

   public Todo createTodo(Todo todo){
       return todoRepository.save(todo);
   }

   public Todo getTodoById( Long todoId){
       return todoRepository.findById(todoId).orElseThrow(()->new RuntimeException("Todo Not Found"));
   }

    public List<Todo> getTodos(){
        return todoRepository.findAll();
    }

    public Todo updateTodo(Todo todo){
       return todoRepository.save(todo);
    }

    public void deleteTodoById(Long id){
       todoRepository.delete(getTodoById(id));
    }

    public void deleteTodo(Todo todo){
       todoRepository.delete(todo);
    }

    public Page<Todo> getAllTodosPages(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return todoRepository.findAll(pageable);
    }
}
