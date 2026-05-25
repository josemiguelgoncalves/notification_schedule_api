package com.josegoncalves.notification_scheduler_api.infrastructure.repositories;

import com.josegoncalves.notification_scheduler_api.infrastructure.entities.SchedulerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchedulerRepository extends JpaRepository<SchedulerEntity, Long> {
}
