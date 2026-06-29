package com.job.job;

import java.util.List;

public interface JobService {

    List<Job> findAllJob();
    void createJob(Job job);
    Job getJobById(Long Id);
    boolean deleteJobById(Long id);
    boolean updateJob(Long id, Job updtaedJob);


}
