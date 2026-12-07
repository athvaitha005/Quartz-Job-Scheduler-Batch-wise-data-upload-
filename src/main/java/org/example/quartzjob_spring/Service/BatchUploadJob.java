package org.example.quartzjob_spring.Service;

import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;

public class BatchUploadJob extends QuartzJobBean {

    @Autowired
    private BatchUploadService batchUploadService;

    @Override
    protected void executeInternal(
            JobExecutionContext context)
            throws JobExecutionException {

        batchUploadService.uploadNextBatch();
    }
}