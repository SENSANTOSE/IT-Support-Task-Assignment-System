package com.examly.springapp.controller;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    @Autowired
    private TaskStatusLogService taskStatusLogService;

    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(@RequestBody TaskStatusLog statusLog) {
        return new ResponseEntity<>(taskStatusLogService.addStatusLog(statusLog), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs() {
        return ResponseEntity.ok(taskStatusLogService.getAllStatusLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable Long id) {
        return ResponseEntity.ok(taskStatusLogService.getStatusLogById(id));
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskStatusLogService.getLogsByTask(taskId));
    }

    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<Object> getStatusLogsByOldStatus(@PathVariable String oldStatus) {
        List<TaskStatusLog> logs = taskStatusLogService.getLogsByOldStatus(oldStatus);
        if (logs.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No logs found with oldStatus: " + oldStatus);
        }
        return ResponseEntity.ok(logs);
    }
}
