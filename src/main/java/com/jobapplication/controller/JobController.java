package com.jobapplication.controller;

import com.jobapplication.model.Job.Job;
import com.jobapplication.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class JobController {


private JobService jobService;

public JobController(JobService jobService) {
    this.jobService = jobService;
}

    @GetMapping("/jobs")
    public List<Job> findAllJob(){
      return jobService.findAll();

    }

    @PostMapping("/jobs")
    public String create(@RequestBody Job job){
        jobService.createJob(job);
        return "Job created";
    }

    @GetMapping("/jobs/{id}")
    public Job getJobsById(@PathVariable Long id){
    return jobService.getJobById(id);
    }
}
