package com.josegoncalves.notification_scheduler_api.controller.dto.out;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.josegoncalves.notification_scheduler_api.infrastructure.enums.NotificationStatusEnum;

import java.time.LocalDateTime;

public record SchedulerRecordOut(Long id,
                                 String email,
                                 String phone,
                                 String message,
                                 @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
                                 LocalDateTime scheduleDateTime,
                                 NotificationStatusEnum notificationStatus) {
}
