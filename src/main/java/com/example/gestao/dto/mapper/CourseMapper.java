package com.example.gestao.dto.mapper;

import com.example.gestao.dto.request.CourseCreateRequest;
import com.example.gestao.dto.response.CourseResponse;
import com.example.gestao.entity.Course;

public class CourseMapper {

    public static Course toEntity(CourseCreateRequest dto){
        Course course = new Course();
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setCategory(Course.Category.valueOf(dto.getCategory().toUpperCase()));
        course.setActive(Course.Active.valueOf(dto.getActive().toUpperCase()));
        return course;
    }

    public static CourseResponse toDto(Course course){
        return new CourseResponse(
                course.getId(),
                course.getName(),
                course.getDescription(),
                course.getCategory().name(),
                course.getCreatedAt(),
                course.getActive().name()
        );
    }
}
