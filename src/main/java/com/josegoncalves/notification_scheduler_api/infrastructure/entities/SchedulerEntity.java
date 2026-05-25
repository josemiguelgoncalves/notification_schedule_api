package com.josegoncalves.notification_scheduler_api.infrastructure.entities;

import com.josegoncalves.notification_scheduler_api.infrastructure.enums.NotificationStatusEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "scheduler")
@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SchedulerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String phone;
    private LocalDateTime scheduleDateTime;
    private LocalDateTime updateDateTime;
    private String message;
    private NotificationStatusEnum notificationStatus;

    @PrePersist
    private void prePersist(){
        scheduleDateTime = LocalDateTime.now();
        notificationStatus = NotificationStatusEnum.SCHEDULED;
    }


}
