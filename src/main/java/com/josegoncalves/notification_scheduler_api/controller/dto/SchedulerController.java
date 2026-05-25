package com.josegoncalves.notification_scheduler_api.controller.dto;


import com.josegoncalves.notification_scheduler_api.business.SchedulerService;
import com.josegoncalves.notification_scheduler_api.controller.dto.in.SchedulerRecord;
import com.josegoncalves.notification_scheduler_api.controller.dto.out.SchedulerRecordOut;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/scheduler")
public class SchedulerController {

    private final SchedulerService schedulerService;

    @PostMapping
    public ResponseEntity<SchedulerRecordOut> saveSchedule(@RequestBody SchedulerRecord schedule){
        return ResponseEntity.ok(schedulerService.saveSchedule(schedule));
    }
}
