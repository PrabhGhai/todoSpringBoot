package com.TodoApp.Todo.service;

import com.TodoApp.Todo.entity.Todo;
import com.TodoApp.Todo.repository.TodoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor  //it creates constructors just for final variables
public class TodoService {
    private final TodoRepository todoRepository;

    //post
    public Todo postTodo(Todo todo)
    {
        return todoRepository.save(todo);
    }

    //get
    public List<Todo> getAllTodo()
    {
        return todoRepository.findAll();
    }

    //delete
    public void deleteTodo(Long id)
    {
        if(!todoRepository.existsById(id))
        {
            throw new EntityNotFoundException("Todo with this Id does not exist");
        }
        todoRepository.deleteById(id);
    }

    //finById
    public Todo findTodo(Long id)
    {
        Optional<Todo> existingTodo = todoRepository.findById(id); //to avoid NULL pointer exception
        if(existingTodo.isPresent())
        {
            return existingTodo.get();
        }else{
            throw new EntityNotFoundException("Todo with this Id does not exist");
        }
    }

    //update By Id
    public Todo updateById(Long id , Todo todo){
     Optional<Todo> existingTodo = todoRepository.findById(id);
     if(existingTodo.isPresent())
     {
         Todo getExistingTodo =  existingTodo.get(); //works only with isPresent() method
         if(todo.getTitle() != null) getExistingTodo.setTitle(todo.getTitle());
         if(todo.getDescription() != null) getExistingTodo.setDescription(todo.getDescription());
         return todoRepository.save(getExistingTodo);

     }else{
         throw new EntityNotFoundException("Todo with this Id does not exist");
     }
    }
}
