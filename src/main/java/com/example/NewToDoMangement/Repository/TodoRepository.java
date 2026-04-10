package com.example.NewToDoMangement.Repository;

import com.example.NewToDoMangement.dto.TodoDto;
import com.example.NewToDoMangement.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo,Long> {
//    List<Todo> findByTaskAndDescription(TodoDto todoDto);

    List<Todo> findByTask(String task);

    List<Todo> findByDescription(String description);
}
