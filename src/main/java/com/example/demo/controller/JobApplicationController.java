
package com.example.demo.controller;

import com.example.demo.entity.JobApplication;
import com.example.demo.repository.JobApplicationRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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
    public List<JobApplication> getAll(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String company) {

        return repository.findAll().stream()
                .filter(a -> status == null || status.isBlank()
                        || a.getStatus().equalsIgnoreCase(status))
                .filter(a -> company == null || company.isBlank()
                        || a.getCompanyName().toLowerCase()
                        .contains(company.toLowerCase()))
                .toList();
    }

    @GetMapping("/{id}")
    public JobApplication getOne(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Application not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplication create(@Valid @RequestBody JobApplication application) {
        application.setId(null);
        return repository.save(application);
    }

    @PutMapping("/{id}")
    public JobApplication update(
            @PathVariable Long id,
            @Valid @RequestBody JobApplication updated) {

        JobApplication application = getOne(id);

        application.setCompanyName(updated.getCompanyName());
        application.setRole(updated.getRole());
        application.setStatus(updated.getStatus());
        application.setApplicationDate(updated.getApplicationDate());
        application.setInterviewDate(updated.getInterviewDate());
        application.setNotes(updated.getNotes());

        return repository.save(application);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Application not found");
        }
        repository.deleteById(id);
    }
}
