package com.solvd.mybatisimpl.dao;

import com.solvd.model.Schedule;

import java.util.List;

public interface IScheduleDao {
    List<Schedule> getAllSchedules();

    Schedule getScheduleById(int scheduleId);

    List<Schedule> getDelayedSchedules();

    boolean addSchedule(Schedule schedule);

    boolean updateSchedule(Schedule schedule);

    boolean deleteSchedule(int scheduleId);
}
