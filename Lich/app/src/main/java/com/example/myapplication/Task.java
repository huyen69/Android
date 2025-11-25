package com.example.myapplication;

import androidx.annotation.NonNull;

public class Task {
    private String name;       // Tên công việc
    private String startDate;  // Thời gian bắt đầu
    private String endDate;    // Thời gian kết thúc

    // Constructor
    public Task(String name, String startDate, String endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getter cho tên công việc
    public String getName() {
        return name;
    }

    // Getter cho thời gian bắt đầu
    public String getStartDate() {
        return startDate;
    }

    // Getter cho thời gian kết thúc
    public String getEndDate() {
        return endDate;
    }

    // Hiển thị thông tin Task dưới dạng chuỗi
    @NonNull
    @Override
    public String toString() {
        return name + "\nStart: " + startDate + "\nEnd: " + endDate;
    }
}
