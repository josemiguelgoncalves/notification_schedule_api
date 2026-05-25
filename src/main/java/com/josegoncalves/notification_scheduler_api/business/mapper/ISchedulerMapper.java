package com.josegoncalves.notification_scheduler_api.business.mapper;


import com.josegoncalves.notification_scheduler_api.controller.dto.in.SchedulerRecord;
import com.josegoncalves.notification_scheduler_api.controller.dto.out.SchedulerRecordOut;
import com.josegoncalves.notification_scheduler_api.infrastructure.entities.SchedulerEntity;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface ISchedulerMapper {

   SchedulerEntity toEntity(SchedulerRecord scheduler);

    SchedulerRecordOut toOut(SchedulerEntity scheduler);
}
