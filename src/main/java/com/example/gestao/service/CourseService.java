package com.example.gestao.service;

import com.example.gestao.dto.request.CourseStatusRequest;
import com.example.gestao.dto.request.CourseUpdateRequest;
import com.example.gestao.entity.Course;
import com.example.gestao.repository.CourseRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    @Transactional
    public Course save(Course course){
        return courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public Course getById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curso com id: " + id + " não encontrado."));
    }

    @Transactional(readOnly = true)
    public Page<Course> findAll(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    @Transactional
    public void deactivateCourse(Long id, @Valid CourseStatusRequest statusDto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curso com id: " + id + " não encontrado."));

        if ("INACTIVE".equalsIgnoreCase(statusDto.getActive())) {
            course.setActive(Course.Active.INACTIVE);
        } else {
            course.setActive(Course.Active.ACTIVE);
        }

        courseRepository.save(course);
    }

    @Transactional
    public void updateCourse(Long id, @Valid CourseUpdateRequest updateDto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product with ID " + id + " not found."));

        course.setName(updateDto.getName());
        course.setDescription(updateDto.getDescription());
        course.setCategory(Course.Category.valueOf(updateDto.getCategory().toUpperCase()));

        courseRepository.save(course);
    }

    @Transactional
    public void deleteById(Long id) {
        if(!courseRepository.existsById(id)){
            throw new EntityNotFoundException("Course with id: " + id + " not found.");
        }
        courseRepository.deleteById(id);
    }
}
