package com.sgp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sgp.entity.Job;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
}