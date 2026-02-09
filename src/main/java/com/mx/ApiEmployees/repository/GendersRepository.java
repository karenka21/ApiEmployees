package com.mx.ApiEmployees.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiEmployees.entity.GendersEntity;



public interface GendersRepository extends JpaRepository<GendersEntity, Integer>{
	
	public boolean existsByNombre(String nombre);

}
