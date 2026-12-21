package com.example.agile.repository;

import com.example.agile.entity.ProjectMember;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {

    Optional<ProjectMember> findByProject_ProductBacklog_IdAndUser_Id(
        Long backlogId,
        Long userId
    );
}
