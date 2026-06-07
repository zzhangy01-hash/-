package com.zhang.jobmanager.service.impl;

import com.zhang.jobmanager.entity.JobApplication;
import com.zhang.jobmanager.mapper.JobApplicationMapper;
import com.zhang.jobmanager.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 応募情報サービス実装クラス
 */
@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationMapper applicationMapper;

    /**
     * 応募情報一覧取得
     */
    @Override
    public List<JobApplication> findAll() {
        return applicationMapper.findAll();
    }

    /**
     * IDによる応募情報取得
     */
    @Override
    public JobApplication findById(Long id) {
        return applicationMapper.findById(id);
    }

    /**
     * 応募情報登録
     */
    @Override
    public int insert(JobApplication application) {
        return applicationMapper.insert(application);
    }

    /**
     * 応募情報削除
     */
    @Override
    public int deleteById(Long id) {
        return applicationMapper.deleteById(id);
    }

    /**
     * 応募情報更新
     */
    @Override
    public int update(JobApplication application) {
        return applicationMapper.update(application);
    }
}