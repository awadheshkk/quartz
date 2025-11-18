package com.quartz.demo.service;

import com.quartz.demo.job.EmailJob;
import com.quartz.demo.repository.SchedulerConfigRepository;
import com.quartz.demo.repository.entity.SchedulerConfigEntity;
import jakarta.annotation.PostConstruct;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DynamicJobSchedulerService {

    @Autowired
    private Scheduler scheduler;

    @Autowired
    private SchedulerConfigRepository configRepository;

    //@PostConstruct
//    public void scheduleJobsFromDb() throws SchedulerException {
//        List<SchedulerConfigEntity> configs = configRepository.findByActiveTrue();
//
//        for (SchedulerConfigEntity config : configs) {
//            JobDetail jobDetail = JobBuilder.newJob(EmailJob.class)
//                    .withIdentity(config.getJobName(), "email-jobs")
//                    .build();
//
//            CronScheduleBuilder cronSchedule = CronScheduleBuilder.cronSchedule(config.getCronExpression());
//            Trigger trigger = TriggerBuilder.newTrigger()
//                    .withIdentity(config.getJobName() + "-trigger", "email-triggers")
//                    .withSchedule(cronSchedule)
//                    .build();
//
//            scheduler.scheduleJob(jobDetail, trigger);
//            System.out.println("🔧 Scheduled job: " + config.getJobName() + " with cron: " + config.getCronExpression());
//        }
//    }

    public void scheduleJob(SchedulerConfigEntity config) {
        try {
            JobDetail jobDetail = JobBuilder.newJob(EmailJob.class)
                    .withIdentity(config.getJobName(), "email-jobs")
                    .build();

            CronScheduleBuilder cronSchedule = CronScheduleBuilder.cronSchedule(config.getCronExpression());
            Trigger trigger = TriggerBuilder.newTrigger()
                    .withIdentity(config.getJobName() + "-trigger", "email-triggers")
                    .withSchedule(cronSchedule)
                    .build();

            scheduler.scheduleJob(jobDetail, trigger);
        } catch (SchedulerException e) {
            throw new RuntimeException("Error scheduling job", e);
        }
    }

    public void updateJob(SchedulerConfigEntity config) {
        try {
            TriggerKey triggerKey = TriggerKey.triggerKey(config.getJobName() + "-trigger", "email-triggers");
            CronTrigger newTrigger = TriggerBuilder.newTrigger()
                    .withIdentity(triggerKey)
                    .withSchedule(CronScheduleBuilder.cronSchedule(config.getCronExpression()))
                    .build();

            scheduler.rescheduleJob(triggerKey, newTrigger);
        } catch (SchedulerException e) {
            throw new RuntimeException("Error updating job", e);
        }
    }

    public void pauseJob(String jobName) {
        try {
            scheduler.pauseJob(JobKey.jobKey(jobName, "email-jobs"));
        } catch (SchedulerException e) {
            throw new RuntimeException("Error pausing job", e);
        }
    }

    public void resumeJob(String jobName) {
        try {
            scheduler.resumeJob(JobKey.jobKey(jobName, "email-jobs"));
        } catch (SchedulerException e) {
            throw new RuntimeException("Error resuming job", e);
        }
    }

    public void deleteJob(String jobName) {
        try {
            scheduler.deleteJob(JobKey.jobKey(jobName, "email-jobs"));
        } catch (SchedulerException e) {
            throw new RuntimeException("Error deleting job", e);
        }
    }
}

