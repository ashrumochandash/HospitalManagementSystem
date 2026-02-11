package com.ashru.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashru.hospitalManagement.entity.Insurance;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}