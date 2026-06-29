package com.job.job;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Job>> getAllJob(){
        return ResponseEntity.ok(jobService.findAllJob());
    }

    @PostMapping("/")
    public ResponseEntity<String> create(@RequestBody Job job){
        jobService.createJob(job);

        return ResponseEntity.ok("Created successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id){
        Job job = jobService.getJobById(id);
        return  ResponseEntity.ok(job);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteById(@PathVariable Long id){
        Boolean deleted = jobService.deleteJobById(id);
        return ResponseEntity.ok(deleted);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean> updateJobById(@PathVariable Long id, @RequestBody Job job){
        Boolean update = jobService.updateJob(id, job);

        return ResponseEntity.ok(update);

    }

}
