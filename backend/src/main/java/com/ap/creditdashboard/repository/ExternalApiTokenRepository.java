package com.ap.creditdashboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ap.creditdashboard.entity.ExternalApiToken;

public interface ExternalApiTokenRepository extends JpaRepository<ExternalApiToken, Long>{

}
