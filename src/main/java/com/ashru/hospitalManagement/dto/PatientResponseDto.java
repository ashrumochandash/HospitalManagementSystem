package com.ashru.hospitalManagement.dto;

import lombok.Data;

import java.time.LocalDate;

import com.ashru.hospitalManagement.entity.type.BloodGroupType;

@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
}
