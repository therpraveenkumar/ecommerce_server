package com.service.provisioning;

import com.adventnet.taskengine.Task;
import com.adventnet.taskengine.TaskContext;
import com.adventnet.taskengine.TaskExecutionException;
import com.as.ecommerce.logging.LoggerHandler;

import java.util.logging.Logger;

public class TaskTwo implements Task {

    private static final Logger logger = LoggerHandler.getECommerceLogger();

    @Override
    public void executeTask(TaskContext taskContext) throws TaskExecutionException {
        logger.info("Executing TaskTwo...");
        // Add your task logic here
    }

    @Override
    public void stopTask() throws TaskExecutionException {
        logger.info("Stopping TaskTwo...");
        // Implement any cleanup logic if necessary
    }
}
