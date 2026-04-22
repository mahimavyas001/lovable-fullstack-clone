package com.learning.projects.lovable_clone.service;

import com.learning.projects.lovable_clone.dto.project.ProjectRequest;
import com.learning.projects.lovable_clone.dto.project.ProjectResponse;
import com.learning.projects.lovable_clone.dto.project.ProjectSummaryResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProjectService {

    List<ProjectSummaryResponse> getProjectList(Long userId);

    ProjectResponse getProjectById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest request, Long userId);

    ProjectResponse updateProject(Long id, ProjectRequest request, Long userId);

    void softDelete(Long id, Long userId);
}
