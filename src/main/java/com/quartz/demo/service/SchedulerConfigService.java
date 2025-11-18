package com.quartz.demo.service;

import com.quartz.demo.repository.SchedulerConfigRepository;
import com.quartz.demo.repository.entity.SchedulerConfigEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchedulerConfigService {

    @Autowired
    private SchedulerConfigRepository schedulerConfigRepository;


    public SchedulerConfigEntity save(SchedulerConfigEntity schedulerConfigEntity){
        return schedulerConfigRepository.save(schedulerConfigEntity);
    }

    public SchedulerConfigEntity getSchedulerConfigEntityByJobName(Long id){
        return schedulerConfigRepository.getReferenceById(id);
    }

    public SchedulerConfigEntity getById(Long id){
        Optional<SchedulerConfigEntity> opt = schedulerConfigRepository.findById(id);
        return opt.orElse(null);
    }

    public List<SchedulerConfigEntity> findActive(){
        return schedulerConfigRepository.findByActiveTrue();
    }

}
