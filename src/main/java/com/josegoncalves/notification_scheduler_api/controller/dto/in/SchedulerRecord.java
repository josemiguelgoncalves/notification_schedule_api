package com.josegoncalves.notification_scheduler_api.controller.dto.in;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record SchedulerRecord(String email,
                              String phone,
                              String message,
                              @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
                              LocalDateTime scheduleDateTime) {
}
