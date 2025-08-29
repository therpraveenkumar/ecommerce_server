package com.service.provisioning;

import com.adventnet.mfw.bean.BeanUtil;
import com.adventnet.persistence.DataAccessException;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;
import com.adventnet.taskengine.*;
import com.as.ecommerce.logging.LoggerHandler;

import java.util.logging.Logger;

public class ScheduleMyTask {
    private final Logger logger = LoggerHandler.getECommerceLogger();

    private String taskName ;
    private String taskClass ;
    private String scheduleName ;
    private String unitOfTime ;
    private int timePeriod ;

    private DataObject data;
    Row taskengineRow ;
    private Persistence pers;

    public static ScheduleMyTask getInstance() {
        return new ScheduleMyTask();
    }
    public ScheduleMyTask setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }

    public ScheduleMyTask setTaskClass(String taskClass) {
        this.taskClass = taskClass;
        return this;
    }

    public ScheduleMyTask setScheduleName(String scheduleName) {
        this.scheduleName = scheduleName;
        return this;
    }

    public ScheduleMyTask setUnitOfTime(String unitOfTime) {
        this.unitOfTime = unitOfTime;
        return this;
    }

    public ScheduleMyTask setTimePeriod(int timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public void scheduleMyTask() {
        logger.info("Scheduling task: " + taskName + " with class: " + taskClass);
        createTask();
        scheduleTask();
        mapTaskToSchedule();
        logger.info("Task scheduled successfully.");
    }

    private void createTask(){
        try{
            pers = (Persistence) BeanUtil.lookup("Persistence");
            data = pers.constructDataObject();

            taskengineRow = new Row(TASKENGINE_TASK.TABLE);
            taskengineRow.set(TASKENGINE_TASK.TASK_NAME_IDX,taskName);
            taskengineRow.set(TASKENGINE_TASK.CLASS_NAME_IDX,taskClass);

            logger.info("Created task: " + taskName + " with class: " + taskClass);
        } catch (Exception e) {
            logger.severe("Error creating task: " + e);
        }
    }

    private void scheduleTask() {
        try {
            Row scheduleRow = new Row(SCHEDULE.TABLE);
            scheduleRow.set(SCHEDULE.SCHEDULE_NAME_IDX, scheduleName);

            Row scheduledTaskRow = new Row(SCHEDULED_TASK.TABLE);
            scheduledTaskRow.set(SCHEDULED_TASK.SCHEDULE_ID_IDX,scheduleRow.get(SCHEDULE.SCHEDULE_ID_IDX));
            scheduledTaskRow.set(SCHEDULED_TASK.TASK_ID_IDX,taskengineRow.get(TASKENGINE_TASK.TASK_ID_IDX));
            scheduledTaskRow.set(SCHEDULED_TASK.RETRY_HANDLER,"com.adventnet.taskengine.internal.DefaultScheduleRetryHandler");
            Row scheduledTaskRetryRow = new Row(SCHEDULEDTASK_RETRY.TABLE);
            scheduledTaskRetryRow.set(SCHEDULEDTASK_RETRY.SCHEDULE_ID_IDX ,scheduleRow.get(SCHEDULE.SCHEDULE_ID_IDX));
            scheduledTaskRetryRow.set(SCHEDULEDTASK_RETRY.TASK_ID_IDX,taskengineRow.get(TASKENGINE_TASK.TASK_ID_IDX));
            scheduledTaskRetryRow.set(SCHEDULEDTASK_RETRY.RETRY_COUNT,5);
            scheduledTaskRetryRow.set(SCHEDULEDTASK_RETRY.RETRY_FACTOR,5);
            scheduledTaskRetryRow.set(SCHEDULEDTASK_RETRY.RETRY_TIME_PERIOD, 5);
            scheduledTaskRetryRow.set(SCHEDULEDTASK_RETRY.RETRY_UNIT_OF_TIME,"hours");
            data.addRow(scheduledTaskRetryRow);

            Row periodicRow = new Row(PERIODIC.TABLE);
            periodicRow.set(PERIODIC.SCHEDULE_ID_IDX, scheduleRow.get(SCHEDULE.SCHEDULE_ID_IDX));
            periodicRow.set(PERIODIC.START_DATE_IDX,"2018-08-06 01:00:00.0");

            periodicRow.set(PERIODIC.END_DATE_IDX,"2030-09-30 01:00:00.0");

            periodicRow.set(PERIODIC.TIME_PERIOD_IDX,timePeriod);
            periodicRow.set(PERIODIC.UNIT_OF_TIME_IDX,unitOfTime);

            data.addRow(taskengineRow);
            data.addRow(scheduleRow);
            data.addRow(periodicRow);
            data.addRow(scheduledTaskRow);
            pers.add(data);


            logger.info("Scheduled task: " + taskName + " with schedule: " + scheduleName);
        } catch (DataAccessException e) {
            logger.severe("Error scheduling task: " + e);
        }
    }

    private void mapTaskToSchedule() {
        try {
            Scheduler s = (Scheduler) BeanUtil.lookup("Scheduler");
            DataObject taskInputDO = pers.constructDataObject();
            Row taskInputRow = new Row(TASK_INPUT.TABLE);
            taskInputDO.addRow(taskInputRow);

            s.scheduleTask(scheduleName,taskName,taskInputDO);
            logger.info("Mapped task: " + taskName + " to schedule: " + scheduleName);
        } catch (Exception e) {
            logger.severe("Error mapping task to schedule: " + e);
        }
    }
}
