package com.quartz.demo.controller;

import com.quartz.demo.repository.SchedulerConfigRepository;
import com.quartz.demo.repository.entity.SchedulerConfigEntity;
import com.quartz.demo.service.DynamicJobSchedulerService;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scheduler")
public class SchedulerController {

    @Autowired
    private SchedulerConfigRepository configRepository;

    @Autowired
    private DynamicJobSchedulerService schedulerService;

//    @PostMapping("/schedule-from-db")
//    public ResponseEntity<String> scheduleFromDb() {
//        try {
//            schedulerService.scheduleJobsFromDb();
//            return ResponseEntity.ok("Jobs scheduled from DB");
//        } catch (SchedulerException e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Failed to schedule jobs: " + e.getMessage());
//        }
//    }

    @GetMapping("/all")
    public List<SchedulerConfigEntity> getAllConfigs() {
        return configRepository.findAll();
    }

    @PostMapping("/create")
    public String createJob(@RequestBody SchedulerConfigEntity config) {
        config.setActive(true);
        configRepository.save(config);
        schedulerService.scheduleJob(config);
        return "Job created and scheduled: " + config.getJobName();
    }

    @PutMapping("/update/{id}")
    public String updateJob(@PathVariable Long id, @RequestParam("cron") String cron) {
        SchedulerConfigEntity config = configRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job config not found"));
        config.setCronExpression(cron);
        configRepository.save(config);
        schedulerService.updateJob(config);
        return "Cron updated for: " + config.getJobName();
    }

    @PostMapping("/pause/{jobName}")
    public String pauseJob(@PathVariable String jobName) {
        schedulerService.pauseJob(jobName);
        return "Paused job: " + jobName;
    }

    @PostMapping("/resume/{jobName}")
    public String resumeJob(@PathVariable String jobName) {
        schedulerService.resumeJob(jobName);
        return "Resumed job: " + jobName;
    }

    @DeleteMapping("/delete/{jobName}")
    public String deleteJob(@PathVariable String jobName) {
        schedulerService.deleteJob(jobName);
        return "Deleted job: " + jobName;
    }
}
