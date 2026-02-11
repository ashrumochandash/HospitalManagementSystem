package com.ashru.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashru.hospitalManagement.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}