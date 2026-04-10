package com.example.NewToDoMangement.controller;

import com.example.NewToDoMangement.Service.TodoService;
import com.example.NewToDoMangement.dto.TodoDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.beans.Encoder;
import java.util.List;

import static org.springframework.security.authorization.AuthorityReactiveAuthorizationManager.hasRole;

@RestController
@RequestMapping("todo")
public class TodoController {

    TodoService todoService;


    public TodoController(TodoService todoService) {
        this.todoService = todoService;

    }

    //  Todo task addition
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/addtion")
    public ResponseEntity<TodoDto> addTask(@RequestBody TodoDto todoDto, HttpServletRequest request)
    {
        String correlationId=request.getHeader("X-Correlation-Id");
        HttpHeaders headers=new HttpHeaders();
        headers.add("Message ","Todo task added successfully");
        headers.add("Response Code",""+HttpStatus.CREATED);
        headers.add("CorrelationId",correlationId);
        return new ResponseEntity<>(todoService.addTodoTask(todoDto),headers, HttpStatus.CREATED);
    }

    @GetMapping("gettask/{Id}")
    public ResponseEntity<TodoDto> getTodo(@PathVariable Long Id)
    {
        return ResponseEntity.ok(todoService.getTodoTask(Id));
    }


    @PreAuthorize("permitAll()")
    @GetMapping("getalltask")
   public ResponseEntity<List<TodoDto>> getAllTask()
   {
//       System.out.println("user "+authentication.getName());
//       System.out.println("pass "+authentication.getCredentials());
//       System.out.println("pass eny "+ (authentication.getCredentials()));
       return ResponseEntity.ok(todoService.getAllTodoTask());
   }
   @PreAuthorize("hasRole('ADMIN')")
   @PutMapping("update/{Id}")
   public ResponseEntity<TodoDto> updateTask(@PathVariable Long Id, @RequestBody TodoDto todoDto)
   {
       return new ResponseEntity<>(todoService.updateTodo(Id,todoDto),HttpStatus.OK);
   }

   @PreAuthorize("hasRole('ADMIN')")
   @DeleteMapping("delete/{Id}")
   public ResponseEntity<TodoDto> deleteTask(@PathVariable Long Id)
   {
       return ResponseEntity.ok(todoService.deleteTodo(Id));
   }
   @PreAuthorize("hasAnyRole('ADMIN','USER')")
   @PatchMapping("complete/{Id}")
   public ResponseEntity<TodoDto> complete(@PathVariable Long Id)
   {
       return ResponseEntity.ok(todoService.completeTodo(Id));
   }
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
   @PatchMapping("incomplete/{Id}")
    public ResponseEntity<TodoDto> inComplete(@PathVariable Long Id)
   {
       return ResponseEntity.ok(todoService.inCompleteTodo(Id));
   }

//  ============================== filter method ===================

    @PostMapping("filter")
   public  ResponseEntity<List<TodoDto>> filterByAllField(@RequestBody TodoDto todoDto)
   {
       return new ResponseEntity<>(todoService.filter(todoDto),HttpStatus.OK);
   }

}
