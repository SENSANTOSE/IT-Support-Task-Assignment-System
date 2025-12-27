package com.examly.springapp.repository;

import com.examly.springapp.model.TaskStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskStatusLogRepository extends JpaRepository<TaskStatusLog, Long> {
    
    @Query("SELECT tsl FROM TaskStatusLog tsl WHERE tsl.task.id = ?1")
    List<TaskStatusLog> findByTaskId(Long taskId);
    
    @Query("SELECT tsl FROM TaskStatusLog tsl WHERE tsl.oldStatus = ?1")
    List<TaskStatusLog> findByOldStatus(String oldStatus);
}
