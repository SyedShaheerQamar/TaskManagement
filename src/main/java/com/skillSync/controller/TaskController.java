package com.skillSync.controller;

import com.skillSync.dto.request.TaskRequest;
import com.skillSync.dto.request.TaskUpdateStatusRequest;
import com.skillSync.dto.response.TaskResponse;
import com.skillSync.service.impl.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1/task")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/create/{email}")
    public ResponseEntity<?> createTask(@PathVariable String email, @RequestBody @Valid TaskRequest taskRequest) {
        try {
            TaskResponse taskResponse = this.taskService.createTask(email, taskRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(taskResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("Err", e.getMessage()));
        }
    }

    @GetMapping("/getAllTasks/{email}")
    public ResponseEntity<?> getAllTask(@PathVariable String email) {
        try {
            List<TaskResponse> taskResponse = this.taskService.getAllTasks(email);
            return ResponseEntity.status(HttpStatus.FOUND).body(taskResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("Err", e.getMessage()));
        }
    }

    @PutMapping("/updateStatus/{email}")
    public ResponseEntity<?> updateStatusOfTask(@PathVariable String email, @RequestBody TaskUpdateStatusRequest taskUpdateStatusRequest) {
        try {
            TaskResponse taskResponse = this.taskService.updateStatus(email, taskUpdateStatusRequest.getId(), taskUpdateStatusRequest.getStatus());
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(taskResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("Err", e.getMessage()));
        }
    }

    @DeleteMapping("/deleteTask/{email}/{id}")
    public ResponseEntity<?> deleteTaskById(@PathVariable String email, @PathVariable Long id) {
        try {
            this.taskService.deleteTask(email, id);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("Err", e.getMessage()));
        }
    }
}
