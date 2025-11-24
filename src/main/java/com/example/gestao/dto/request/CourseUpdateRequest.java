package com.example.gestao.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseUpdateRequest {

    @NotNull
    private String name;

    private String description;

    @NotNull
    private String category;
}
