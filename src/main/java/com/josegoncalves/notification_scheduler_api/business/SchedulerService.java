package com.josegoncalves.notification_scheduler_api.business;

import com.josegoncalves.notification_scheduler_api.business.mapper.ISchedulerMapper;
import com.josegoncalves.notification_scheduler_api.controller.dto.in.SchedulerRecord;
import com.josegoncalves.notification_scheduler_api.controller.dto.out.SchedulerRecordOut;
import com.josegoncalves.notification_scheduler_api.infrastructure.entities.SchedulerEntity;
import com.josegoncalves.notification_scheduler_api.infrastructure.exception.NotFoundException;
import com.josegoncalves.notification_scheduler_api.infrastructure.repositories.SchedulerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class SchedulerService {

    private final SchedulerRepository repository;
    private final ISchedulerMapper schedulerMapper;

    public SchedulerRecordOut saveSchedule(SchedulerRecord schedule){
       return schedulerMapper.toOut(
               repository.save(
                       schedulerMapper.toEntity(schedule)));
    }

    public SchedulerRecordOut getSchedulesById(Long id){
        return schedulerMapper.toOut(repository.findById(id).orElseThrow(() -> new NotFoundException("Id not found")));
    }

    public void cancelSchedule(Long id){
        SchedulerEntity schedule = repository.findById(id).orElseThrow(()-> new NotFoundException("Id not found"));

        repository.save(
                schedulerMapper.toEntityCancel(schedule));
    }


}
