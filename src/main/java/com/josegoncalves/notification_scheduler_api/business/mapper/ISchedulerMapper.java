package com.josegoncalves.notification_scheduler_api.business.mapper;


import com.josegoncalves.notification_scheduler_api.controller.dto.in.SchedulerRecord;
import com.josegoncalves.notification_scheduler_api.controller.dto.out.SchedulerRecordOut;
import com.josegoncalves.notification_scheduler_api.infrastructure.entities.SchedulerEntity;
import com.josegoncalves.notification_scheduler_api.infrastructure.enums.NotificationStatusEnum;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface ISchedulerMapper {

   SchedulerEntity toEntity(SchedulerRecord scheduler);

    SchedulerRecordOut toOut(SchedulerEntity scheduler);


    @Mapping(target = "updateDateTime", expression = "java(LocalDateTime.now())")
    @Mapping(target = "notificationStatus", expression = "java(NotificationStatusEnum.CANCELED)")
    SchedulerEntity toEntityCancel(SchedulerEntity scheduler);


}
