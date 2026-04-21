package com.timetracker.task_time_tracker.repository;

import com.timetracker.task_time_tracker.entity.Task;
import com.timetracker.task_time_tracker.enums.TaskStatus;
import org.apache.ibatis.annotations.*;

@Mapper
public interface TaskRepositoryMapper {

    @Insert("""
        insert into task(name, description, status)
        values (#{name}, #{description}, #{status})
    """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Task task);

    @Select("""
        select id, name, description, status
        from task
        where id = #{id}
    """)
    Task findById(Long id);

    @Update("""
        update task
        set status = #{status}
        where id = #{id}
    """)
    void updateStatus(@Param("id") Long id, @Param("status") TaskStatus status);


}
