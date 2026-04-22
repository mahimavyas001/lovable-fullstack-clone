package com.learning.projects.lovable_clone.controller;

import com.learning.projects.lovable_clone.dto.project.FileContentResponse;
import com.learning.projects.lovable_clone.dto.project.FileNode;
import com.learning.projects.lovable_clone.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/files")
public class FileController {

    private final FileService fileService;

    @GetMapping
    public ResponseEntity<List<FileNode>> getFileTree(@PathVariable Long projectId){
        Long userId = 1L;
        return ResponseEntity.ok(fileService.getFileTree(projectId, userId));
    }


    //This method is named getFileContent in anuj's code

    //If u remove the * before path, then the slashes would be considered as the part of url only
    @GetMapping("/{*path}") //so tht we can extract path after slash - /src/components/App.tsx
    public  ResponseEntity<FileContentResponse> downLoadFile(@PathVariable Long ProjectId, @PathVariable String path){
        Long userId = 1L;
        return ResponseEntity.ok(fileService.downloadFile(ProjectId, path, userId));
    }

}
