package com.example.devproj.repository;

import com.example.devproj.model.Project;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProjectRepository extends JpaRepository<Project, Long> {
  @Query("select p from Project p join fetch p.developer")
  List<Project> findAllWithDeveloper();
}
