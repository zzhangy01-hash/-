package com.zhang.jobmanager.controller;

import com.zhang.jobmanager.common.Result;
import com.zhang.jobmanager.entity.JobApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 応募情報管理コントローラー
 */
@CrossOrigin
@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    @Autowired
    private com.zhang.jobmanager.service.JobApplicationService applicationService;

    /**
     * 応募情報一覧取得
     * GET /applications
     */
    @GetMapping
    public Result<List<JobApplication>> findAll() {
        return Result.success(applicationService.findAll());
    }

    /**
     * IDによる応募情報取得
     * GET /applications/{id}
     */
    @GetMapping("/{id}")
    public Result<JobApplication> findById(@PathVariable Long id) {
        JobApplication application = applicationService.findById(id);
        return Result.success(application);
    }

    /**
     * 応募情報登録
     * POST /applications
     */
    @PostMapping
    public Result<JobApplication> insert(
            @RequestBody JobApplication application) {

        applicationService.insert(application);

        return Result.success(application);
    }

    /**
     * 応募情報更新
     * PUT /applications
     */
    @PutMapping
    public Result<Void> update(
            @RequestBody JobApplication application) {

        applicationService.update(application);

        return Result.success();
    }

    /**
     * 応募情報削除
     * DELETE /applications/{id}
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteById(@PathVariable Long id) {

        applicationService.deleteById(id);

        return Result.success();
    }
}