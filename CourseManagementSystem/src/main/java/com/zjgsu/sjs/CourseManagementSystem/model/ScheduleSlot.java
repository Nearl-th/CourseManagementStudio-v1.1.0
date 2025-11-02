package com.zjgsu.sjs.CourseManagementSystem.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class ScheduleSlot {
    private String dayOfWeek;
    private String startTime;
    private String endTime;
    private Integer expectedAttendance;
}