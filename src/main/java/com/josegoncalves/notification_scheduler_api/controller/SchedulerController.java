package com.josegoncalves.notification_scheduler_api.controller;


import com.josegoncalves.notification_scheduler_api.business.SchedulerService;
import com.josegoncalves.notification_scheduler_api.controller.dto.in.SchedulerRecord;
import com.josegoncalves.notification_scheduler_api.controller.dto.out.SchedulerRecordOut;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/scheduler")
public class SchedulerController {

    private final SchedulerService schedulerService;

    @PostMapping
    public ResponseEntity<SchedulerRecordOut> saveSchedule(@RequestBody SchedulerRecord schedule){
        return ResponseEntity.ok(schedulerService.saveSchedule(schedule));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SchedulerRecordOut> getSchedulesById(@PathVariable("id") Long id){
        return ResponseEntity.ok(schedulerService.getSchedulesById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelSchedule(@PathVariable("id") Long id){
        schedulerService.cancelSchedule(id);
        return ResponseEntity.accepted().build();
    }
}
