package org.msa.msa5spring.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Salary {
    private Long salId;
    private Long empId;
    private Long salary;
    private LocalDate startAt;
    private LocalDate endAt;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private LocalDate deletedAt;

}
