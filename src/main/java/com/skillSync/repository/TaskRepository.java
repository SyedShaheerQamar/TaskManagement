package com.skillSync.repository;

import com.skillSync.entity.Task;
import com.skillSync.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findTasksByUser(User user);
}
