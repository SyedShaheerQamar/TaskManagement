package com.skillSync.service.impl;

import com.skillSync.dto.request.TaskRequest;
import com.skillSync.dto.response.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(String email, TaskRequest taskRequest);
    List<TaskResponse> getAllTasks(String email);
    void deleteTask(String email, Long id);
    TaskResponse updateStatus(String email, Long id, String status);
}
