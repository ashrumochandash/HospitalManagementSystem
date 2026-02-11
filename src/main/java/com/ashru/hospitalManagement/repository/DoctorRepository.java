package com.ashru.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashru.hospitalManagement.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}