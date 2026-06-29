package com.job.job.impl;

import com.job.job.Job;
import com.job.job.JobRepository;
import com.job.job.JobService;
import com.job.job.ResourceNotFoundException;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

public class JobServiceImpl implements JobService {

    private JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public List<Job> findAllJob() {
        return jobRepository.findAll();
    }

    @Override
    public void createJob(Job job) {

        Job createJob = new Job();

        createJob.setTitle(job.getTitle());
        createJob.setDescription(job.getDescription());
        createJob.setMinSalary(job.getMinSalary());
        createJob.setMaxSalary(job.getMaxSalary());
        createJob.setCompanyId(job.getCompanyId());

        jobRepository.save(createJob);

    }

    @Override
    public Job getJobById(Long Id) {

        return jobRepository.findById(Id)
                .orElse(null);
    }

    @Override
    public boolean deleteJobById(Long id) {
        if(!jobRepository.existsById(id)){
            return false;
        }

        jobRepository.deleteById(id);
        return true;

    }

    @Override
    public boolean updateJob(Long id, Job updatedJob) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setMinSalary(updatedJob.getMinSalary());
        existingJob.setMaxSalary(updatedJob.getMaxSalary());
       // existingJob.setLocation(updatedJob.getLocation());

        jobRepository.save(existingJob);

        return true;
    }
}
