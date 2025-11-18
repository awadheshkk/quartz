package com.quartz.demo.controller;

import com.quartz.demo.service.SchedulerConfigService;
import com.quartz.demo.service.DynamicJobSchedulerService;
import com.quartz.demo.repository.entity.SchedulerConfigEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.quartz.SchedulerException;

import java.util.List;

@RestController
@RequestMapping("/scheduler-config")
public class SchedulerConfigController {

    @Autowired
    private SchedulerConfigService schedulerConfigService;

    @Autowired
    private DynamicJobSchedulerService dynamicJobSchedulerService;

    @PostMapping("/save")
    public ResponseEntity<SchedulerConfigEntity> save(@RequestBody SchedulerConfigEntity schedulerConfigEntity){
        SchedulerConfigEntity saved = schedulerConfigService.save(schedulerConfigEntity);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SchedulerConfigEntity> getById(@PathVariable("id") Long id){
        SchedulerConfigEntity entity = schedulerConfigService.getById(id);
        if(entity == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/active")
    public ResponseEntity<List<SchedulerConfigEntity>> getActive(){
        List<SchedulerConfigEntity> list = schedulerConfigService.findActive();
        return ResponseEntity.ok(list);
    }

}
