package com.example.agile.service;

import com.example.agile.dto.UserStoryCreateDTO;
import com.example.agile.dto.UserStoryResponseDTO;
import com.example.agile.dto.UserStoryUpdateDTO;
import com.example.agile.entity.Epic;
import com.example.agile.entity.ProductBacklog;
import com.example.agile.entity.SprintBacklog;
import com.example.agile.entity.Status;
import com.example.agile.entity.UserStory;
import com.example.agile.repository.EpicRepository;
import com.example.agile.repository.ProductBacklogRepository;
import com.example.agile.repository.UserStoryRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserStoryService {

    private final UserStoryRepository userStoryRep;
    private final ProductBacklogRepository backlogRep;
    private final EpicRepository epicRep;

    public UserStoryService(
        UserStoryRepository userStoryRep,
        ProductBacklogRepository backlogRep,
        EpicRepository epicRep
    ) {
        this.userStoryRep = userStoryRep;
        this.backlogRep = backlogRep;
        this.epicRep = epicRep;
    }

    @Transactional
    public UserStoryResponseDTO create(Long backlogId, UserStoryCreateDTO dto) {
        ProductBacklog backlog = findBacklog(backlogId);

        Epic epic;
        if (dto.getEpicId() == null) {
            epic = backlog.getDefaultEpic();
        } else {
            epic = findEpicInBacklog(dto.getEpicId(), backlogId);
        }

        UserStory story = new UserStory(dto.getTitle(), epic);
        story.setDescription(dto.getDescription());
        story.setAcceptanceCriteria(dto.getAcceptanceCriteria());
        story.setStoryPoints(dto.getStoryPoints());
        story.setPriority(dto.getPriority());

        return toResponseDTO(userStoryRep.save(story));
    }

    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> findAllByBacklog(Long backlogId) {
        if (!backlogRep.existsById(backlogId)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Product backlog " + backlogId + " not found"
            );
        }
        return userStoryRep
            .findByEpic_ProductBacklog_Id(backlogId)
            .stream()
            .map(this::toResponseDTO)
            .toList();
    }

    @Transactional(readOnly = true)
    public UserStoryResponseDTO findById(Long id) {
        return toResponseDTO(findStory(id));
    }

    @Transactional
    public UserStoryResponseDTO update(Long id, UserStoryUpdateDTO dto) {
        UserStory story = findStory(id);
        story.setTitle(dto.getTitle());
        story.setDescription(dto.getDescription());
        story.setAcceptanceCriteria(dto.getAcceptanceCriteria());
        story.setStoryPoints(dto.getStoryPoints());
        story.setPriority(dto.getPriority());
        return toResponseDTO(userStoryRep.save(story));
    }

    @Transactional
    public UserStoryResponseDTO updateStatus(Long id, Status status) {
        UserStory story = findStory(id);
        story.setStatus(status);
        return toResponseDTO(userStoryRep.save(story));
    }

    @Transactional
    public UserStoryResponseDTO assignEpic(Long id, Long epicId) {
        UserStory story = findStory(id);
        Long backlogId = story.getProductBacklog().getId();
        Epic epic = findEpicInBacklog(epicId, backlogId);
        story.setEpic(epic);
        return toResponseDTO(userStoryRep.save(story));
    }

    @Transactional
    public void delete(Long id) {
        UserStory story = findStory(id);
        // the sprint side owns the join table, so we detach the story first
        for (SprintBacklog sprint : new ArrayList<>(story.getSprintBacklogs())) {
            sprint.removeUserStory(story);
        }
        userStoryRep.delete(story);
    }

    private UserStory findStory(Long id) {
        return userStoryRep
            .findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User story " + id + " not found"
                )
            );
    }

    private ProductBacklog findBacklog(Long backlogId) {
        return backlogRep
            .findById(backlogId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product backlog " + backlogId + " not found"
                )
            );
    }

    private Epic findEpicInBacklog(Long epicId, Long backlogId) {
        Epic epic = epicRep
            .findById(epicId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Epic " + epicId + " not found"
                )
            );
        if (!epic.getProductBacklog().getId().equals(backlogId)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "This epic does not belong to the same product backlog"
            );
        }
        return epic;
    }

    private UserStoryResponseDTO toResponseDTO(UserStory story) {
        return new UserStoryResponseDTO(
            story.getId(),
            story.getTitle(),
            story.getDescription(),
            story.getAcceptanceCriteria(),
            story.getStoryPoints(),
            story.getPriority(),
            story.getStatus(),
            story.getProductBacklog().getId(),
            story.getEpic().getId()
        );
    }
}
