package com.quartz.demo.repository;

import com.quartz.demo.repository.entity.SchedulerConfigEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchedulerConfigRepository extends JpaRepository<SchedulerConfigEntity, Long> {
    List<SchedulerConfigEntity> findByActiveTrue();
}
