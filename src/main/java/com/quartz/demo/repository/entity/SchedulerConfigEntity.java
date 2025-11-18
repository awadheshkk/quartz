package com.quartz.demo.repository.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
@Entity
@Setter
@Getter
@Table(name = "scheduler_config")
public class SchedulerConfigEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobName;
    private String cronExpression;  // e.g. "0/15 * * * * ?"
    private boolean active;

}
