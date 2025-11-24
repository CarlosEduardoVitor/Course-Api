package com.example.gestao.controller;

import com.example.gestao.dto.mapper.CourseMapper;
import com.example.gestao.dto.request.CourseCreateRequest;
import com.example.gestao.dto.request.CourseStatusRequest;
import com.example.gestao.dto.request.CourseUpdateRequest;
import com.example.gestao.dto.response.CourseResponse;
import com.example.gestao.entity.Course;
import com.example.gestao.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@RequestBody @Valid CourseCreateRequest courseDto){
        log.info("Criando curso: {}", courseDto);

        Course course = courseService.save(CourseMapper.toEntity(courseDto));

        log.info("Curso criado com sucesso: {}", course.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(CourseMapper.toDto(course));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getById(@PathVariable Long id) {
        log.debug("Buscando curso por id: {}", id);

        Course course = courseService.getById(id);
        return ResponseEntity.ok(CourseMapper.toDto(course));
    }

    @GetMapping
    public ResponseEntity<Page<CourseResponse>> listCourse(Pageable pageable) {
        log.debug("Listando cursos pagina={} size={}", pageable.getPageNumber(), pageable.getPageSize());

        Page<Course> courses = courseService.findAll(pageable);
        return ResponseEntity.ok(courses.map(CourseMapper::toDto));

    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateCourse(@PathVariable Long id, @RequestBody @Valid CourseStatusRequest statusDto) {
        log.info("Desativando curso: {}", id);

        courseService.deactivateCourse(id, statusDto);
        return ResponseEntity.noContent().build();

    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateCourse(@PathVariable Long id, @RequestBody @Valid CourseUpdateRequest updateDto) {
        log.info("Atualizando curso: {}", id);

        courseService.updateCourse(id, updateDto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        log.info("Deletando curso: {}", id);

        courseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
