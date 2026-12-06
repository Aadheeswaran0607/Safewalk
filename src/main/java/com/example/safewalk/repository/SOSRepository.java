package com.example.safewalk.repository;

import com.example.safewalk.model.SOSAlert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SOSRepository extends JpaRepository<SOSAlert, Long> {

    List<SOSAlert> findByUserId(Long userId);

}