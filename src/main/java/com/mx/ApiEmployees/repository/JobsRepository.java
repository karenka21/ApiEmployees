package com.mx.ApiEmployees.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiEmployees.entity.JobsEntity;



public interface JobsRepository extends JpaRepository<JobsEntity, Integer>{
	
	public boolean existsByNombre(String nombre);

}
