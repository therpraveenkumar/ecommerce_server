package com.service.provisioning;

import com.adventnet.mfw.service.Service;
import com.adventnet.persistence.DataObject;
import com.as.ecommerce.logging.LoggerHandler;

import java.util.logging.Logger;

public class StartService implements Service {
    Logger logger = LoggerHandler.getECommerceLogger();

    @Override
    public void create(DataObject dataObject) throws Exception {
        logger.info("Creating provisioning service...");

        // This method can be used to initialize resources or configurations needed for the service.
        // Currently, it is left empty as per the original code structure.
    }

    @Override
    public void start() throws Exception {
//        invokeScheduler();
        logger.info("Starting provisioning service...");
        logger.info("server home: "+System.getProperty("server.home"));

    }

    private void invokeScheduler() throws Exception {
        // This method can be used to invoke any scheduler or asynchronous task if needed.
        // Currently, it is left empty as per the original code structure.

        logger.info("Starting provisioning service...");

        ScheduleMyTask.getInstance()
                .setTaskName("ProvisioningServiceTask")
                .setTaskClass("com.service.provisioning.Task1")
                .setScheduleName("ProvisioningServiceSchedule")
                .setUnitOfTime("seconds")
                .setTimePeriod(1)
                .scheduleMyTask();

        ScheduleMyTask.getInstance()
                .setTaskName("ProvisioningServiceTaskTwo")
                .setTaskClass("com.service.provisioning.TaskTwo")
                .setScheduleName("ProvisioningServiceScheduleTwo")
                .setUnitOfTime("seconds")
                .setTimePeriod(1)
                .scheduleMyTask();
    }

    @Override
    public void stop() throws Exception {
        logger.info("Stopping provisioning service...");

        // This method can be used to stop any ongoing tasks or clean up resources when the service is stopped.
        // Currently, it is left empty as per the original code structure.
    }

    @Override
    public void destroy() throws Exception {
        logger.info("Destroying provisioning service...");

        // This method can be used to clean up resources or configurations when the service is destroyed.
        // Currently, it is left empty as per the original code structure.
    }
}
