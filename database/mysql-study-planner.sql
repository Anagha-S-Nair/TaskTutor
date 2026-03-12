CREATE DATABASE IF NOT EXISTS study_planner;
USE study_planner;

CREATE TABLE IF NOT EXISTS tasks (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(255),
    subject VARCHAR(255),
    notes VARCHAR(1000),
    priority VARCHAR(255),
    status VARCHAR(255),
    task_date DATE,
    start_time TIME,
    end_time TIME,
    estimated_time INT NOT NULL,
    PRIMARY KEY (id)
);

INSERT INTO tasks (
    title,
    subject,
    notes,
    priority,
    status,
    task_date,
    start_time,
    end_time,
    estimated_time
) VALUES (
    ?,
    ?,
    ?,
    ?,
    ?,
    ?,
    ?,
    ?,
    ?
);
