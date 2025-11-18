package com.quartz.demo.schedular;

import com.quartz.demo.job.CalenderJob;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class JobScheduler implements CommandLineRunner {

    @Autowired
    private Scheduler scheduler;


    @Override
    public void run(String... args) throws Exception {

        JobDetail jobDetail = JobBuilder.newJob(CalenderJob.class)
                .withIdentity("calenderJob", "myGroup")
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .withIdentity("calenderTrigger", "myGroup")
                .startNow()
                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
                        .withIntervalInSeconds(50)
                        .repeatForever())
                .build();

        scheduler.scheduleJob(jobDetail, trigger);
        System.out.println("✅ Quartz job scheduled dynamically at startup.");
    }
}
