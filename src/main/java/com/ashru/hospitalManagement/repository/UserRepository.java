package com.ashru.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashru.hospitalManagement.entity.User;
import com.ashru.hospitalManagement.entity.type.AuthProviderType;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByProviderIdAndProviderType(String providerId, AuthProviderType providerType);
}