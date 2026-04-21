package com.timetracker.task_time_tracker.repository;

import com.timetracker.task_time_tracker.entity.TimeRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface TimeRecordRepositoryMapper {

    @Insert("""
        insert into time_record(employee_id, task_id, start_time, end_time, description)
        values (#{employeeId}, #{taskId}, #{startTime}, #{endTime}, #{description})
    """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(TimeRecord timeRecord);

    @Select("""
        select id, employee_id, task_id, start_time, end_time, description
        from time_record
        where id = #{id}
    """)
    TimeRecord findById(@Param("id") Long id);

    @Select("""
        select id, employee_id, task_id, start_time, end_time, description
        from time_record
        where employee_id = #{employeeId}
          and start_time >= #{periodStart}
          and end_time <= #{periodEnd}
        order by start_time
    """)
    List<TimeRecord> findByEmployeeIdAndPeriod(
            @Param("employeeId") Long employeeId,
            @Param("periodStart") LocalDateTime periodStart,
            @Param("periodEnd") LocalDateTime periodEnd
    );
}
