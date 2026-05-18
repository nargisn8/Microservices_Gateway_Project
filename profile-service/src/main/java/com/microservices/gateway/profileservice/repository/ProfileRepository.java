package com.microservices.gateway.profileservice.repository;

import com.microservices.gateway.profileservice.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}