package com.mx.ApiEmployees.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiEmployees.entity.WorkedHoursEntity;



public interface WorkedHoursRepository extends JpaRepository<WorkedHoursEntity, Integer>{

}
