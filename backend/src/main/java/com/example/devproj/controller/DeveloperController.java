package com.example.devproj.controller;

import com.example.devproj.dto.DeveloperDto;
import com.example.devproj.model.Developer;
import com.example.devproj.repository.DeveloperRepository;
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
@RequestMapping("/api/developers")
public class DeveloperController {
  private final DeveloperRepository developerRepository;

  public DeveloperController(DeveloperRepository developerRepository) {
    this.developerRepository = developerRepository;
  }

  @GetMapping
  public List<DeveloperDto> list() {
    return developerRepository.findAll()
      .stream()
      .map(this::toDto)
      .collect(Collectors.toList());
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public DeveloperDto create(@RequestBody DeveloperDto dto) {
    validateDeveloper(dto);
    Developer developer = new Developer();
    developer.setNome(dto.nome().trim());
    developer.setHabilidades(dto.habilidades().trim());
    return toDto(developerRepository.save(developer));
  }

  @PutMapping("/{id}")
  public DeveloperDto update(@PathVariable Long id, @RequestBody DeveloperDto dto) {
    validateDeveloper(dto);
    Developer developer = developerRepository.findById(id)
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    developer.setNome(dto.nome().trim());
    developer.setHabilidades(dto.habilidades().trim());
    return toDto(developerRepository.save(developer));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    Developer developer = developerRepository.findById(id)
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    developerRepository.delete(developer);
  }

  private void validateDeveloper(DeveloperDto dto) {
    if (dto == null || isBlank(dto.nome()) || isBlank(dto.habilidades())) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome e habilidades sao obrigatorios");
    }
  }

  private boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
  }

  private DeveloperDto toDto(Developer developer) {
    return new DeveloperDto(developer.getId(), developer.getNome(), developer.getHabilidades());
  }
}
