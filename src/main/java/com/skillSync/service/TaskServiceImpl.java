package com.skillSync.service;

import com.skillSync.dto.request.TaskRequest;
import com.skillSync.dto.response.TaskResponse;
import com.skillSync.entity.Task;
import com.skillSync.entity.User;
import com.skillSync.repository.TaskRepository;
import com.skillSync.repository.UserRepository;
import com.skillSync.service.impl.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    public TaskResponse createTask(String email, TaskRequest taskRequest) {
        Optional<User> optionalUser = this.getUserByEmail(email);

        if(optionalUser.isPresent()) {
            User user  = optionalUser.get();
            log.info("Task saved for user {}", user.getEmail());
            Task task =  this.taskRepository.save(toTask(taskRequest, user));
            return toTaskResponse(task);
        }

        log.error("No user found for {}", email);
        throw new RuntimeException("No user present!!!");
    }

    @Override
    public List<TaskResponse> getAllTasks(String email) {
        Optional<User> optionalUser = this.getUserByEmail(email);

        if(optionalUser.isPresent()) {
            User user  = optionalUser.get();

            List<Task> taskList = this.taskRepository.findTasksByUser(user);

            return taskList.stream().map(this::toTaskResponse).toList();
        }

        log.info("No tasks found for {}", email);
        return List.of();
    }

    @Override
    public void deleteTask(String email, Long id) {
        Optional<User> optionalUser = this.getUserByEmail(email);

        if(optionalUser.isPresent()) {
            User user  = optionalUser.get();

            List<Task> taskList = this.taskRepository.findTasksByUser(user);

            if(taskList.stream().anyMatch(task -> task.getId().equals(id))) {
                log.info("Deleting task for id : {}", id);
                this.taskRepository.delete(taskList.stream().filter(tid -> tid.getId().equals(id)).findFirst().get());
            }else {
                log.error("No task found for id : {}", id);
                throw new RuntimeException("No Task present for id" + id);
            }

        }
    }

    @Override
    public TaskResponse updateStatus(String email, Long tid, String status) {
        Optional<User> optionalUser = this.getUserByEmail(email);

        if(optionalUser.isPresent()) {
            User user = optionalUser.get();
            List<Task> taskList = this.taskRepository.findTasksByUser(user);

            if(taskList.stream().anyMatch(task -> task.getId().equals(tid))) {
                Task task = taskList.stream().filter(taskId -> taskId.getId().equals(tid)).findFirst().get();
                task.setStatus(status);
                return toTaskResponse(this.taskRepository.save(task));
            }

            log.error("No task found for id : {}", tid);
            throw new RuntimeException("No task present!!!");
        }
        log.error("No User found for : {}", email);
        throw new RuntimeException("No user present!!!");
    }

    private Task toTask(TaskRequest taskRequest, User user) {
        return Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .status(taskRequest.getStatus())
                .user(user)
                .build();
    }

    private TaskResponse toTaskResponse(Task task) {
        return TaskResponse.builder()
                .userEmail(task.getUser().getEmail())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .build();
    }

    private Optional<Task> findTaskById(Long id) {
        return Optional.of(this.taskRepository.findById(id)).orElse(Optional.empty());
    }

    private Optional<User> getUserByEmail(String email) {
        return Optional.of(this.userRepository.findByEmail(email)).orElse(Optional.empty());
    }
}
