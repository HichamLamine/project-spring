package com.example.agile.repository;

import com.example.agile.entity.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserStoryRepository extends JpaRepository<UserStory, Long> {
    List<UserStory> findByEpic_ProductBacklog_Id(Long productBacklogId);
}
