package com.zhang.jobmanager.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobApplication {

    // ID
    private Long id;

    // 企業名
    private String companyName;

    // 職種名
    private String positionName;

    // 応募日
    private LocalDate applicationDate;

    // 選考ステータス
    private Integer status;

    // 次回予定
    private String nextEventName;

    // 次回予定日時
    private LocalDateTime nextEventDatetime;

    // メモ
    private String notes;

    // 作成日時
    private LocalDateTime createdAt;

    // 更新日時
    private LocalDateTime updatedAt;
}