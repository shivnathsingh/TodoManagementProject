package com.example.NewToDoMangement.Service.ServiceImpl;

import com.example.NewToDoMangement.Repository.TodoRepository;
import com.example.NewToDoMangement.Service.TodoService;
import com.example.NewToDoMangement.dto.TodoDto;
import com.example.NewToDoMangement.entity.Todo;
import com.example.NewToDoMangement.exception.ResourceNotFound;
import com.example.NewToDoMangement.mapper.TodoMapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoServiceImpl implements TodoService {

    TodoRepository todoRepository;
    ModelMapper modelMapper;

    public TodoServiceImpl(TodoRepository todoRepository, ModelMapper modelMapper) {
        this.todoRepository = todoRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public TodoDto addTodoTask(TodoDto todoDto) {

        /*
        System.out.println(" todoDto "+todoDto.task()+" "+todoDto.description()+" "+todoDto.completed());
        Todo todo=modelMapper.map(todoDto,Todo.class);
        System.out.println(" converted todo "+todo.getTask()+" "+todo.getDescription()+" "+todo.getCompleted());
        Todo todo1=todoRepository.save(todo);
        System.out.println(" saved todo "+todo1.getTask()+" "+todo1.getDescription()+" "+todo1.getCompleted());

        TodoDto converted=modelMapper.map(todo1, TodoDto.class);
        System.out.println(" last todoDto "+converted.task()+" "+converted.description()+" "+converted.completed());

        return converted;
        */
        return TodoMapper.mapToTodoDto(todoRepository.save(TodoMapper.mapToTodo(todoDto)));


    }

    @Override
    public TodoDto getTodoTask( Long Id) {
        return TodoMapper.mapToTodoDto(todoRepository.findById(Id).orElseThrow(()-> new ResourceNotFound("Record does not exist to fetch with Id "+Id)));

    }

    @Override
    public List<TodoDto> getAllTodoTask() {

        List<Todo> todoList = todoRepository.findAll();
        List<TodoDto> todoDtos=todoList.stream().map(TodoMapper::mapToTodoDto).collect(Collectors.toList());

        return todoDtos;
    }

    @Override
    public TodoDto updateTodo(Long Id, TodoDto todoDto) {

        Todo todo=todoRepository.findById(Id).orElseThrow(()-> new ResourceNotFound(" record to be updated does not exist with Id "+Id));
        todo.setDescription(todoDto.description());
        todo.setTask(todoDto.task());
        todo.setCompleted(todoDto.completed());
        return TodoMapper.mapToTodoDto(todoRepository.save(todo));
    }

    @Override
    public TodoDto completeTodo(Long Id) {
        Todo todo=todoRepository.findById(Id).orElseThrow(()-> new ResourceNotFound(" task to be completed does not exist with Id "+Id));
        todo.setCompleted(true);
        return TodoMapper.mapToTodoDto(todoRepository.save(todo));
    }

    @Override
    public TodoDto deleteTodo(Long Id) {

        Todo todo=todoRepository.findById(Id).orElseThrow(()->new ResourceNotFound("Id to be deleted does not exist"));
        todoRepository.deleteById(Id);
        return TodoMapper.mapToTodoDto(todo);
    }

    @Override
    public TodoDto inCompleteTodo(Long Id) {
        Todo todo=todoRepository.findById(Id).orElseThrow(()-> new ResourceNotFound(" task to be inCompleted does not exist with Id "+Id));
        todo.setCompleted(false);
        return TodoMapper.mapToTodoDto(todoRepository.save(todo));
    }

    @Override
    public List<TodoDto> filter(TodoDto todoDto) {
        Long Id=todoDto.Id();
        String task=todoDto.task();
        Boolean completed=todoDto.completed();
        String description=todoDto.description();
        System.out.println("Id "+Id+" task "+task+" completed "+completed+" description "+description);
        List<Todo> todoList;
        if(Id!=null)
        {
            Todo todo=todoRepository.findById(Id).orElseThrow(()->new ResourceNotFound("Id not found "));
            TodoDto todoDto1=TodoMapper.mapToTodoDto(todo);
            return List.of(todoDto1);
        }else if(task!=null && !task.isBlank())
        {
            todoList=todoRepository.findByTask(task);
        }else if(description!=null && !description.isBlank())
        {
            todoList=todoRepository.findByDescription(description);
        }
        else
        {
            throw new ResourceNotFound("Please provide Valid Input");
        }
        List<TodoDto> todoDtos=todoList.stream().map(TodoMapper::mapToTodoDto).collect(Collectors.toUnmodifiableList());
        return todoDtos;

    }
}
