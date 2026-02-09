package com.mx.ApiEmployees.entity;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "EMPLEOS")
@Data
public class JobsEntity {
	@Id
	@Column(name = "ID_EMPLEO")
	private Integer idEmpleo;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "SALARIO")
	private Double salario;
	
	@OneToMany(mappedBy = "trabajo", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<EmployeesEntity> empleados = new ArrayList<>();

}
