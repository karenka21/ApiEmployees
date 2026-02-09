package com.mx.ApiEmployees.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiEmployees.entity.EmployeesEntity;



public interface EmployeesRepository extends JpaRepository<EmployeesEntity, Integer>{
	 long countByNombreAndApellido(String nombre, String apellido);
}
