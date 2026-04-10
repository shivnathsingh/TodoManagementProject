package com.example.NewToDoMangement.Service;

import com.example.NewToDoMangement.dto.TodoDto;

import java.util.List;

public interface TodoService {

     TodoDto addTodoTask(TodoDto todoDto);
     TodoDto getTodoTask(Long Id);
     List<TodoDto> getAllTodoTask();
     TodoDto updateTodo(Long Id, TodoDto todoDto);
     TodoDto completeTodo(Long Id);
     TodoDto deleteTodo(Long Id);
     TodoDto inCompleteTodo(Long Id);
     List<TodoDto> filter(TodoDto todoDto);
}
