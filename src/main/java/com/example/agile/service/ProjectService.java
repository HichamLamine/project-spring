package com.example.agile.service;

import com.example.agile.dto.ProductBacklogResponseDTO;
import com.example.agile.dto.ProjectCreateDTO;
import com.example.agile.dto.ProjectResponseDTO;
import com.example.agile.dto.ProjectUpdateDTO;
import com.example.agile.entity.ProductBacklog;
import com.example.agile.entity.Project;
import com.example.agile.repository.ProjectRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProjectResponseDTO create(ProjectCreateDTO dto) {
        ProductBacklog backlog = new ProductBacklog(dto.getProductBacklogName());
        Project project = new Project(
                dto.getName(),
                dto.getDescription(),
                backlog);
        Project saved = repository.save(project);
        return toResponseDTO(saved);
    }

    @Transactional(readOnly = true)
    public ProjectResponseDTO findById(Long id) {
        return toResponseDTO(getProject(id));
    }

    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> findAll() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    @Transactional
    public ProjectResponseDTO update(Long id, ProjectUpdateDTO dto) {
        Project project = getProject(id);
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        return toResponseDTO(repository.save(project));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getProject(id));
    }

    private Project getProject(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Projet " + id + " introuvable"));
    }

    private ProjectResponseDTO toResponseDTO(Project project) {
        ProductBacklog backlog = project.getProductBacklog();
        ProductBacklogResponseDTO backlogDTO = backlog == null
                ? null
                : new ProductBacklogResponseDTO(backlog.getId(), backlog.getName());

        return new ProjectResponseDTO(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getCreatedAt(),
                backlogDTO);
    }
}
