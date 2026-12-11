
package com.example.demo.controller;

import com.example.demo.entity.JobApplication;
import com.example.demo.repository.JobApplicationRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin
public class JobApplicationController {

    private final JobApplicationRepository repository;

    public JobApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<JobApplication> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public JobApplication add(@RequestBody JobApplication application) {
        return repository.save(application);
    }

    @GetMapping("/{id}")
    public JobApplication getOne(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public JobApplication update(
            @PathVariable Long id,
            @RequestBody JobApplication updated) {

        return repository.findById(id).map(application -> {
            application.setCompanyName(updated.getCompanyName());
            application.setRole(updated.getRole());
            application.setStatus(updated.getStatus());
            application.setApplicationDate(updated.getApplicationDate());
            application.setNotes(updated.getNotes());
            return repository.save(application);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "Application deleted successfully";
    }

    @GetMapping("/filter")
    public List<JobApplication> filter(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String company) {

        if (status != null && !status.isBlank()) {
            return repository.findByStatusIgnoreCase(status);
        }

        if (company != null && !company.isBlank()) {
            return repository.findByCompanyNameContainingIgnoreCase(company);
        }

        return repository.findAll();
    }

}
