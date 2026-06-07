package com.zhang.jobmanager.mapper;

import com.zhang.jobmanager.entity.JobApplication;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 応募情報Mapper
 */
@Mapper
public interface JobApplicationMapper {

    /**
     * 応募情報一覧取得
     */
    @Select("SELECT * FROM job_application")
    List<JobApplication> findAll();

    /**
     * IDによる応募情報取得
     */
    @Select("SELECT * FROM job_application WHERE id = #{id}")
    JobApplication findById(Long id);

    /**
     * 応募情報登録
     */
    @Insert("""
        INSERT INTO job_application
        (
            company_name,
            position_name,
            application_date,
            status,
            next_event_name,
            next_event_datetime,
            notes
        )
        VALUES
        (
            #{companyName},
            #{positionName},
            #{applicationDate},
            #{status},
            #{nextEventName},
            #{nextEventDatetime},
            #{notes}
        )
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(JobApplication application);

    /**
     * 応募情報削除
     */
    @Delete("""
        DELETE FROM job_application
        WHERE id = #{id}
        """)
    int deleteById(Long id);

    /**
     * 応募情報更新
     */
    @Update("""
        UPDATE job_application
        SET
            company_name = #{companyName},
            position_name = #{positionName},
            application_date = #{applicationDate},
            status = #{status},
            next_event_name = #{nextEventName},
            next_event_datetime = #{nextEventDatetime},
            notes = #{notes}
        WHERE id = #{id}
        """)
    int update(JobApplication application);
}