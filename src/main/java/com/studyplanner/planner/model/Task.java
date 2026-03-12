package com.studyplanner.planner.model;

import jakarta.persistence.*;
import java.time.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String subject;

    @Column(length = 1000)
    private String notes;

    private String priority;
    private String status;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate taskDate;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime startTime;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime endTime;

    private int estimatedTime;

    public Task(){}

    public Long getId(){ return id; }

    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title = title; }

    public String getSubject(){ return subject; }
    public void setSubject(String subject){ this.subject = subject; }

    public String getNotes(){ return notes; }
    public void setNotes(String notes){ this.notes = notes; }

    public String getPriority(){ return priority; }
    public void setPriority(String priority){ this.priority = priority; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }

    public LocalDate getTaskDate(){ return taskDate; }
    public void setTaskDate(LocalDate taskDate){ this.taskDate = taskDate; }

    public LocalTime getStartTime(){ return startTime; }
    public void setStartTime(LocalTime startTime){ this.startTime = startTime; }

    public LocalTime getEndTime(){ return endTime; }
    public void setEndTime(LocalTime endTime){ this.endTime = endTime; }

    public int getEstimatedTime(){ return estimatedTime; }
    public void setEstimatedTime(int estimatedTime){ this.estimatedTime = estimatedTime; }

}
