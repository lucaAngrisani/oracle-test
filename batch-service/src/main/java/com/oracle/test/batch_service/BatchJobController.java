package com.oracle.test.batch_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/batch")
@CrossOrigin(origins = "*")
public class BatchJobController {

    @Autowired
    private BatchJobRepository batchJobRepository;

    @GetMapping
    public List<BatchJob> getAllJobs() {
        return batchJobRepository.findAll();
    }

    @PostMapping("/run/{jobName}")
    public BatchJob runJob(@PathVariable String jobName) {
        BatchJob job = new BatchJob();
        job.setJobName(jobName);
        job.setStatus("COMPLETED");
        job.setExecutionTime(LocalDateTime.now());
        return batchJobRepository.save(job);
    }
}
