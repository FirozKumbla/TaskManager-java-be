package com.example.taskmanager.service;

import com.example.taskmanager.entity.Project;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project createProject(Project projectDTO) {
        Project project = new Project();
        project.setName(projectDTO.getName());
        project.setDescription(projectDTO.getDescription());


        List<Task> tasks = new ArrayList<>();

        if (projectDTO.getTasks() != null) {
            for (Task taskDTO : projectDTO.getTasks()) {
                Task task = new Task();
                task.setTitle(taskDTO.getTitle());
                task.setDescription(taskDTO.getDescription());
                task.setStatus(taskDTO.getStatus());
                task.setPriority(taskDTO.getPriority());
                task.setDueDate(taskDTO.getDueDate());
                task.setProject(project); // CRITICAL: Set the project on each task
                tasks.add(task);
            }
        }

        project.setTasks(tasks);
        return projectRepository.save(project);
    }
}
