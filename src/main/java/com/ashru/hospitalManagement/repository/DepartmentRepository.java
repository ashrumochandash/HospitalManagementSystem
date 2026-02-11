package com.ashru.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashru.hospitalManagement.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}