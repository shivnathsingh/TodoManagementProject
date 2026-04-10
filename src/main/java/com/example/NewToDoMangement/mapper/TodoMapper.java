package com.example.NewToDoMangement.mapper;

import com.example.NewToDoMangement.dto.TodoDto;
import com.example.NewToDoMangement.entity.Todo;

public class TodoMapper {

    public static TodoDto mapToTodoDto(Todo todo)
    {
        TodoDto todoDto=new TodoDto(
                todo.getId(),
                todo.getTask(),
                todo.getCompleted(),
                todo.getDescription()
        );
        return todoDto;
    }

    public static Todo mapToTodo(TodoDto todoDto)
    {
        Todo todo=new Todo();
        todo.setTask(todoDto.task());
        todo.setCompleted(todoDto.completed());
        todo.setDescription(todoDto.description());
        return todo;
    }
}
