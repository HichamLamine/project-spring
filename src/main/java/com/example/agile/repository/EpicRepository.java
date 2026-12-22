package com.example.agile.repository;

import com.example.agile.entity.Epic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EpicRepository extends JpaRepository<Epic, Long> {}
