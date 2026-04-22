package com.learning.projects.lovable_clone.controller;

import com.learning.projects.lovable_clone.dto.project.ProjectRequest;
import com.learning.projects.lovable_clone.dto.project.ProjectResponse;
import com.learning.projects.lovable_clone.dto.project.ProjectSummaryResponse;
import com.learning.projects.lovable_clone.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


// @RequiredArgsConstructor Generates constructor for only required fields
//i.e. final + @NonNull fields
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public ResponseEntity<List<ProjectSummaryResponse>> getProjectList(){
        Long userId = 1L; //temp hardcoded
        return ResponseEntity.ok(projectService.getProjectList(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
        Long userId = 1L;
        return ResponseEntity.ok(projectService.getProjectById(id, userId));
    }

   @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@RequestBody ProjectRequest request){
        Long userId = 1L;
       return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request, userId));
   }

   @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id ,@RequestBody ProjectRequest request){
        Long userId = 1L;
        return ResponseEntity.ok(projectService.updateProject(id, request, userId));
   }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        Long userId = 1L;
        projectService.softDelete(id, userId);
        return ResponseEntity.noContent().build();
   }
}










