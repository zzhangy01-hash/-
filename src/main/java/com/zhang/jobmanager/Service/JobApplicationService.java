package com.zhang.jobmanager.service;

import com.zhang.jobmanager.entity.JobApplication;

import java.util.List;

/**
 * 応募情報サービス
 */
public interface JobApplicationService {

    /**
     * 応募情報一覧取得
     */
    List<JobApplication> findAll();

    /**
     * IDによる応募情報取得
     */
    JobApplication findById(Long id);

    /**
     * 応募情報登録
     */
    int insert(JobApplication application);

    /**
     * 応募情報削除
     */
    int deleteById(Long id);

    /**
     * 応募情報更新
     */
    int update(JobApplication application);

}