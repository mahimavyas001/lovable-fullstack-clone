package com.learning.projects.lovable_clone.service;

import com.learning.projects.lovable_clone.dto.project.FileContentResponse;
import com.learning.projects.lovable_clone.dto.project.FileNode;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface FileService {

    List<FileNode> getFileTree(Long projectId, Long userId);

    FileContentResponse downloadFile(Long projectId, String path, Long userId);
}
