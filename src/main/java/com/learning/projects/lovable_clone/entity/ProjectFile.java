package com.learning.projects.lovable_clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectFile {

    Long id;

    Project project;

    String path;//like path of file  src/components/App.tsx

    String minioObjectKey;//we will store all the file content in minio storage

    Instant createdAt;

    Instant updatedAt;

    User createdBy;

    User updatedBy; //as there are multiple members possible in same project
}
