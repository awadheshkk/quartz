package com.quartz.demo.config;

import com.quartz.demo.job.CalenderJob;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.Trigger;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail calenderJobDetail() {
        return JobBuilder.newJob(CalenderJob.class)
                .withIdentity("sampleJob")
                .storeDurably()
                .build();
    }

    @Bean
    public SimpleTrigger calenderJobTrigger() {
        SimpleScheduleBuilder scheduleBuilder = SimpleScheduleBuilder.simpleSchedule()
                .withIntervalInSeconds(100)  // Run every 10 seconds
                .repeatForever();

        return TriggerBuilder.newTrigger()
                .forJob(calenderJobDetail())
                .withIdentity("CalenderTrigger")
                .withSchedule(scheduleBuilder)
                .build();
    }
}
