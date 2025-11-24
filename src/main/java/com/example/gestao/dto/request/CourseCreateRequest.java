package com.example.gestao.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseCreateRequest {

    @NotBlank @Size(min = 3, max = 255)
    private String name;

    @NotBlank @Size(min = 3, max = 255)
    private String description;

    @NotBlank
    private String category;

    @NotBlank
    private String active;
}
