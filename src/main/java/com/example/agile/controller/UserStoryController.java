package com.example.agile.controller;

import com.example.agile.dto.UserStoryCreateDTO;
import com.example.agile.dto.UserStoryResponseDTO;
import com.example.agile.dto.UserStoryStatusDTO;
import com.example.agile.dto.UserStoryUpdateDTO;
import com.example.agile.service.UserStoryService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserStoryController {

    private final UserStoryService service;

    public UserStoryController(UserStoryService service) {
        this.service = service;
    }

    @PostMapping("/backlogs/{backlogId}/user-stories")
    public ResponseEntity<UserStoryResponseDTO> create(
        @PathVariable("backlogId") Long backlogId,
        @Valid @RequestBody UserStoryCreateDTO dto
    ) {
        UserStoryResponseDTO created = service.create(backlogId, dto);
        return ResponseEntity.created(
            URI.create("/api/user-stories/" + created.getId())
        ).body(created);
    }

    @GetMapping("/backlogs/{backlogId}/user-stories")
    public ResponseEntity<List<UserStoryResponseDTO>> getAllByBacklog(
        @PathVariable("backlogId") Long backlogId
    ) {
        return ResponseEntity.ok(service.findAllByBacklog(backlogId));
    }

    @GetMapping("/user-stories/{id}")
    public ResponseEntity<UserStoryResponseDTO> getById(
        @PathVariable("id") Long id
    ) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/user-stories/{id}")
    public ResponseEntity<UserStoryResponseDTO> update(
        @PathVariable("id") Long id,
        @Valid @RequestBody UserStoryUpdateDTO dto
    ) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PutMapping("/user-stories/{id}/status")
    public ResponseEntity<UserStoryResponseDTO> updateStatus(
        @PathVariable("id") Long id,
        @Valid @RequestBody UserStoryStatusDTO dto
    ) {
        return ResponseEntity.ok(service.updateStatus(id, dto.getStatus()));
    }

    @PutMapping("/user-stories/{id}/epic/{epicId}")
    public ResponseEntity<UserStoryResponseDTO> assignEpic(
        @PathVariable("id") Long id,
        @PathVariable("epicId") Long epicId
    ) {
        return ResponseEntity.ok(service.assignEpic(id, epicId));
    }

    @DeleteMapping("/user-stories/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
