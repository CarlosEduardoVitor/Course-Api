package com.example.gestao.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseStatusRequest {
    @NotNull(message = "O campo active é obrigatório.")
    private String active;
}
