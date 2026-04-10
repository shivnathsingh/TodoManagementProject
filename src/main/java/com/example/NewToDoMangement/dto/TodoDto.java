package com.example.NewToDoMangement.dto;

public record TodoDto(Long Id,
                      String task,
                      Boolean completed,
                      String description) {


}
