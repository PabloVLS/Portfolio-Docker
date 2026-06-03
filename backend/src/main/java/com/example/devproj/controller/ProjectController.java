package com.example.devproj.controller;

import com.example.devproj.dto.ProjectDto;
import com.example.devproj.model.Developer;
import com.example.devproj.model.Project;
import com.example.devproj.repository.DeveloperRepository;
import com.example.devproj.repository.ProjectRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
  private final ProjectRepository projectRepository;
  private final DeveloperRepository developerRepository;

  public ProjectController(ProjectRepository projectRepository, DeveloperRepository developerRepository) {
    this.projectRepository = projectRepository;
    this.developerRepository = developerRepository;
  }

  @GetMapping
  public List<ProjectDto> list() {
    return projectRepository.findAllWithDeveloper()
      .stream()
      .map(this::toDto)
      .collect(Collectors.toList());
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ProjectDto create(@RequestBody ProjectDto dto) {
    validateProject(dto);
    Developer developer = findDeveloper(dto.developerId());
    Project project = new Project();
    project.setNome(dto.nome().trim());
    project.setDescricao(normalize(dto.descricao()));
    project.setDeveloper(developer);
    return toDto(projectRepository.save(project));
  }

  @PutMapping("/{id}")
  public ProjectDto update(@PathVariable Long id, @RequestBody ProjectDto dto) {
    validateProject(dto);
    Project project = projectRepository.findById(id)
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
    project.setNome(dto.nome().trim());
    project.setDescricao(normalize(dto.descricao()));
    if (dto.developerId() != null && !dto.developerId().equals(project.getDeveloper().getId())) {
      project.setDeveloper(findDeveloper(dto.developerId()));
    }
    return toDto(projectRepository.save(project));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    Project project = projectRepository.findById(id)
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
    projectRepository.delete(project);
  }

  private Developer findDeveloper(Long developerId) {
    return developerRepository.findById(developerId)
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
  }

  private void validateProject(ProjectDto dto) {
    if (dto == null || isBlank(dto.nome()) || dto.developerId() == null) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome e developerId sao obrigatorios");
    }
  }

  private boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
  }

  private String normalize(String value) {
    return value == null ? null : value.trim();
  }

  private ProjectDto toDto(Project project) {
    return new ProjectDto(
      project.getId(),
      project.getNome(),
      project.getDescricao(),
      project.getDeveloper().getId(),
      project.getDeveloper().getNome()
    );
  }
}
