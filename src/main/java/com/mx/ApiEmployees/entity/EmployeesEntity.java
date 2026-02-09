package com.mx.ApiEmployees.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;



@Entity
@Table(name = "EMPLEADOS_1")
@Data
public class EmployeesEntity {
	
	@Id
	@Column(name = "ID_EMPLEADO_1")
	private Integer idEmpleado;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "APELLIDO")
	private String apellido;

	@Column(name = "FECHA_NACIMIENTO")
	private LocalDate fecha_nacimiento;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_GENERO")
	private GendersEntity genero;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_EMPLEO")
	private JobsEntity trabajo;
	
	@OneToMany(mappedBy = "empleado", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<WorkedHoursEntity> horas = new ArrayList<>();

}
