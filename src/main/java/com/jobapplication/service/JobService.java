package com.jobapplication.service;

import com.jobapplication.model.Job.Job;

import java.util.List;

public interface JobService {

    List<Job> findAll();
    void createJob(Job job);

    Job getJobById(long id);
}
