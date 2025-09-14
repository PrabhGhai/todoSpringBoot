package com.TodoApp.Todo.controller;

import com.TodoApp.Todo.entity.Todo;
import com.TodoApp.Todo.service.TodoService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController             //short Hand of @Controller & ResponseBody Annotations
@RequestMapping("/api")
@RequiredArgsConstructor     // provide the Constructor of Final variables
@CrossOrigin("*")   //CORS policy
public class TodoController {
    private final TodoService todoService;

    @PostMapping("/addTodo")
    public ResponseEntity<Map<String, Object>> postTodo(@RequestBody Todo todo) {
        Todo savedTodo = todoService.postTodo(todo);
        Map<String, Object> map = new HashMap<>();
        map.put("success", true);
        map.put("message", "Todo Created");
        return ResponseEntity.status(HttpStatus.CREATED).body(map);
    }

    @GetMapping("/getAllTodos")
    public ResponseEntity<Map<String,Object>> getAllTodos()
    {
        List<Todo> data = todoService.getAllTodo();
        Map<String,Object> map = new HashMap<>();
        map.put("success", true);
        map.put("data", data);
        return ResponseEntity.status(HttpStatus.OK).body(map);
    }

    @DeleteMapping("/deleteTodo/{id}")
    public ResponseEntity<Map<String,Object>> deleteTodo(@PathVariable("id") Long id)
    {
        Map<String,Object> map = new HashMap<>();
        try{
            todoService.deleteTodo(id);
            map.put("success", true);
            map.put("message", "Todo Deleted");
            return ResponseEntity.status(HttpStatus.OK).body(map);
        }catch (Exception e){
            map.put("success", false);
            map.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }

    }

    @GetMapping("/findTodo/{id}")
    public ResponseEntity<Map<String, Object>> findTodo(@PathVariable("id") Long id)
    {
          Map<String, Object> map = new HashMap<>();
          try{
              Todo data = todoService.findTodo(id);
              map.put("success", true);
              map.put("data", data);
              return ResponseEntity.status(HttpStatus.OK).body(map);

          }catch (Exception e){
              map.put("success", false);
              map.put("message", e.getMessage());
              return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
          }

    }

    @PutMapping("/updateTodo/{id}")
    public ResponseEntity<Map<String, Object>> updateTodo (@PathVariable("id") Long id, @RequestBody Todo todo)
    {
        Map<String, Object> map = new HashMap<>();
         try{
             if(todo.getTitle() != null || todo.getDescription() != null){
                 Todo updatedTodo = todoService.updateById(id, todo);
                 map.put("success", true);
                 map.put("message", "Todo updated successfully");
                 map.put("data", updatedTodo);

                 return ResponseEntity.status(HttpStatus.OK).body(map);
             }else{
                 throw new EntityNotFoundException("Provide at least title or description ");
             }
         }catch (Exception e){
             map.put("success", false);
             map.put("message", e.getMessage());
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
         }
    }

}
