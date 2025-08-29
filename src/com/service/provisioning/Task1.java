package com.service.provisioning;

import com.adventnet.taskengine.Task;
import com.adventnet.taskengine.TaskContext;
import com.adventnet.taskengine.TaskExecutionException;
import com.as.ecommerce.logging.LoggerHandler;

import java.util.logging.Logger;

public class Task1 implements Task {

    private static final Logger logger = LoggerHandler.getECommerceLogger();


    public void executeTask(TaskContext taskContext) throws TaskExecutionException {
        logger.info("Executing Task1...");
    }


    public void stopTask() throws TaskExecutionException {
        logger.info("Stopping Task1...");
        // Implement any cleanup logic if necessary
    }
}
