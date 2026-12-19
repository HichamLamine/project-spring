package com.example.agile.repository;

import com.example.agile.entity.Task;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    public List<Task> findByUserStory_Id(Long userStoryId);
}
