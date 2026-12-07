
package org.example.quartzjob_spring;

import org.example.quartzjob_spring.Service.BatchUploadJob;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.SimpleScheduleBuilder;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QartzConfig {

    @Bean
    public JobDetail batchUploadJobDetail() {

        return JobBuilder.newJob(BatchUploadJob.class)
                .withIdentity("batchUploadJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger batchUploadTrigger(JobDetail batchUploadJobDetail) {

        return TriggerBuilder.newTrigger()
                .forJob(batchUploadJobDetail)
                .withIdentity("batchUploadTrigger")
                .startNow()
                .withSchedule(
                        SimpleScheduleBuilder.simpleSchedule()
                                .withIntervalInSeconds(5)
                                .repeatForever()
                )
                .build();
    }
}
