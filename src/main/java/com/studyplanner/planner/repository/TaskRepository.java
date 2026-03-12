package com.studyplanner.planner.repository;

import com.studyplanner.planner.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long>{

    List<Task> findByTaskDateBetween(LocalDate startDate, LocalDate endDate);
}